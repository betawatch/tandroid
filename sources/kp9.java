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
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kp9 implements gj, c47, qv0, e1a, fna, jg7, m37, lx9, mt1, t98, ni1, qa9, np2, q23, j43, u30, by9, lg8 {
    public static kp9 c;
    public static final lp9 d = new lp9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile kp9 f;
    public final /* synthetic */ byte a;
    public Object b;

    public kp9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new LongSparseArray();
                break;
            case 27:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                this.b = new th2[oj.values().length];
                break;
        }
    }

    public static synchronized kp9 I0() {
        kp9 kp9Var;
        synchronized (kp9.class) {
            kp9Var = c;
            if (kp9Var == null) {
                kp9Var = new kp9((byte) 0, false);
                c = kp9Var;
            }
        }
        return kp9Var;
    }

    public static kp9 J0(Context context) {
        kp9 kp9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                boolean z = false;
                kp9 kp9Var2 = new kp9((byte) 1, z);
                vn4 vn4Var = new vn4((byte) 8, z);
                vn4Var.b = applicationContext;
                vn4Var.c = applicationContext.getContentResolver();
                kp9Var2.b = vn4Var;
                f = kp9Var2;
            }
            kp9Var = f;
        }
        return kp9Var;
    }

    @Override // jg7
    public final void A(boolean z) {
        vl5 vl5Var;
        vl5 vl5Var2;
        vl5 vl5Var3;
        vl5 vl5Var4;
        l81 l81Var = (l81) this.b;
        l81Var.finishFragment();
        vl5Var = ((e) l81Var).parentLayout;
        if (vl5Var != null) {
            vl5Var2 = ((e) l81Var).parentLayout;
            if (vl5Var2.getFragmentStack().size() >= 2) {
                vl5Var3 = ((e) l81Var).parentLayout;
                List fragmentStack = vl5Var3.getFragmentStack();
                vl5Var4 = ((e) l81Var).parentLayout;
                e eVar = (e) fragmentStack.get(vl5Var4.getFragmentStack().size() - 2);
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

    @Override // lg8
    public final boolean A0() {
        return true;
    }

    @Override // q23
    public final void B(Object obj) {
        f13 f13Var = (f13) obj;
        f13Var.getClass();
        xa1 xa1Var = (xa1) this.b;
        if (xa1Var.r() instanceof no7) {
            xa1Var.resumeWith(new qg9(f13Var));
        }
    }

    @Override // lx9
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override // m37
    public final void C(j37 j37Var, n37 n37Var) {
        ((hd1) this.b).f.removeCallbacksAndMessages(j37Var);
    }

    @Override // u30
    public final void C0(long j, int i, long j2) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new l30((Object) th2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // by9
    public final boolean C1(int i) {
        return i == ((sz9) this.b).e0;
    }

    @Override // by9
    public final ej6 D0() {
        return null;
    }

    @Override // lg8
    public final boolean E() {
        rv3 rv3Var = (rv3) this.b;
        return (rv3Var.N1 == rv3Var.l1 && rv3Var.x1 && "inapp".equals(ce7.s1(rv3Var.a).l4.Q0.f)) ? false : true;
    }

    @Override // lg8
    public final boolean E0() {
        return false;
    }

    @Override // lg8
    public final boolean G(boolean z, float f2, n1a n1aVar) {
        return false;
    }

    @Override // lg8
    public final boolean H() {
        return false;
    }

    public final LongSparseArray H0(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // np2
    public final void I(long j) {
        ((ro2) this.b).presentFragment(cv1.ga(j));
    }

    @Override // lg8
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override // lg8
    public final View K(LaunchActivity launchActivity) {
        return null;
    }

    public final boolean K0(vz6 vz6Var) {
        vn4 vn4Var = (vn4) this.b;
        yz6 yz6Var = vz6Var.a;
        vn4Var.getClass();
        int i = yz6Var.c;
        String str = yz6Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) vn4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || vn4Var.m0(yz6Var, "android.permission.STATUS_BAR_SERVICE") || vn4Var.m0(yz6Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) vn4Var.c, "enabled_notification_listeners");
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
            bid.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override // u30
    public final void M(og5 og5Var) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 1));
        }
    }

    public final void M0(v09 v09Var, Thread thread, Throwable th) {
        hz2 hz2Var = (hz2) this.b;
        synchronized (hz2Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            ahe.a();
            try {
                try {
                    lfc.a(((r03) hz2Var.e.b).b(new fz2(hz2Var, System.currentTimeMillis(), th, thread, v09Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    public final void N0(long j, long j2, long j3, Object obj) {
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

    @Override // mt1
    public final void O(String str) {
        ((cv1) ((bn0) this.b).c).sa(str, false);
    }

    public final Object O0(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override // lg8
    public final View P() {
        return ((rv3) this.b).N1;
    }

    @Override // lg8
    public final boolean Q() {
        return false;
    }

    @Override // lg8
    public final int S() {
        return 0;
    }

    @Override // lg8
    public final int U() {
        return ((rv3) this.b).O1;
    }

    @Override // np2
    public final void W() {
        ro2 ro2Var = (ro2) this.b;
        fm0 fm0Var = ro2Var.a;
        op2 op2Var = ro2Var.w;
        fm0Var.a(op2Var.n && op2Var.l == 0, true);
        ro2Var.d.g3.O(true);
    }

    @Override // lg8
    public final boolean X() {
        return false;
    }

    @Override // by9
    public final void X1(ArrayList arrayList) {
        sz9 sz9Var = (sz9) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            sz9Var.K.add(((ay9) arrayList.get(i)).a);
        }
        mj3 mj3Var = sz9Var.V;
        if (mj3Var != null) {
            mj3Var.d(sz9Var.E0 > 0, false);
        }
        sz9Var.f();
    }

    @Override // lg8
    public final boolean Y() {
        return false;
    }

    @Override // u30
    public final void Z() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override // by9
    public final ej6 Z0() {
        return null;
    }

    @Override // lg8
    public final fi8 a0() {
        return null;
    }

    @Override // lg8
    public final void b() {
        e1d e1dVar = ((rv3) this.b).m1;
        if (e1dVar == null || !e1dVar.x) {
            return;
        }
        e1dVar.a.f0();
        e1dVar.n();
        e1dVar.g0.d(true, true);
    }

    @Override // j43
    public final void b0() {
        ((z33) this.b).e.invalidate();
    }

    @Override // lx9
    public final void c(int i, boolean z) {
        vg1 vg1Var = ((tg1) this.b).f;
        vg1Var.E = i;
        vg1Var.d(true);
    }

    @Override // np2
    public final void close() {
        ((ro2) this.b).finishFragment();
    }

    @Override // u30
    public final void d(int i) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new yd((Object) th2Var, i, (byte) 4));
        }
    }

    @Override // lg8
    public final boolean d0() {
        return false;
    }

    @Override // fna
    public final float e0() {
        return b00.d(9.66f, eg0.f(((a71) this.b).Q), 0);
    }

    @Override // c47
    public final void f(j37 j37Var, boolean z) {
        switch (this.a) {
            case 3:
                if (j37Var instanceof qgb) {
                    ((qgb) j37Var).z.k().c(false);
                }
                c47 c47Var = ((b9) this.b).e;
                if (c47Var != null) {
                    c47Var.f(j37Var, z);
                    break;
                }
                break;
            default:
                ((bp) this.b).g(j37Var);
                break;
        }
    }

    @Override // ni1
    public final void f0(boolean z) {
        ((pqc) this.b).setEditPillHidden(z);
    }

    @Override // lg8
    public final void g0() {
        rv3 rv3Var = (rv3) this.b;
        rv3Var.M1 = null;
        rv3Var.F0();
    }

    @Override // e1a
    public final CharSequence getContentDescription() {
        i20 i20Var = (i20) this.b;
        return sc6.a0("AccDescrPlayerDuration", null, 2131754801, sc6.G(i20Var.w2 / 60, "Minutes", new Object[0]) + ' ' + sc6.G(i20Var.w2 % 60, "Seconds", new Object[0]), sc6.G(i20Var.x2 / 60, "Minutes", new Object[0]) + ' ' + sc6.G(i20Var.x2 % 60, "Seconds", new Object[0]));
    }

    @Override // lg8
    public final long getDuration() {
        return 0L;
    }

    @Override // u30
    public final void h(boolean z) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new odc((byte) 3, th2Var, z));
        }
    }

    @Override // u30
    public final void h0(Exception exc) {
        bid.d("DecoderAudioRenderer", "Audio sink error", exc);
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new j30(th2Var, exc, (byte) 1));
        }
    }

    @Override // lg8
    public final boolean i() {
        return false;
    }

    @Override // e1a
    public final int i0() {
        return 0;
    }

    @Override // fna
    public final int j0() {
        return ((a71) this.b).R;
    }

    @Override // lg8
    public final long k() {
        return 0L;
    }

    @Override // m37
    public final void k0(j37 j37Var, n37 n37Var) {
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
            } else if (j37Var == ((gd1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new fd1(this, i2 < arrayList.size() ? (gd1) arrayList.get(i2) : null, n37Var, j37Var), j37Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // u30
    public final void l0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override // ni1
    public final void m0(RectF rectF) {
        ((pqc) this.b).l(rectF);
    }

    @Override // u30
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        th2 th2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new jt((Object) th2Var, j, (byte) 2));
        }
    }

    @Override // qa9
    public final void n0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).L && (view instanceof ba8)) {
            ba8 ba8Var = (ba8) view;
            ba8Var.y.c(ba8Var);
        }
    }

    @Override // e1a
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.z().l0(MediaController.z().v0, f2);
        }
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null || !y57Var.I3()) {
            return;
        }
        ((i20) this.b).X0(y57Var, false);
    }

    @Override // q23
    public final void onResult(Object obj) {
        m13 m13Var = (m13) obj;
        m13Var.getClass();
        xa1 xa1Var = (xa1) this.b;
        if (xa1Var.r() instanceof no7) {
            xa1Var.resumeWith(m13Var);
        }
    }

    @Override // by9
    public final void p(int i) {
        sz9 sz9Var = (sz9) this.b;
        sz9Var.E0--;
        sz9Var.f0 = i;
        if (sz9Var.g0 != i) {
            sz9Var.s.clear();
        }
        if (sz9Var.h0 != i) {
            sz9Var.J.clear();
        }
        sz9Var.O = true;
        mj3 mj3Var = sz9Var.V;
        if (mj3Var != null) {
            mj3Var.d(sz9Var.E0 > 0, true);
        }
        sz9Var.f();
        mj3 mj3Var2 = sz9Var.V;
        if (mj3Var2 != null) {
            mj3Var2.c();
        }
    }

    @Override // lg8
    public final void p0() {
        ((rv3) this.b).G0();
    }

    @Override // lg8
    public final int q() {
        return 0;
    }

    @Override // lg8
    public final int q0() {
        return ((rv3) this.b).P1;
    }

    @Override // qa9
    public final void r(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.M = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.F.h1(true);
    }

    @Override // lg8
    public final float r0() {
        return 0.0f;
    }

    @Override // qa9
    public final boolean s0(int i) {
        rp6 M = ((ChatAttachAlertPhotoLayout) this.b).H.M(i);
        return M != null && ChatAttachAlertPhotoLayout.v1.containsKey(Integer.valueOf(M.C));
    }

    @Override // fna
    public final void t(boolean z) {
        fm0 fm0Var = ((a71) this.b).U;
        if (fm0Var == null || fm0Var.f == z) {
            return;
        }
        fm0Var.a(z, true);
    }

    @Override // u30
    public final void u(og5 og5Var) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 0));
        }
    }

    @Override // lg8
    public final boolean v() {
        return false;
    }

    @Override // qa9
    public final boolean w(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).H.d(i) == 0;
    }

    @Override // ni1
    public final View x0() {
        return (pqc) this.b;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.n1(i, i2, z);
                b1Var.dismiss();
                break;
            default:
                gl.e3(new yd((Object) this, i, (byte) 6), 50L);
                break;
        }
    }

    @Override // t98
    public final void y0() {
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
            yc4.g(e2, true);
        }
    }

    @Override // u30
    public final void z() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override // c47
    public final boolean z0(j37 j37Var) {
        switch (this.a) {
            case 3:
                b9 b9Var = (b9) this.b;
                if (j37Var != b9Var.c) {
                    n37 n37Var = ((qgb) j37Var).A;
                    c47 c47Var = b9Var.e;
                    if (c47Var != null) {
                        return c47Var.z0(j37Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((bp) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(ep7.s1, j37Var);
                return true;
        }
    }

    @Override // u30
    public final void D() {
    }

    @Override // j43
    public final void L0() {
    }

    @Override // lg8
    public final void T() {
    }

    @Override // lx9
    public final void e() {
    }

    @Override // lg8
    public final void j() {
    }

    @Override // u30
    public final void w0() {
    }

    @Override // e1a
    public final void x() {
    }

    @Override // j43
    public final void F0(boolean z) {
    }

    @Override // lg8
    public final void G0(int i) {
    }

    @Override // lg8
    public final void L(View view) {
    }

    @Override // lg8
    public final void N(View view) {
    }

    @Override // lg8
    public final void R(pg8 pg8Var) {
    }

    @Override // lg8
    public final void V(float f2) {
    }

    @Override // lx9
    public final void a(float f2) {
    }

    @Override // mt1
    public final void c0(int i) {
    }

    @Override // lg8
    public final void g(long j) {
    }

    @Override // lg8
    public final void l(View view) {
    }

    @Override // t98
    public final void m(ArrayList arrayList) {
    }

    @Override // lg8
    public final void o0(View view) {
    }

    @Override // j43
    public final void t0(boolean z) {
    }

    @Override // mt1
    public final void F(boolean z, boolean z2) {
    }

    @Override // lg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // lg8
    public final void u0(int i, ArrayList arrayList) {
    }

    public /* synthetic */ kp9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public kp9(zl5 zl5Var) {
        this.a = (byte) 9;
        vye.h(zl5Var);
        this.b = zl5Var;
    }

    public /* synthetic */ kp9(byte b, boolean z) {
        this.a = b;
    }

    @Override // lg8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
