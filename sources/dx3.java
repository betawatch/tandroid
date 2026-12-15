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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dx3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ dx3() {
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
        yu6 yu6Var = (yu6) this.b;
        ab7 ab7Var = yu6Var.a;
        xoc xocVar = yu6Var.b;
        if (ab7Var == null || xocVar == null) {
            return;
        }
        String str2 = xocVar.o;
        long j2 = xocVar.p;
        long j3 = xocVar.a;
        long j4 = xocVar.c;
        long j5 = xocVar.b;
        int i5 = xocVar.k;
        int i6 = xocVar.l;
        int i7 = xocVar.g;
        int i8 = xocVar.h;
        int i9 = xocVar.i;
        int i10 = xocVar.n;
        int i11 = xocVar.m;
        int i12 = xocVar.j;
        boolean z = si3.B(ab7.B0(ab7Var.k)) || xocVar.U;
        File file2 = new File(ab7Var.k.attachPath);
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
            bg4.b(sb.toString());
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
                long j6 = xocVar.v;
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
        if (!xocVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && xocVar.H == null && xocVar.G == null && xocVar.B == null && xocVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !xocVar.s && j3 == -1 && xocVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        j80 j80Var = new j80(y, xocVar, file3, yu6Var);
        xocVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, j80Var, xocVar);
        of.soundInfos.addAll(xocVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = xocVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = xocVar.V;
            }
        }
        if (o21.a) {
            bg4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        xoc xocVar2 = yu6Var.b;
        boolean z6 = xocVar2.W;
        if (z6) {
            xocVar2.W = false;
        }
        bm.f3(new au6(y, z5, true, yu6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                lx3 lx3Var = (lx3) this.b;
                dx3 dx3Var = lx3Var.P;
                ex3 ex3Var = lx3Var.a;
                if (lx3Var.E || ex3Var == null || !lx3Var.N || lx3Var.w || bm.D || bm.E || !bm.R1()) {
                    return;
                }
                ex3Var.requestFocus();
                kx3 kx3Var = lx3Var.Q;
                if (kx3Var != null) {
                    ((b32) ((akd) kx3Var).a).w(ex3Var);
                } else {
                    bm.H3(ex3Var);
                }
                bm.r(dx3Var);
                bm.g3(dx3Var, 100L);
                return;
            case 1:
                vl4 vl4Var = (vl4) ((k8) this.b).d;
                if (!vl4Var.a || ((ArrayList) vl4Var.c).isEmpty() || ((AnimatorSet) vl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) vl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                o54 o54Var = (o54) this.b;
                if (o54Var.C0.s == null) {
                    o54Var.Y1 = false;
                    o54Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            bg4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (o21.a) {
                        bg4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                fk4 fk4Var = (fk4) this.b;
                if (fk4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + fk4Var.r0;
                    fk4Var.r0 = f2;
                    fk4Var.setAnimationIdicatorProgress(fk4Var.k0.getInterpolation(f2));
                    float f3 = fk4Var.r0;
                    if (f3 > 1.0f) {
                        fk4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        bm.f3(fk4Var.x0);
                        return;
                    }
                    fk4Var.Q = false;
                    fk4Var.setEnabled(true);
                    ak4 ak4Var = fk4Var.K;
                    if (ak4Var != null) {
                        ak4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                yk4 yk4Var = (yk4) this.b;
                if (yk4Var.N) {
                    yk4Var.f.clear();
                    yk4Var.n.clear();
                    yk4Var.r.clear();
                    cg9 cg9Var = yk4Var.d;
                    if (cg9Var != null) {
                        cg9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                am4 am4Var = (am4) this.b;
                Context n = am4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                am4Var.D0.d(1);
                wk0 wk0Var = am4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                cq7 cq7Var = wk0Var.y;
                if (cq7Var == null) {
                    cq7Var = new cq7();
                    wk0Var.y = cq7Var;
                }
                wk0.f(cq7Var, string);
                return;
            case 7:
                gq4 gq4Var = (gq4) this.b;
                gq4Var.k();
                gq4Var.j();
                gq4Var.f.setAlpha(1.0f);
                return;
            case 8:
                dt4 dt4Var = (dt4) this.b;
                if (dt4Var.Z != null) {
                    dt4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                bm.g3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((hu4) this.b).A(true);
                return;
            case 11:
                kv4 kv4Var = (kv4) this.b;
                if (kv4Var.G.get()) {
                    kv4Var.invalidate();
                    kv4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                y95 y95Var = (y95) this.b;
                if (y95Var.d && y95Var.e && y95Var.k != null) {
                    if (SystemClock.elapsedRealtime() - y95Var.l >= 30000) {
                        y95Var.f("heartbeat timed out");
                        return;
                    }
                    y95Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - y95Var.l) + " ms ago");
                    y95Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    bm.g3(this, 15000L);
                    return;
                }
                return;
            case 13:
                uf5 uf5Var = ((gd5) this.b).b;
                uf5Var.s1.setAnimation(uf5Var.z2);
                uf5Var.B2 = false;
                return;
            case 14:
                jh5 jh5Var = (jh5) this.b;
                if (jh5Var.w) {
                    jh5Var.i(false);
                    bm.g3(this, 250L);
                    return;
                }
                return;
            case 15:
                qd5 qd5Var = (qd5) this.b;
                if (!qd5Var.b || qd5Var.R0.p2 != null) {
                    bm.g3(qd5Var.i0, 3000L);
                    return;
                } else {
                    qd5Var.h0 = false;
                    qd5Var.setUiVisible(false);
                    return;
                }
            case 16:
                iy5 iy5Var = (iy5) this.b;
                try {
                    int v0 = cyb.v0(null, cyb.X5, false);
                    hy5 hy5Var = iy5Var.J;
                    if (hy5Var == null || iy5Var.fragmentView == null || iy5Var.P == v0) {
                        return;
                    }
                    iy5Var.P = v0;
                    hy5Var.postRunnable(new f33((Object) hy5Var, v0, (byte) 18));
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 17:
                if (((hy5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hy5 hy5Var2 = (hy5) this.b;
                    if (hy5Var2.e.equals(hy5Var2.b.eglGetCurrentContext())) {
                        hy5 hy5Var3 = (hy5) this.b;
                        break;
                    }
                    hy5 hy5Var4 = (hy5) this.b;
                    EGL10 egl10 = hy5Var4.b;
                    EGLDisplay eGLDisplay = hy5Var4.c;
                    EGLSurface eGLSurface = hy5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, hy5Var4.e)) {
                        if (o21.a) {
                            o40.x(((hy5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((hy5) this.b).s, 16L);
                    Intro.setPage(((hy5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r5.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    hy5 hy5Var5 = (hy5) this.b;
                    hy5Var5.b.eglSwapBuffers(hy5Var5.c, hy5Var5.f);
                    hy5 hy5Var6 = (hy5) this.b;
                    hy5Var6.s = currentTimeMillis;
                    if (hy5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((hy5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    hy5 hy5Var7 = (hy5) this.b;
                    hy5Var7.postRunnable(hy5Var7.x, Math.max(((long) (1000.0f / hy5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                kz5 kz5Var = (kz5) this.b;
                lz5 lz5Var = kz5Var.E;
                yy5 yy5Var = lz5Var.L1;
                if (yy5Var != null && yy5Var.getAdapter() != null) {
                    lz5Var.L1.getClass();
                    int T = RecyclerView.T(kz5Var);
                    if (T >= 0) {
                        lz5Var.J1.t(lz5Var.L1.V(kz5Var), T);
                    }
                }
                bm.f3(this);
                return;
            case 19:
                y06 y06Var = (y06) this.b;
                v06 v06Var = y06Var.y;
                if (y06Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = y06Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    pg9 layoutManager = y06Var.I.getLayoutManager();
                    Rect rect = y06Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        y06Var.R = rect;
                    }
                    layoutManager.c(y06Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (y06Var.s + y06Var.n);
                        i = (i3 - y06Var.R.left) - y06Var.I.getPaddingLeft();
                        float f5 = y06Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((y06Var.c.a.getWidth() + i3) + y06Var.R.right) - (y06Var.I.getWidth() - y06Var.I.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (y06Var.w + y06Var.r);
                        int paddingTop = (i4 - y06Var.R.top) - y06Var.I.getPaddingTop();
                        float f6 = y06Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((y06Var.c.a.getHeight() + i4) + y06Var.R.bottom) - (y06Var.I.getHeight() - y06Var.I.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = y06Var.c.a.getWidth();
                        y06Var.I.getWidth();
                        i = v06Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = y06Var.c.a.getHeight();
                        y06Var.I.getHeight();
                        i2 = v06Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        y06Var.S = Long.MIN_VALUE;
                        return;
                    }
                    if (y06Var.S == Long.MIN_VALUE) {
                        y06Var.S = currentTimeMillis3;
                    }
                    y06Var.I.scrollBy(i, i2);
                    eh9 eh9Var = y06Var.c;
                    if (eh9Var != null) {
                        y06Var.p(eh9Var);
                    }
                    y06Var.I.removeCallbacks(y06Var.J);
                    RecyclerView recyclerView = y06Var.I;
                    WeakHashMap weakHashMap = rrc.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                g74 g74Var = ((yk8) this.b).t0;
                if (g74Var instanceof wvb) {
                    ((wvb) g74Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.Z0 == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            bg4.b("lock app");
                        }
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            px7.n(dlc.t0).Y();
                        } catch (Exception e2) {
                            bg4.g(e2, true);
                        }
                    } else if (o21.a) {
                        bg4.b("didn't pass lock check");
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                f96 f96Var = (f96) this.b;
                f96Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = f96Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((cq7) this.b).a) {
                    obj = ((cq7) this.b).f;
                    ((cq7) this.b).f = cq7.k;
                }
                ((cq7) this.b).i(obj);
                return;
            case 24:
                ((hh6) this.b).c();
                return;
            case 25:
                ym6 ym6Var = (ym6) this.b;
                if (ym6Var.h == this) {
                    ym6Var.n();
                    bm.g3(ym6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                f17 f17Var = (f17) this.b;
                f17Var.i(true);
                f17Var.V.requestLayout();
                f17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new uq(f17Var, (byte) 4));
                return;
            case 28:
                f17 f17Var2 = ((d17) this.b).b;
                if (f17Var2.d0 != null) {
                    f17Var2.d0 = null;
                    if (f17Var2.t0) {
                        f17Var2.q(f17Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            default:
                cc7 cc7Var = (cc7) this.b;
                ValueAnimator valueAnimator = cc7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                cc7Var.h.start();
                return;
        }
    }

    public /* synthetic */ dx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
