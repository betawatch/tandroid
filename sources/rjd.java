// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rjd implements yb1, je6, ky2, rm8, fz7, v3a, v22, cmb, xd1, sd2, bk, ix3, pr2, a53, v63, d50, l4a, an8 {
    public static rjd b;
    public static final uy4 c;
    public static final ztf d;
    public final Object a;

    static {
        byte b2 = 1;
        c = new uy4(b2);
        d = new ztf(b2);
    }

    public rjd(byte b2) {
        jvf jvfVar;
        ja7 ja7Var;
        switch (b2) {
            case 2:
                try {
                    jvfVar = (jvf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    jvfVar = d;
                }
                gvf gvfVar = new gvf(ztf.b, jvfVar);
                Charset charset = kuf.a;
                this.a = gvfVar;
                break;
            case 7:
                this.a = new AtomicInteger(0);
                break;
            case 27:
                this.a = new ConcurrentHashMap(16);
                break;
            default:
                q59 q59Var = q59.c;
                try {
                    ja7Var = (ja7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ja7Var = c;
                }
                ja7[] ja7VarArr = {uy4.b, ja7Var};
                uq6 uq6Var = new uq6();
                uq6Var.a = ja7VarArr;
                Charset charset2 = wx5.a;
                this.a = uq6Var;
                break;
        }
    }

    public static rjd J2(int i) {
        Point point = bm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new rjd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new rjd(i2, i3, i3, i2);
        }
        return (i == 1) == (i2 < i3) ? new rjd(i2, i3, new int[0]) : new rjd(i3, i2, new int[0]);
    }

    public static synchronized rjd P2(Context context) {
        rjd R2;
        synchronized (rjd.class) {
            R2 = R2(context.getApplicationContext());
        }
        return R2;
    }

    public static synchronized rjd R2(Context context) {
        rjd rjdVar;
        synchronized (rjd.class) {
            rjdVar = b;
            if (rjdVar == null) {
                rjdVar = new rjd(context, (byte) 0);
                b = rjdVar;
            }
        }
        return rjdVar;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        int i;
        i = ((e) ((p51) this.a)).currentAccount;
        ov7.f(i).d(p1Var);
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(xa7 xa7Var) {
        return ds1.a(xa7Var);
    }

    @Override // fz7
    public final void A2(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lk0 lk0Var = (lk0) this.a;
        if (charSequence != null) {
            if (lk0Var.S()) {
                lk0Var.X(charSequence);
            }
            wk0 wk0Var = lk0Var.m0;
            zp7 zp7Var = wk0Var.q;
            if (zp7Var == null) {
                zp7Var = new zp7();
                wk0Var.q = zp7Var;
            }
            wk0.f(zp7Var, null);
        }
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // sd2
    public final zvb B2() {
        return null;
    }

    @Override // d50
    public final void C(xl5 xl5Var) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, xl5Var, (byte) 0));
        }
    }

    @Override // an8
    public final boolean C2() {
        return false;
    }

    @Override // an8
    public final View E0() {
        return ((hy3) this.a).J1;
    }

    @Override // an8
    public final boolean F() {
        return false;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // d50
    public final void F1() {
        ((FfmpegAudioRenderer) this.a).b0 = true;
    }

    public final void F2(float f, float f2, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        n72Var.b();
        int i4 = chatAttachAlertPhotoLayout.X0;
        boolean z = n72Var.f;
        chatAttachAlertPhotoLayout.X0 = i;
        n72Var.b();
        boolean z2 = n72Var.f;
        x22 x22Var = chatAttachAlertPhotoLayout.Y0;
        x22Var.b(chatAttachAlertPhotoLayout.j1, bm.M(2.0f), i, chatAttachAlertPhotoLayout.u0(i));
        chatAttachAlertPhotoLayout.W0 = x22Var.c;
        js0 js0Var = chatAttachAlertPhotoLayout.R;
        js0Var.x1(i);
        int i5 = x22Var.d;
        int i6 = x22Var.e;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        if (x20Var.getPaddingLeft() != i5 || x20Var.getPaddingRight() != i6) {
            x20Var.setPadding(i5, x20Var.getPaddingTop(), i6, x20Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    n72Var.j(i4, i);
                } else {
                    n72Var.s(i4);
                }
            } else if (z2) {
                n72Var.i(i);
            }
        }
        int z0 = chatAttachAlertPhotoLayout.z0(i, chatAttachAlertPhotoLayout.W0, chatAttachAlertPhotoLayout.k1);
        if (z0 != chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.V = z0;
            n72Var.g(n72Var.b() - 1);
        }
        boolean z3 = n72Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.H1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f2 = f - chatAttachAlertPhotoLayout.a1.c.i;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        js0Var.g1(i3, Math.round(f2) - x20Var.getPaddingTop());
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final boolean G2() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        if (!chatAttachAlertPhotoLayout.H0 || chatAttachAlertPhotoLayout.n1 || chatAttachAlertPhotoLayout.r1 == null || chatAttachAlertPhotoLayout.j1 <= 0 || chatAttachAlertPhotoLayout.n0 || chatAttachAlertPhotoLayout.p0 || chatAttachAlertPhotoLayout.c0) {
            return false;
        }
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        return (b32Var.N || b32Var.H1 != chatAttachAlertPhotoLayout || b32Var.I1 != null || x20Var.getTranslationY() != 0.0f || x20Var.getFastScroll().n || x20Var.getFastScroll().m0 || PhotoViewer.r0().V0()) ? false : true;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        ((ix1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    public final void H2(fc5 fc5Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        x22 x22Var = chatAttachAlertPhotoLayout.b1;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        n72Var.b();
        boolean z = n72Var.e;
        boolean z2 = false;
        int M = (z && chatAttachAlertPhotoLayout.m1) ? bm.M(56.0f) : 0;
        boolean z3 = chatAttachAlertPhotoLayout.H1;
        int max = Math.max(0, n72Var.s - n72Var.r);
        if (z && !chatAttachAlertPhotoLayout.m1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.Q.getPaddingBottom();
        fc5Var.f = z2;
        fc5Var.g = z3;
        fc5Var.h = max;
        fc5Var.i = M;
        fc5Var.j = paddingBottom;
        for (int i = 2; i <= 6; i++) {
            x22Var.b(chatAttachAlertPhotoLayout.j1, bm.M(2.0f), i, chatAttachAlertPhotoLayout.u0(i));
            int i2 = x22Var.c;
            int i3 = x22Var.b;
            int i4 = x22Var.d;
            int i5 = x22Var.a;
            int l = ds1.l(i5, 1, i3, i2 * i5);
            int z0 = chatAttachAlertPhotoLayout.z0(i, i2, chatAttachAlertPhotoLayout.k1);
            fc5Var.a[i] = i2;
            fc5Var.b[i] = i3;
            fc5Var.c[i] = i4;
            fc5Var.d[i] = l;
            fc5Var.e[i] = z0;
        }
    }

    @Override // yb1
    public final void I(String str) {
        x8 x8Var = (x8) this.a;
        x8Var.finishFragment(false);
        s64 s64Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) s64Var.b;
        x8 x8Var2 = (x8) s64Var.c;
        String str2 = LaunchActivity.D1;
        de deVar = new de(3, null, launchActivity);
        deVar.j0 = false;
        deVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new lz3(deVar, x8Var2, (byte) 13));
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    public final int I2(boolean z) {
        b32 b32Var = (b32) this.a;
        int i = b32Var.o() ? b32Var.C3 : b32Var.B3;
        if (i <= 0) {
            i = ij7.d1().getInt(b32Var.o() ? "kbd_height_land3" : "kbd_height", bm.M(200.0f));
        }
        int i2 = i + b32Var.T.e;
        if (z) {
            i2 += bm.M(200.0f);
        }
        int i3 = b32Var.h0;
        if (i3 <= 0) {
            return i2;
        }
        jx3 j0 = b32Var.j0();
        return Math.max(bm.M(100.0f), Math.min(i2, ((i3 - b32Var.T.c) - b32Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // an8
    public final boolean J0() {
        return false;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    public final void K2(ud1 ud1Var, Thread thread, Throwable th) {
        o13 o13Var = (o13) this.a;
        synchronized (o13Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            rpe.a();
            try {
                try {
                    vmc.a(((y23) o13Var.e.b).b(new m13(o13Var, System.currentTimeMillis(), th, thread, ud1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    @Override // d50
    public final void L() {
        ((FfmpegAudioRenderer) this.a).h0 = true;
    }

    @Override // an8
    public final int L0() {
        return 0;
    }

    public final void L2(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.Z0;
            SharedPreferences.Editor edit = ij7.e1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = x20Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = x20Var.getChildAt(i3);
            if ((childAt instanceof qg8) && (childAt.getTag() instanceof Integer)) {
                n72Var.L((qg8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (n72Var.b() > 30 && b32Var.S0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.X0();
        chatAttachAlertPhotoLayout.m0();
        b32Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        x20Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.U0();
    }

    @Override // a53
    public final void M(Object obj) {
        o33 o33Var = (o33) obj;
        o33Var.getClass();
        jc1 jc1Var = (jc1) this.a;
        if (jc1Var.r() instanceof wu7) {
            jc1Var.resumeWith(new xm9(o33Var));
        }
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    public final void M2() {
        ((vy0) this.a).n0 = false;
    }

    @Override // sd2
    public final boolean N0(long j) {
        return false;
    }

    public final void N2(rm1 rm1Var) {
        ((vy0) this.a).G0 = rm1Var;
    }

    @Override // v63
    public final void O0() {
        ((l63) this.a).e.invalidate();
    }

    @Override // an8
    public final void O1() {
        ((hy3) this.a).A0();
    }

    public final void O2() {
        ((vy0) this.a).show();
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    public final synchronized void Q2() {
        ueb uebVar = (ueb) this.a;
        ReentrantLock reentrantLock = uebVar.a;
        reentrantLock.lock();
        try {
            uebVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    @Override // an8
    public final int R1() {
        return ((hy3) this.a).L1;
    }

    @Override // an8
    public final boolean S() {
        hy3 hy3Var = (hy3) this.a;
        return (hy3Var.J1 == hy3Var.h1 && hy3Var.t1 && "inapp".equals(ij7.s1(hy3Var.a).n4.R0.f)) ? false : true;
    }

    @Override // l4a
    public final ro6 S0() {
        return null;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override // an8
    public final boolean T(boolean z, float f, x7a x7aVar) {
        return false;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return i == ((z5a) this.a).e0;
    }

    @Override // an8
    public final boolean U() {
        return false;
    }

    @Override // an8
    public final int U0() {
        return ((hy3) this.a).K1;
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // sd2
    public final int W() {
        return 0;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override // pr2
    public final void Y0() {
        tq2 tq2Var = (tq2) this.a;
        on0 on0Var = tq2Var.a;
        qr2 qr2Var = tq2Var.w;
        on0Var.a(qr2Var.n && qr2Var.l == 0, true);
        tq2Var.d.h3.O(true);
    }

    @Override // sd2
    public final um8 Y1() {
        return null;
    }

    @Override // an8
    public final float Z1() {
        return 0.0f;
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    @Override // sd2
    public final boolean b() {
        return false;
    }

    @Override // sd2
    public final boolean b2(long j) {
        return false;
    }

    @Override // v3a
    public final void c(int i, boolean z) {
        up0 up0Var = ((np0) this.a).d;
        up0Var.e0 = i;
        up0Var.K0(true);
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    @Override // pr2
    public final void close() {
        ((tq2) this.a).finishFragment();
    }

    @Override // an8
    public final boolean d1() {
        return false;
    }

    @Override // d50
    public final void e(int i) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be((Object) vj2Var, i, (byte) 5));
        }
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // je6
    public final void e2(int i, int i2) {
        ((fg9) this.a).n(i, i2, null);
    }

    @Override // an8
    public final void f() {
        b9d b9dVar = ((hy3) this.a).i1;
        if (b9dVar == null || !b9dVar.x) {
            return;
        }
        b9dVar.a.f0();
        b9dVar.n();
        b9dVar.g0.d(true, true);
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(xa7 xa7Var) {
        return true;
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // an8
    public final boolean g1() {
        return false;
    }

    @Override // an8
    public final long getDuration() {
        return 0L;
    }

    @Override // rm8
    public final void h(xa7 xa7Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.O0(true);
        }
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override // d50
    public final void h1() {
        ((FfmpegAudioRenderer) this.a).u();
    }

    @Override // pr2
    public final void i0(long j) {
        ((tq2) this.a).presentFragment(gw1.da(j));
    }

    @Override // d50
    public final void j(boolean z) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new vkc((byte) 3, vj2Var, z));
        }
    }

    @Override // cmb
    public final void j0(long j, int i, ke8 ke8Var) {
        y91 y91Var = (y91) this.a;
        if (y91Var.b == null) {
            ke8Var.run();
        }
        y91Var.b.post(ke8Var);
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // an8
    public final boolean k() {
        return false;
    }

    @Override // sd2
    public final boolean k0() {
        return false;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override // je6
    public final void l1(int i, int i2) {
        ((fg9) this.a).q(i, i2);
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
        z5a z5aVar = (z5a) this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            z5aVar.K.add(((k4a) arrayList.get(i)).a);
        }
        wl3 wl3Var = z5aVar.V;
        if (wl3Var != null) {
            wl3Var.d(z5aVar.E0 > 0, false);
        }
        z5aVar.f();
    }

    @Override // sd2
    public final boolean m() {
        return true;
    }

    @Override // rm8
    public final TextureView m0() {
        return null;
    }

    @Override // an8
    public final uo8 m1() {
        return null;
    }

    @Override // an8
    public final long n() {
        return 0L;
    }

    @Override // v3a
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override // a53
    public final void onResult(Object obj) {
        w33 w33Var = (w33) obj;
        w33Var.getClass();
        jc1 jc1Var = (jc1) this.a;
        if (jc1Var.r() instanceof wu7) {
            jc1Var.resumeWith(w33Var);
        }
    }

    @Override // d50
    public final void p(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.i0 = true;
        vj2 vj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu((Object) vj2Var, j, (byte) 2));
        }
    }

    @Override // an8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // sd2
    public final void q() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(((fh1) this.a).n.getParentActivity(), o21.g);
    }

    @Override // je6
    public final void q0(int i, int i2) {
        ((fg9) this.a).p(i, i2);
    }

    @Override // an8
    public final View r0(LaunchActivity launchActivity) {
        return null;
    }

    @Override // an8
    public final boolean r1() {
        return false;
    }

    @Override // l4a
    public final void s(int i) {
        z5a z5aVar = (z5a) this.a;
        z5aVar.E0--;
        z5aVar.f0 = i;
        if (z5aVar.g0 != i) {
            z5aVar.s.clear();
        }
        if (z5aVar.h0 != i) {
            z5aVar.J.clear();
        }
        z5aVar.O = true;
        wl3 wl3Var = z5aVar.V;
        if (wl3Var != null) {
            wl3Var.d(z5aVar.E0 > 0, true);
        }
        z5aVar.f();
        wl3 wl3Var2 = z5aVar.V;
        if (wl3Var2 != null) {
            wl3Var2.c();
        }
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    @Override // an8
    public final int v() {
        return 0;
    }

    @Override // d50
    public final void v0(xl5 xl5Var) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, xl5Var, (byte) 1));
        }
    }

    @Override // an8
    public final void v1() {
        hy3 hy3Var = (hy3) this.a;
        hy3Var.I1 = null;
        hy3Var.z0();
    }

    @Override // an8
    public final boolean v2() {
        return true;
    }

    @Override // cmb
    public final boolean w(long j, int i, int i2, int i3, dmb dmbVar) {
        y91 y91Var = (y91) this.a;
        if (y91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= y91Var.b.getChildCount()) {
                    break;
                }
                View childAt = y91Var.b.getChildAt(i4);
                if (childAt instanceof v91) {
                    v91 v91Var = (v91) childAt;
                    if (v91Var.n != null) {
                        for (int i5 = 0; i5 < v91Var.n.size(); i5++) {
                            ArrayList arrayList = ((w91) v91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = v91Var.n.keyAt(i5);
                                y91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) v91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    dmbVar.c = imageReceiver;
                                    mh0 mh0Var = y91Var.j0;
                                    if (mh0Var == null) {
                                        mh0Var = new mh0(this, (byte) 25);
                                        y91Var.j0 = mh0Var;
                                    }
                                    dmbVar.e = mh0Var;
                                    dmbVar.a = v91Var;
                                    dmbVar.g = y91Var.fragmentView;
                                    dmbVar.h = bm.M(36.0f);
                                    dmbVar.i = y91Var.fragmentView.getBottom();
                                    dmbVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        return null;
    }

    @Override // d50
    public final void x1(Exception exc) {
        zpd.d("DecoderAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override // d50
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new u40((Object) vj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
        return false;
    }

    @Override // je6
    public final void z(int i, int i2) {
        ((fg9) this.a).j(i, i2);
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        return false;
    }

    @Override // v22
    public final void B0() {
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // v22
    public final void M0() {
    }

    @Override // d50
    public final void O() {
    }

    @Override // an8
    public final void P0() {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // v3a
    public final void d() {
    }

    @Override // sd2
    public final void k1() {
    }

    @Override // an8
    public final void l() {
    }

    @Override // d50
    public final void n2() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // v63
    public final void r2() {
    }

    @Override // sd2
    public final void s2() {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // sd2
    public final void z2() {
    }

    @Override // an8
    public final void A0(View view) {
    }

    @Override // an8
    public final void D2(int i) {
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
    }

    @Override // sd2
    public final void E1(ua7 ua7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // an8
    public final void K0(en8 en8Var) {
    }

    @Override // an8
    public final void K1(View view) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // yb1
    public final void P1(oo7 oo7Var) {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // an8
    public final void W0(float f) {
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
    }

    @Override // v3a
    public final void a(float f) {
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void b0(xa7 xa7Var) {
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void e0(int i) {
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
    }

    @Override // an8
    public final void g(long j) {
    }

    @Override // v63
    public final void g2(boolean z) {
    }

    @Override // cmb
    public final void i(boolean z) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // sd2
    public final void l0(xa7 xa7Var) {
    }

    @Override // sd2
    public final void n0(String str) {
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
    }

    @Override // an8
    public final void o(View view) {
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // v63
    public final void q1(boolean z) {
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
    }

    @Override // an8
    public final void s0(View view) {
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
    }

    @Override // rm8
    public final void w0(xa7 xa7Var) {
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void a2(String str, String str2) {
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // an8
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // an8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override // an8
    public final void p2(Canvas canvas, int i, int i2) {
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rjd(Context context, byte b2) {
        this(context, (rxb) null);
        String e;
        switch (b2) {
            case 12:
                break;
            default:
                ueb a = ueb.a(context);
                this.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(ueb.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                        break;
                    } catch (JSONException unused) {
                        return;
                    }
                }
                break;
        }
    }

    public rjd(int i, int i2, int... iArr) {
        sx5[] sx5VarArr = new sx5[(iArr.length / 2) + 1];
        this.a = sx5VarArr;
        sx5 sx5Var = new sx5(i, i2);
        int i3 = 0;
        sx5VarArr[0] = sx5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((sx5[]) this.a)[i4] = new sx5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public /* synthetic */ rjd(Object obj) {
        this.a = obj;
    }

    public rjd(Context context, rxb rxbVar) {
        vy0 vy0Var = new vy0(1, rxbVar, context, false);
        this.a = vy0Var;
        vy0Var.G();
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // sd2
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
