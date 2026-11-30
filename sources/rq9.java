// default package

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rq9 implements hj, e57, qv0, l2a, moa, mh7, o47, sy9, mt1, ab8, ni1, xb9, op2, l43, u30, iz9, th8 {
    public static rq9 c;
    public static final sq9 d = new sq9(0, 0, 0, false, false);
    public static final rq9 e = new rq9((Object) new int[]{1, 2}, (byte) 1);
    public static final Object f = new Object();
    public static volatile rq9 h;
    public final /* synthetic */ byte a;
    public Object b;

    public rq9(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.b = new LongSparseArray();
                break;
            case 27:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                this.b = new uh2[pj.values().length];
                break;
        }
    }

    public static synchronized rq9 E0() {
        rq9 rq9Var;
        synchronized (rq9.class) {
            rq9Var = c;
            if (rq9Var == null) {
                rq9Var = new rq9((byte) 0, false);
                c = rq9Var;
            }
        }
        return rq9Var;
    }

    public static rq9 G0(Context context) {
        rq9 rq9Var;
        synchronized (f) {
            if (h == null) {
                Context applicationContext = context.getApplicationContext();
                boolean z = false;
                rq9 rq9Var2 = new rq9((byte) 2, z);
                ao4 ao4Var = new ao4((byte) 8, z);
                ao4Var.b = applicationContext;
                ao4Var.c = applicationContext.getContentResolver();
                rq9Var2.b = ao4Var;
                h = rq9Var2;
            }
            rq9Var = h;
        }
        return rq9Var;
    }

    @Override // mh7
    public final void A(boolean z) {
        zm5 zm5Var;
        zm5 zm5Var2;
        zm5 zm5Var3;
        zm5 zm5Var4;
        l81 l81Var = (l81) this.b;
        l81Var.finishFragment();
        zm5Var = ((e) l81Var).parentLayout;
        if (zm5Var != null) {
            zm5Var2 = ((e) l81Var).parentLayout;
            if (zm5Var2.getFragmentStack().size() >= 2) {
                zm5Var3 = ((e) l81Var).parentLayout;
                List fragmentStack = zm5Var3.getFragmentStack();
                zm5Var4 = ((e) l81Var).parentLayout;
                e eVar = (e) fragmentStack.get(zm5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof cv1) {
                    ((cv1) eVar).j6(l81Var.Q, l81Var.R + 86400, z);
                    return;
                }
                return;
            }
        }
        cv1 cv1Var = l81Var.O;
        if (cv1Var != null) {
            cv1Var.j6(l81Var.Q, l81Var.R + 86400, z);
        }
    }

    @Override // u30
    public final void A0(long j, int i, long j2) {
        uh2 uh2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new l30((Object) uh2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // o47
    public final void B(l47 l47Var, p47 p47Var) {
        ((hd1) this.b).f.removeCallbacksAndMessages(l47Var);
    }

    public final LongSparseArray C0(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // iz9
    public final boolean C1(int i) {
        return i == ((z0a) this.b).e0;
    }

    @Override // th8
    public final boolean D() {
        uv3 uv3Var = (uv3) this.b;
        return (uv3Var.N1 == uv3Var.l1 && uv3Var.x1 && "inapp".equals(ef7.s1(uv3Var.a).l4.R0.f)) ? false : true;
    }

    @Override // iz9
    public final ik6 D0() {
        return null;
    }

    @Override // th8
    public final boolean F(boolean z, float f2, u2a u2aVar) {
        return false;
    }

    @Override // th8
    public final boolean G() {
        return false;
    }

    @Override // op2
    public final void H(long j) {
        ((so2) this.b).presentFragment(cv1.fa(j));
    }

    public final boolean H0(w07 w07Var) {
        ao4 ao4Var = (ao4) this.b;
        z07 z07Var = w07Var.a;
        ao4Var.getClass();
        int i = z07Var.c;
        String str = z07Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) ao4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || ao4Var.X(z07Var, "android.permission.STATUS_BAR_SERVICE") || ao4Var.X(z07Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) ao4Var.c, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            xjd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override // th8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    public final void I0(jc1 jc1Var, Thread thread, Throwable th) {
        iz2 iz2Var = (iz2) this.b;
        synchronized (iz2Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            gje.a();
            try {
                try {
                    sgc.a(((s03) iz2Var.e.b).b(new gz2(iz2Var, System.currentTimeMillis(), th, thread, jc1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // th8
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    public final void J0(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    public final Object K0(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override // u30
    public final void L(sh5 sh5Var) {
        uh2 uh2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new m30(uh2Var, sh5Var, (byte) 1));
        }
    }

    public final void L0(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            llb.g("Custom icon does not have a backing IconCompat");
            return;
        }
        int i = icon.i();
        for (int i2 : (int[]) this.b) {
            if (i == i2) {
                if (i != 4 || "content".equalsIgnoreCase(icon.j().getScheme())) {
                    return;
                }
                wd6.h(icon, "Unsupported URI scheme for: ");
                return;
            }
        }
        wd6.i(jl9.j(i, "Custom icon type is not allowed: "));
    }

    @Override // mt1
    public final void N(String str) {
        ((cv1) ((bn0) this.b).c).ra(str, false);
    }

    @Override // th8
    public final View O() {
        return ((uv3) this.b).N1;
    }

    @Override // th8
    public final boolean P() {
        return false;
    }

    @Override // th8
    public final int R() {
        return 0;
    }

    @Override // th8
    public final int T() {
        return ((uv3) this.b).O1;
    }

    @Override // sy9
    public final boolean T0(int i, View view) {
        return false;
    }

    @Override // op2
    public final void V() {
        so2 so2Var = (so2) this.b;
        fm0 fm0Var = so2Var.a;
        pp2 pp2Var = so2Var.w;
        fm0Var.a(pp2Var.n && pp2Var.l == 0, true);
        so2Var.d.g3.O(true);
    }

    @Override // th8
    public final boolean W() {
        return false;
    }

    @Override // th8
    public final boolean X() {
        return false;
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
        z0a z0aVar = (z0a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            z0aVar.K.add(((hz9) arrayList.get(i)).a);
        }
        oj3 oj3Var = z0aVar.V;
        if (oj3Var != null) {
            oj3Var.d(z0aVar.E0 > 0, false);
        }
        z0aVar.f();
    }

    @Override // u30
    public final void Y() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override // th8
    public final nj8 Z() {
        return null;
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // th8
    public final void b() {
        w2d w2dVar = ((uv3) this.b).m1;
        if (w2dVar == null || !w2dVar.x) {
            return;
        }
        w2dVar.a.f0();
        w2dVar.n();
        w2dVar.g0.d(true, true);
    }

    @Override // th8
    public final boolean b0() {
        return false;
    }

    @Override // sy9
    public final void c(int i, boolean z) {
        vg1 vg1Var = ((tg1) this.b).f;
        vg1Var.E = i;
        vg1Var.d(true);
    }

    @Override // moa
    public final float c0() {
        return b00.d(9.66f, eg0.f(((a71) this.b).Q), 0);
    }

    @Override // op2
    public final void close() {
        ((so2) this.b).finishFragment();
    }

    @Override // u30
    public final void d(int i) {
        uh2 uh2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new zd((Object) uh2Var, i, (byte) 4));
        }
    }

    @Override // ni1
    public final void d0(boolean z) {
        ((zrc) this.b).setEditPillHidden(z);
    }

    @Override // th8
    public final void e0() {
        uv3 uv3Var = (uv3) this.b;
        uv3Var.M1 = null;
        uv3Var.F0();
    }

    @Override // e57
    public final void f(l47 l47Var, boolean z) {
        switch (this.a) {
            case 4:
                if (l47Var instanceof xhb) {
                    ((xhb) l47Var).z.k().c(false);
                }
                e57 e57Var = ((b9) this.b).e;
                if (e57Var != null) {
                    e57Var.f(l47Var, z);
                    break;
                }
                break;
            default:
                ((bp) this.b).g(l47Var);
                break;
        }
    }

    @Override // o47
    public final void f0(l47 l47Var, p47 p47Var) {
        hd1 hd1Var = (hd1) this.b;
        Handler handler = hd1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = hd1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (l47Var == ((gd1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new fd1(this, i2 < arrayList.size() ? (gd1) arrayList.get(i2) : null, p47Var, l47Var), l47Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // u30
    public final void g0(Exception exc) {
        xjd.d("DecoderAudioRenderer", "Audio sink error", exc);
        uh2 uh2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new j30(uh2Var, exc, (byte) 1));
        }
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        i20 i20Var = (i20) this.b;
        return xd6.a0("AccDescrPlayerDuration", null, 2131754801, xd6.G(i20Var.w2 / 60, "Minutes", new Object[0]) + ' ' + xd6.G(i20Var.w2 % 60, "Seconds", new Object[0]), xd6.G(i20Var.x2 / 60, "Minutes", new Object[0]) + ' ' + xd6.G(i20Var.x2 % 60, "Seconds", new Object[0]));
    }

    @Override // th8
    public final long getDuration() {
        return 0L;
    }

    @Override // u30
    public final void h(boolean z) {
        uh2 uh2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new vec((byte) 3, uh2Var, z));
        }
    }

    @Override // moa
    public final int h0() {
        return ((a71) this.b).R;
    }

    @Override // th8
    public final boolean i() {
        return false;
    }

    @Override // l2a
    public final int i0() {
        return 0;
    }

    @Override // u30
    public final void j0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override // th8
    public final long k() {
        return 0L;
    }

    @Override // xb9
    public final void k0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).L && (view instanceof ib8)) {
            ib8 ib8Var = (ib8) view;
            ib8Var.y.c(ib8Var);
        }
    }

    @Override // ni1
    public final void l0(RectF rectF) {
        ((zrc) this.b).l(rectF);
    }

    @Override // u30
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        uh2 uh2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new jt((Object) uh2Var, j, (byte) 2));
        }
    }

    @Override // th8
    public final void n0() {
        ((uv3) this.b).G0();
    }

    @Override // l2a
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        a77 a77Var = MediaController.z().v0;
        if (a77Var == null || !a77Var.I3()) {
            return;
        }
        ((i20) this.b).X0(a77Var, false);
    }

    @Override // th8
    public final int o0() {
        return ((uv3) this.b).P1;
    }

    @Override // iz9
    public final void p(int i) {
        z0a z0aVar = (z0a) this.b;
        z0aVar.E0--;
        z0aVar.f0 = i;
        if (z0aVar.g0 != i) {
            z0aVar.s.clear();
        }
        if (z0aVar.h0 != i) {
            z0aVar.J.clear();
        }
        z0aVar.O = true;
        oj3 oj3Var = z0aVar.V;
        if (oj3Var != null) {
            oj3Var.d(z0aVar.E0 > 0, true);
        }
        z0aVar.f();
        oj3 oj3Var2 = z0aVar.V;
        if (oj3Var2 != null) {
            oj3Var2.c();
        }
    }

    @Override // th8
    public final float p0() {
        return 0.0f;
    }

    @Override // th8
    public final int q() {
        return 0;
    }

    @Override // xb9
    public final boolean q0(int i) {
        uq6 M = ((ChatAttachAlertPhotoLayout) this.b).H.M(i);
        return M != null && ChatAttachAlertPhotoLayout.z1.containsKey(Integer.valueOf(M.C));
    }

    @Override // xb9
    public final void s(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.M = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.F.h1(true);
    }

    @Override // moa
    public final void t(boolean z) {
        fm0 fm0Var = ((a71) this.b).U;
        if (fm0Var == null || fm0Var.f == z) {
            return;
        }
        fm0Var.a(z, true);
    }

    @Override // l43
    public final void t0() {
        ((b43) this.b).e.invalidate();
    }

    @Override // u30
    public final void u(sh5 sh5Var) {
        uh2 uh2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new m30(uh2Var, sh5Var, (byte) 0));
        }
    }

    @Override // ab8
    public final void u0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((cv1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // th8
    public final boolean v() {
        return false;
    }

    @Override // xb9
    public final boolean w(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).H.d(i) == 0;
    }

    @Override // ni1
    public final View w0() {
        return (zrc) this.b;
    }

    @Override // e57
    public final boolean x0(l47 l47Var) {
        switch (this.a) {
            case 4:
                b9 b9Var = (b9) this.b;
                if (l47Var != b9Var.c) {
                    p47 p47Var = ((xhb) l47Var).A;
                    e57 e57Var = b9Var.e;
                    if (e57Var != null) {
                        return e57Var.x0(l47Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((bp) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(lq7.s1, l47Var);
                return true;
        }
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 3:
                b1 b1Var = (b1) this.b;
                b1Var.n1(i, i2, z);
                b1Var.dismiss();
                break;
            default:
                hl.e3(new zd((Object) this, i, (byte) 6), 50L);
                break;
        }
    }

    @Override // th8
    public final boolean y0() {
        return true;
    }

    @Override // u30
    public final void z() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override // th8
    public final boolean z0() {
        return false;
    }

    @Override // u30
    public final void C() {
    }

    @Override // th8
    public final void S() {
    }

    @Override // l43
    public final void X0() {
    }

    @Override // sy9
    public final void e() {
    }

    @Override // th8
    public final void j() {
    }

    @Override // u30
    public final void s0() {
    }

    @Override // l2a
    public final void x() {
    }

    @Override // th8
    public final void B0(int i) {
    }

    @Override // l43
    public final void F0(boolean z) {
    }

    @Override // th8
    public final void K(View view) {
    }

    @Override // th8
    public final void M(View view) {
    }

    @Override // th8
    public final void Q(xh8 xh8Var) {
    }

    @Override // l43
    public final void S0(boolean z) {
    }

    @Override // th8
    public final void U(float f2) {
    }

    @Override // sy9
    public final void a(float f2) {
    }

    @Override // mt1
    public final void a0(int i) {
    }

    @Override // th8
    public final void g(long j) {
    }

    @Override // th8
    public final void l(View view) {
    }

    @Override // ab8
    public final void m(ArrayList arrayList) {
    }

    @Override // th8
    public final void m0(View view) {
    }

    @Override // mt1
    public final void E(boolean z, boolean z2) {
    }

    @Override // th8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // th8
    public final void r0(int i, ArrayList arrayList) {
    }

    public /* synthetic */ rq9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public rq9(dn5 dn5Var) {
        this.a = (byte) 10;
        r0f.h(dn5Var);
        this.b = dn5Var;
    }

    public /* synthetic */ rq9(byte b, boolean z) {
        this.a = b;
    }

    @Override // th8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
