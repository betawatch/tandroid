// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.WeakHashMap;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ow3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ow3() {
        this.a = (byte) 26;
    }

    private final void a() {
        File file;
        int i;
        String str;
        int i2;
        int i3;
        int i4;
        long j;
        MediaController y = MediaController.y();
        au6 au6Var = (au6) this.b;
        ca7 ca7Var = au6Var.a;
        wmc wmcVar = au6Var.b;
        if (ca7Var == null || wmcVar == null) {
            return;
        }
        String str2 = wmcVar.o;
        long j2 = wmcVar.p;
        long j3 = wmcVar.a;
        long j4 = wmcVar.c;
        long j5 = wmcVar.b;
        int i5 = wmcVar.k;
        int i6 = wmcVar.l;
        int i7 = wmcVar.g;
        int i8 = wmcVar.h;
        int i9 = wmcVar.i;
        int i10 = wmcVar.n;
        int i11 = wmcVar.m;
        int i12 = wmcVar.j;
        boolean z = fi3.B(ca7.B0(ca7Var.k)) || wmcVar.U;
        File file2 = new File(ca7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (o21.a) {
            file = file2;
            StringBuilder sb = new StringBuilder("begin convert ");
            sb.append(str2);
            sb.append(" startTime = ");
            sb.append(j3);
            sb.append(" avatarStartTime = ");
            sb.append(j4);
            sb.append(" endTime ");
            sb.append(j5);
            sb.append(" rWidth = ");
            sb.append(i5);
            sb.append(" rHeight = ");
            sb.append(i6);
            sb.append(" rotation = ");
            sb.append(i7);
            sb.append(" oWidth = ");
            sb.append(i8);
            sb.append(" oHeight = ");
            sb.append(i9);
            sb.append(" framerate = ");
            sb.append(i10);
            sb.append(" bitrate = ");
            i = i11;
            sb.append(i);
            str = str2;
            sb.append(" originalBitrate = ");
            i2 = i12;
            sb.append(i2);
            lf4.b(sb.toString());
        } else {
            file = file2;
            i = i11;
            str = str2;
            i2 = i12;
        }
        String str3 = str == null ? "" : str;
        if (j3 <= 0 || j5 <= 0) {
            i3 = i2;
            if (j5 > 0) {
                i4 = i;
                j = j5;
            } else {
                i4 = i;
                long j6 = wmcVar.v;
                if (j3 > 0) {
                    j6 -= j3;
                }
                j = j6;
            }
        } else {
            j = j5 - j3;
            i3 = i2;
            i4 = i;
        }
        if (i10 == 0) {
            i10 = 25;
        } else if (i10 > 59) {
            i10 = 59;
        }
        if (i7 == 90 || i7 == 270) {
            i6 = i5;
            i5 = i6;
        }
        if (!wmcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && wmcVar.H == null && wmcVar.G == null && wmcVar.B == null && wmcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !wmcVar.s && j3 == -1 && wmcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        i80 i80Var = new i80(y, wmcVar, file3, au6Var);
        wmcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, i80Var, wmcVar);
        of.soundInfos.addAll(wmcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = wmcVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = wmcVar.V;
            }
        }
        if (o21.a) {
            lf4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        wmc wmcVar2 = au6Var.b;
        boolean z6 = wmcVar2.W;
        if (z6) {
            wmcVar2.W = false;
        }
        am.f3(new bt6(y, z5, true, au6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x018e, code lost:
    
        if (r12 > 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0281, code lost:
    
        if (r0.f.equals(r0.b.eglGetCurrentSurface(12377)) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016c, code lost:
    
        if (r12 < 0) goto L80;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int height;
        Object obj;
        float f = 0.0f;
        int i2 = 0;
        switch (this.a) {
            case 0:
                vw3 vw3Var = (vw3) this.b;
                ow3 ow3Var = vw3Var.P;
                pw3 pw3Var = vw3Var.a;
                if (vw3Var.E || pw3Var == null || !vw3Var.N || vw3Var.w || am.D || am.E || !am.R1()) {
                    return;
                }
                pw3Var.requestFocus();
                uw3 uw3Var = vw3Var.Q;
                if (uw3Var != null) {
                    ((b32) ((xhd) uw3Var).a).w(pw3Var);
                } else {
                    am.H3(pw3Var);
                }
                am.r(ow3Var);
                am.g3(ow3Var, 100L);
                return;
            case 1:
                hl4 hl4Var = (hl4) ((k8) this.b).d;
                if (!hl4Var.a || ((ArrayList) hl4Var.c).isEmpty() || ((AnimatorSet) hl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) hl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                y44 y44Var = (y44) this.b;
                if (y44Var.C0.s == null) {
                    y44Var.Y1 = false;
                    y44Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (am.q2(true)) {
                        if (o21.a) {
                            lf4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (o21.a) {
                        lf4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                rj4 rj4Var = (rj4) this.b;
                if (rj4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + rj4Var.r0;
                    rj4Var.r0 = f2;
                    rj4Var.setAnimationIdicatorProgress(rj4Var.k0.getInterpolation(f2));
                    float f3 = rj4Var.r0;
                    if (f3 > 1.0f) {
                        rj4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        am.f3(rj4Var.x0);
                        return;
                    }
                    rj4Var.Q = false;
                    rj4Var.setEnabled(true);
                    mj4 mj4Var = rj4Var.K;
                    if (mj4Var != null) {
                        mj4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                kk4 kk4Var = (kk4) this.b;
                if (kk4Var.N) {
                    kk4Var.f.clear();
                    kk4Var.n.clear();
                    kk4Var.r.clear();
                    xe9 xe9Var = kk4Var.d;
                    if (xe9Var != null) {
                        xe9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                kl4 kl4Var = (kl4) this.b;
                Context n = kl4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                kl4Var.D0.d(1);
                wk0 wk0Var = kl4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                dp7 dp7Var = wk0Var.y;
                if (dp7Var == null) {
                    dp7Var = new dp7();
                    wk0Var.y = dp7Var;
                }
                wk0.f(dp7Var, string);
                return;
            case 7:
                rp4 rp4Var = (rp4) this.b;
                rp4Var.k();
                rp4Var.j();
                rp4Var.f.setAlpha(1.0f);
                return;
            case 8:
                os4 os4Var = (os4) this.b;
                if (os4Var.Z != null) {
                    os4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                am.g3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((st4) this.b).A(true);
                return;
            case 11:
                uu4 uu4Var = (uu4) this.b;
                if (uu4Var.G.get()) {
                    uu4Var.invalidate();
                    uu4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                f95 f95Var = (f95) this.b;
                if (f95Var.d && f95Var.e && f95Var.k != null) {
                    if (SystemClock.elapsedRealtime() - f95Var.l >= 30000) {
                        f95Var.f("heartbeat timed out");
                        return;
                    }
                    f95Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - f95Var.l) + " ms ago");
                    f95Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    am.g3(this, 15000L);
                    return;
                }
                return;
            case 13:
                xe5 xe5Var = ((jc5) this.b).b;
                xe5Var.s1.setAnimation(xe5Var.z2);
                xe5Var.B2 = false;
                return;
            case 14:
                mg5 mg5Var = (mg5) this.b;
                if (mg5Var.w) {
                    mg5Var.i(false);
                    am.g3(this, 250L);
                    return;
                }
                return;
            case 15:
                tc5 tc5Var = (tc5) this.b;
                if (!tc5Var.b || tc5Var.R0.p2 != null) {
                    am.g3(tc5Var.i0, 3000L);
                    return;
                } else {
                    tc5Var.h0 = false;
                    tc5Var.setUiVisible(false);
                    return;
                }
            case 16:
                kx5 kx5Var = (kx5) this.b;
                try {
                    int x0 = jwb.x0(null, jwb.d6, false);
                    jx5 jx5Var = kx5Var.J;
                    if (jx5Var == null || kx5Var.fragmentView == null || kx5Var.P == x0) {
                        return;
                    }
                    kx5Var.P = x0;
                    jx5Var.postRunnable(new t23((Object) jx5Var, x0, (byte) 18));
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 17:
                if (((jx5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    jx5 jx5Var2 = (jx5) this.b;
                    if (jx5Var2.e.equals(jx5Var2.b.eglGetCurrentContext())) {
                        jx5 jx5Var3 = (jx5) this.b;
                        break;
                    }
                    jx5 jx5Var4 = (jx5) this.b;
                    EGL10 egl10 = jx5Var4.b;
                    EGLDisplay eGLDisplay = jx5Var4.c;
                    EGLSurface eGLSurface = jx5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, jx5Var4.e)) {
                        if (o21.a) {
                            j10.w(((jx5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((jx5) this.b).s, 16L);
                    Intro.setPage(((jx5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r5.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    jx5 jx5Var5 = (jx5) this.b;
                    jx5Var5.b.eglSwapBuffers(jx5Var5.c, jx5Var5.f);
                    jx5 jx5Var6 = (jx5) this.b;
                    jx5Var6.s = currentTimeMillis;
                    if (jx5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((jx5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    jx5 jx5Var7 = (jx5) this.b;
                    jx5Var7.postRunnable(jx5Var7.x, Math.max(((long) (1000.0f / jx5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                my5 my5Var = (my5) this.b;
                ny5 ny5Var = my5Var.E;
                ay5 ay5Var = ny5Var.L1;
                if (ay5Var != null && ay5Var.getAdapter() != null) {
                    ny5Var.L1.getClass();
                    int S = RecyclerView.S(my5Var);
                    if (S >= 0) {
                        ny5Var.J1.t(ny5Var.L1.U(my5Var), S);
                    }
                }
                am.f3(this);
                return;
            case 19:
                a06 a06Var = (a06) this.b;
                xz5 xz5Var = a06Var.y;
                if (a06Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = a06Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    kf9 layoutManager = a06Var.I.getLayoutManager();
                    Rect rect = a06Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        a06Var.R = rect;
                    }
                    layoutManager.c(a06Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (a06Var.s + a06Var.n);
                        i = (i3 - a06Var.R.left) - a06Var.I.getPaddingLeft();
                        float f5 = a06Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((a06Var.c.a.getWidth() + i3) + a06Var.R.right) - (a06Var.I.getWidth() - a06Var.I.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (a06Var.w + a06Var.r);
                        int paddingTop = (i4 - a06Var.R.top) - a06Var.I.getPaddingTop();
                        float f6 = a06Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((a06Var.c.a.getHeight() + i4) + a06Var.R.bottom) - (a06Var.I.getHeight() - a06Var.I.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = a06Var.c.a.getWidth();
                        a06Var.I.getWidth();
                        i = xz5Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = a06Var.c.a.getHeight();
                        a06Var.I.getHeight();
                        i2 = xz5Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        a06Var.S = Long.MIN_VALUE;
                        return;
                    }
                    if (a06Var.S == Long.MIN_VALUE) {
                        a06Var.S = currentTimeMillis3;
                    }
                    a06Var.I.scrollBy(i, i2);
                    zf9 zf9Var = a06Var.c;
                    if (zf9Var != null) {
                        a06Var.p(zf9Var);
                    }
                    a06Var.I.removeCallbacks(a06Var.J);
                    RecyclerView recyclerView = a06Var.I;
                    WeakHashMap weakHashMap = qpc.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                p64 p64Var = ((vj8) this.b).s0;
                if (p64Var instanceof bub) {
                    ((bub) p64Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.Z0 == this) {
                    if (am.q2(true)) {
                        if (o21.a) {
                            lf4.b("lock app");
                        }
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            pw7.n(djc.t0).Y();
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                        }
                    } else if (o21.a) {
                        lf4.b("didn't pass lock check");
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                h86 h86Var = (h86) this.b;
                h86Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = h86Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((dp7) this.b).a) {
                    obj = ((dp7) this.b).f;
                    ((dp7) this.b).f = dp7.k;
                }
                ((dp7) this.b).i(obj);
                return;
            case 24:
                ((jg6) this.b).b();
                return;
            case 25:
                am6 am6Var = (am6) this.b;
                if (am6Var.h == this) {
                    am6Var.n();
                    am.g3(am6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                i07 i07Var = (i07) this.b;
                i07Var.i(true);
                i07Var.V.requestLayout();
                i07Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new tq(i07Var, (byte) 4));
                return;
            case 28:
                i07 i07Var2 = ((g07) this.b).b;
                if (i07Var2.d0 != null) {
                    i07Var2.d0 = null;
                    if (i07Var2.t0) {
                        i07Var2.q(i07Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            default:
                eb7 eb7Var = (eb7) this.b;
                ValueAnimator valueAnimator = eb7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                eb7Var.h.start();
                return;
        }
    }

    public /* synthetic */ ow3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
