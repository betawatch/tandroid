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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bx3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ bx3() {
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
        vu6 vu6Var = (vu6) this.b;
        xa7 xa7Var = vu6Var.a;
        qoc qocVar = vu6Var.b;
        if (xa7Var == null || qocVar == null) {
            return;
        }
        String str2 = qocVar.o;
        long j2 = qocVar.p;
        long j3 = qocVar.a;
        long j4 = qocVar.c;
        long j5 = qocVar.b;
        int i5 = qocVar.k;
        int i6 = qocVar.l;
        int i7 = qocVar.g;
        int i8 = qocVar.h;
        int i9 = qocVar.i;
        int i10 = qocVar.n;
        int i11 = qocVar.m;
        int i12 = qocVar.j;
        boolean z = ri3.B(xa7.B0(xa7Var.k)) || qocVar.U;
        File file2 = new File(xa7Var.k.attachPath);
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
            zf4.b(sb.toString());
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
                long j6 = qocVar.v;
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
        if (!qocVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && qocVar.H == null && qocVar.G == null && qocVar.B == null && qocVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !qocVar.s && j3 == -1 && qocVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        j80 j80Var = new j80(y, qocVar, file3, vu6Var);
        qocVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, j80Var, qocVar);
        of.soundInfos.addAll(qocVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = qocVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = qocVar.V;
            }
        }
        if (o21.a) {
            zf4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        qoc qocVar2 = vu6Var.b;
        boolean z6 = qocVar2.W;
        if (z6) {
            qocVar2.W = false;
        }
        bm.f3(new wt6(y, z5, true, vu6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                jx3 jx3Var = (jx3) this.b;
                bx3 bx3Var = jx3Var.P;
                cx3 cx3Var = jx3Var.a;
                if (jx3Var.E || cx3Var == null || !jx3Var.N || jx3Var.w || bm.D || bm.E || !bm.R1()) {
                    return;
                }
                cx3Var.requestFocus();
                ix3 ix3Var = jx3Var.Q;
                if (ix3Var != null) {
                    ((b32) ((rjd) ix3Var).a).v(cx3Var);
                } else {
                    bm.H3(cx3Var);
                }
                bm.r(bx3Var);
                bm.g3(bx3Var, 100L);
                return;
            case 1:
                tl4 tl4Var = (tl4) ((k8) this.b).d;
                if (!tl4Var.a || ((ArrayList) tl4Var.c).isEmpty() || ((AnimatorSet) tl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) tl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                m54 m54Var = (m54) this.b;
                if (m54Var.C0.s == null) {
                    m54Var.Y1 = false;
                    m54Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            zf4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (o21.a) {
                        zf4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                dk4 dk4Var = (dk4) this.b;
                if (dk4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + dk4Var.r0;
                    dk4Var.r0 = f2;
                    dk4Var.setAnimationIdicatorProgress(dk4Var.k0.getInterpolation(f2));
                    float f3 = dk4Var.r0;
                    if (f3 > 1.0f) {
                        dk4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        bm.f3(dk4Var.x0);
                        return;
                    }
                    dk4Var.Q = false;
                    dk4Var.setEnabled(true);
                    yj4 yj4Var = dk4Var.K;
                    if (yj4Var != null) {
                        yj4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                wk4 wk4Var = (wk4) this.b;
                if (wk4Var.N) {
                    wk4Var.f.clear();
                    wk4Var.n.clear();
                    wk4Var.r.clear();
                    zf9 zf9Var = wk4Var.d;
                    if (zf9Var != null) {
                        zf9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                yl4 yl4Var = (yl4) this.b;
                Context n = yl4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                yl4Var.D0.d(1);
                wk0 wk0Var = yl4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                zp7 zp7Var = wk0Var.y;
                if (zp7Var == null) {
                    zp7Var = new zp7();
                    wk0Var.y = zp7Var;
                }
                wk0.f(zp7Var, string);
                return;
            case 7:
                eq4 eq4Var = (eq4) this.b;
                eq4Var.k();
                eq4Var.j();
                eq4Var.f.setAlpha(1.0f);
                return;
            case 8:
                bt4 bt4Var = (bt4) this.b;
                if (bt4Var.Z != null) {
                    bt4Var.j();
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
                ((fu4) this.b).A(true);
                return;
            case 11:
                iv4 iv4Var = (iv4) this.b;
                if (iv4Var.G.get()) {
                    iv4Var.invalidate();
                    iv4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                w95 w95Var = (w95) this.b;
                if (w95Var.d && w95Var.e && w95Var.k != null) {
                    if (SystemClock.elapsedRealtime() - w95Var.l >= 30000) {
                        w95Var.f("heartbeat timed out");
                        return;
                    }
                    w95Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - w95Var.l) + " ms ago");
                    w95Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    bm.g3(this, 15000L);
                    return;
                }
                return;
            case 13:
                sf5 sf5Var = ((ed5) this.b).b;
                sf5Var.s1.setAnimation(sf5Var.z2);
                sf5Var.B2 = false;
                return;
            case 14:
                hh5 hh5Var = (hh5) this.b;
                if (hh5Var.w) {
                    hh5Var.i(false);
                    bm.g3(this, 250L);
                    return;
                }
                return;
            case 15:
                od5 od5Var = (od5) this.b;
                if (!od5Var.b || od5Var.R0.p2 != null) {
                    bm.g3(od5Var.i0, 3000L);
                    return;
                } else {
                    od5Var.h0 = false;
                    od5Var.setUiVisible(false);
                    return;
                }
            case 16:
                gy5 gy5Var = (gy5) this.b;
                try {
                    int v0 = vxb.v0(null, vxb.X5, false);
                    fy5 fy5Var = gy5Var.J;
                    if (fy5Var == null || gy5Var.fragmentView == null || gy5Var.P == v0) {
                        return;
                    }
                    gy5Var.P = v0;
                    fy5Var.postRunnable(new f33((Object) fy5Var, v0, (byte) 18));
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 17:
                if (((fy5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    fy5 fy5Var2 = (fy5) this.b;
                    if (fy5Var2.e.equals(fy5Var2.b.eglGetCurrentContext())) {
                        fy5 fy5Var3 = (fy5) this.b;
                        break;
                    }
                    fy5 fy5Var4 = (fy5) this.b;
                    EGL10 egl10 = fy5Var4.b;
                    EGLDisplay eGLDisplay = fy5Var4.c;
                    EGLSurface eGLSurface = fy5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, fy5Var4.e)) {
                        if (o21.a) {
                            o40.x(((fy5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((fy5) this.b).s, 16L);
                    Intro.setPage(((fy5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r5.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    fy5 fy5Var5 = (fy5) this.b;
                    fy5Var5.b.eglSwapBuffers(fy5Var5.c, fy5Var5.f);
                    fy5 fy5Var6 = (fy5) this.b;
                    fy5Var6.s = currentTimeMillis;
                    if (fy5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((fy5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    fy5 fy5Var7 = (fy5) this.b;
                    fy5Var7.postRunnable(fy5Var7.x, Math.max(((long) (1000.0f / fy5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                iz5 iz5Var = (iz5) this.b;
                jz5 jz5Var = iz5Var.E;
                wy5 wy5Var = jz5Var.L1;
                if (wy5Var != null && wy5Var.getAdapter() != null) {
                    jz5Var.L1.getClass();
                    int T = RecyclerView.T(iz5Var);
                    if (T >= 0) {
                        jz5Var.J1.t(jz5Var.L1.V(iz5Var), T);
                    }
                }
                bm.f3(this);
                return;
            case 19:
                w06 w06Var = (w06) this.b;
                t06 t06Var = w06Var.y;
                if (w06Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = w06Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    mg9 layoutManager = w06Var.I.getLayoutManager();
                    Rect rect = w06Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        w06Var.R = rect;
                    }
                    layoutManager.c(w06Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (w06Var.s + w06Var.n);
                        i = (i3 - w06Var.R.left) - w06Var.I.getPaddingLeft();
                        float f5 = w06Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((w06Var.c.a.getWidth() + i3) + w06Var.R.right) - (w06Var.I.getWidth() - w06Var.I.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (w06Var.w + w06Var.r);
                        int paddingTop = (i4 - w06Var.R.top) - w06Var.I.getPaddingTop();
                        float f6 = w06Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((w06Var.c.a.getHeight() + i4) + w06Var.R.bottom) - (w06Var.I.getHeight() - w06Var.I.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = w06Var.c.a.getWidth();
                        w06Var.I.getWidth();
                        i = t06Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = w06Var.c.a.getHeight();
                        w06Var.I.getHeight();
                        i2 = t06Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        w06Var.S = Long.MIN_VALUE;
                        return;
                    }
                    if (w06Var.S == Long.MIN_VALUE) {
                        w06Var.S = currentTimeMillis3;
                    }
                    w06Var.I.scrollBy(i, i2);
                    bh9 bh9Var = w06Var.c;
                    if (bh9Var != null) {
                        w06Var.p(bh9Var);
                    }
                    w06Var.I.removeCallbacks(w06Var.J);
                    RecyclerView recyclerView = w06Var.I;
                    WeakHashMap weakHashMap = jrc.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                e74 e74Var = ((vk8) this.b).t0;
                if (e74Var instanceof pvb) {
                    ((pvb) e74Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.Z0 == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            zf4.b("lock app");
                        }
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            mx7.n(wkc.t0).Y();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                    } else if (o21.a) {
                        zf4.b("didn't pass lock check");
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                d96 d96Var = (d96) this.b;
                d96Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = d96Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((zp7) this.b).a) {
                    obj = ((zp7) this.b).f;
                    ((zp7) this.b).f = zp7.k;
                }
                ((zp7) this.b).i(obj);
                return;
            case 24:
                ((fh6) this.b).c();
                return;
            case 25:
                wm6 wm6Var = (wm6) this.b;
                if (wm6Var.h == this) {
                    wm6Var.n();
                    bm.g3(wm6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                c17 c17Var = (c17) this.b;
                c17Var.i(true);
                c17Var.V.requestLayout();
                c17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new uq(c17Var, (byte) 4));
                return;
            case 28:
                c17 c17Var2 = ((a17) this.b).b;
                if (c17Var2.d0 != null) {
                    c17Var2.d0 = null;
                    if (c17Var2.t0) {
                        c17Var2.q(c17Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            default:
                yb7 yb7Var = (yb7) this.b;
                ValueAnimator valueAnimator = yb7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                yb7Var.h.start();
                return;
        }
    }

    public /* synthetic */ bx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
