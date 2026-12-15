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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ex3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ex3() {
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
        zu6 zu6Var = (zu6) this.b;
        bb7 bb7Var = zu6Var.a;
        zoc zocVar = zu6Var.b;
        if (bb7Var == null || zocVar == null) {
            return;
        }
        String str2 = zocVar.o;
        long j2 = zocVar.p;
        long j3 = zocVar.a;
        long j4 = zocVar.c;
        long j5 = zocVar.b;
        int i5 = zocVar.k;
        int i6 = zocVar.l;
        int i7 = zocVar.g;
        int i8 = zocVar.h;
        int i9 = zocVar.i;
        int i10 = zocVar.n;
        int i11 = zocVar.m;
        int i12 = zocVar.j;
        boolean z = si3.B(bb7.B0(bb7Var.k)) || zocVar.U;
        File file2 = new File(bb7Var.k.attachPath);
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
            cg4.b(sb.toString());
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
                long j6 = zocVar.v;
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
        if (!zocVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && zocVar.H == null && zocVar.G == null && zocVar.B == null && zocVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !zocVar.s && j3 == -1 && zocVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        j80 j80Var = new j80(y, zocVar, file3, zu6Var);
        zocVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, j80Var, zocVar);
        of.soundInfos.addAll(zocVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = zocVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = zocVar.V;
            }
        }
        if (o21.a) {
            cg4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        zoc zocVar2 = zu6Var.b;
        boolean z6 = zocVar2.W;
        if (z6) {
            zocVar2.W = false;
        }
        bm.f3(new bu6(y, z5, true, zu6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                mx3 mx3Var = (mx3) this.b;
                ex3 ex3Var = mx3Var.P;
                fx3 fx3Var = mx3Var.a;
                if (mx3Var.E || fx3Var == null || !mx3Var.N || mx3Var.w || bm.D || bm.E || !bm.R1()) {
                    return;
                }
                fx3Var.requestFocus();
                lx3 lx3Var = mx3Var.Q;
                if (lx3Var != null) {
                    ((b32) ((ckd) lx3Var).a).w(fx3Var);
                } else {
                    bm.H3(fx3Var);
                }
                bm.r(ex3Var);
                bm.g3(ex3Var, 100L);
                return;
            case 1:
                wl4 wl4Var = (wl4) ((k8) this.b).d;
                if (!wl4Var.a || ((ArrayList) wl4Var.c).isEmpty() || ((AnimatorSet) wl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) wl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                p54 p54Var = (p54) this.b;
                if (p54Var.C0.s == null) {
                    p54Var.Y1 = false;
                    p54Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            cg4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (o21.a) {
                        cg4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                gk4 gk4Var = (gk4) this.b;
                if (gk4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + gk4Var.r0;
                    gk4Var.r0 = f2;
                    gk4Var.setAnimationIdicatorProgress(gk4Var.k0.getInterpolation(f2));
                    float f3 = gk4Var.r0;
                    if (f3 > 1.0f) {
                        gk4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        bm.f3(gk4Var.x0);
                        return;
                    }
                    gk4Var.Q = false;
                    gk4Var.setEnabled(true);
                    bk4 bk4Var = gk4Var.K;
                    if (bk4Var != null) {
                        bk4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                zk4 zk4Var = (zk4) this.b;
                if (zk4Var.N) {
                    zk4Var.f.clear();
                    zk4Var.n.clear();
                    zk4Var.r.clear();
                    dg9 dg9Var = zk4Var.d;
                    if (dg9Var != null) {
                        dg9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                bm4 bm4Var = (bm4) this.b;
                Context n = bm4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                bm4Var.D0.d(1);
                wk0 wk0Var = bm4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                dq7 dq7Var = wk0Var.y;
                if (dq7Var == null) {
                    dq7Var = new dq7();
                    wk0Var.y = dq7Var;
                }
                wk0.f(dq7Var, string);
                return;
            case 7:
                hq4 hq4Var = (hq4) this.b;
                hq4Var.k();
                hq4Var.j();
                hq4Var.f.setAlpha(1.0f);
                return;
            case 8:
                et4 et4Var = (et4) this.b;
                if (et4Var.Z != null) {
                    et4Var.j();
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
                ((iu4) this.b).A(true);
                return;
            case 11:
                lv4 lv4Var = (lv4) this.b;
                if (lv4Var.G.get()) {
                    lv4Var.invalidate();
                    lv4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                z95 z95Var = (z95) this.b;
                if (z95Var.d && z95Var.e && z95Var.k != null) {
                    if (SystemClock.elapsedRealtime() - z95Var.l >= 30000) {
                        z95Var.f("heartbeat timed out");
                        return;
                    }
                    z95Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - z95Var.l) + " ms ago");
                    z95Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    bm.g3(this, 15000L);
                    return;
                }
                return;
            case 13:
                vf5 vf5Var = ((hd5) this.b).b;
                vf5Var.s1.setAnimation(vf5Var.z2);
                vf5Var.B2 = false;
                return;
            case 14:
                kh5 kh5Var = (kh5) this.b;
                if (kh5Var.w) {
                    kh5Var.i(false);
                    bm.g3(this, 250L);
                    return;
                }
                return;
            case 15:
                rd5 rd5Var = (rd5) this.b;
                if (!rd5Var.b || rd5Var.R0.p2 != null) {
                    bm.g3(rd5Var.i0, 3000L);
                    return;
                } else {
                    rd5Var.h0 = false;
                    rd5Var.setUiVisible(false);
                    return;
                }
            case 16:
                jy5 jy5Var = (jy5) this.b;
                try {
                    int v0 = eyb.v0(null, eyb.X5, false);
                    iy5 iy5Var = jy5Var.J;
                    if (iy5Var == null || jy5Var.fragmentView == null || jy5Var.P == v0) {
                        return;
                    }
                    jy5Var.P = v0;
                    iy5Var.postRunnable(new f33((Object) iy5Var, v0, (byte) 18));
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 17:
                if (((iy5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    iy5 iy5Var2 = (iy5) this.b;
                    if (iy5Var2.e.equals(iy5Var2.b.eglGetCurrentContext())) {
                        iy5 iy5Var3 = (iy5) this.b;
                        break;
                    }
                    iy5 iy5Var4 = (iy5) this.b;
                    EGL10 egl10 = iy5Var4.b;
                    EGLDisplay eGLDisplay = iy5Var4.c;
                    EGLSurface eGLSurface = iy5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, iy5Var4.e)) {
                        if (o21.a) {
                            o40.x(((iy5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((iy5) this.b).s, 16L);
                    Intro.setPage(((iy5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r5.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    iy5 iy5Var5 = (iy5) this.b;
                    iy5Var5.b.eglSwapBuffers(iy5Var5.c, iy5Var5.f);
                    iy5 iy5Var6 = (iy5) this.b;
                    iy5Var6.s = currentTimeMillis;
                    if (iy5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((iy5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    iy5 iy5Var7 = (iy5) this.b;
                    iy5Var7.postRunnable(iy5Var7.x, Math.max(((long) (1000.0f / iy5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                lz5 lz5Var = (lz5) this.b;
                mz5 mz5Var = lz5Var.E;
                zy5 zy5Var = mz5Var.L1;
                if (zy5Var != null && zy5Var.getAdapter() != null) {
                    mz5Var.L1.getClass();
                    int T = RecyclerView.T(lz5Var);
                    if (T >= 0) {
                        mz5Var.J1.t(mz5Var.L1.V(lz5Var), T);
                    }
                }
                bm.f3(this);
                return;
            case 19:
                z06 z06Var = (z06) this.b;
                w06 w06Var = z06Var.y;
                if (z06Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = z06Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    qg9 layoutManager = z06Var.I.getLayoutManager();
                    Rect rect = z06Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        z06Var.R = rect;
                    }
                    layoutManager.c(z06Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (z06Var.s + z06Var.n);
                        i = (i3 - z06Var.R.left) - z06Var.I.getPaddingLeft();
                        float f5 = z06Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((z06Var.c.a.getWidth() + i3) + z06Var.R.right) - (z06Var.I.getWidth() - z06Var.I.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (z06Var.w + z06Var.r);
                        int paddingTop = (i4 - z06Var.R.top) - z06Var.I.getPaddingTop();
                        float f6 = z06Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((z06Var.c.a.getHeight() + i4) + z06Var.R.bottom) - (z06Var.I.getHeight() - z06Var.I.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = z06Var.c.a.getWidth();
                        z06Var.I.getWidth();
                        i = w06Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = z06Var.c.a.getHeight();
                        z06Var.I.getHeight();
                        i2 = w06Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        z06Var.S = Long.MIN_VALUE;
                        return;
                    }
                    if (z06Var.S == Long.MIN_VALUE) {
                        z06Var.S = currentTimeMillis3;
                    }
                    z06Var.I.scrollBy(i, i2);
                    fh9 fh9Var = z06Var.c;
                    if (fh9Var != null) {
                        z06Var.p(fh9Var);
                    }
                    z06Var.I.removeCallbacks(z06Var.J);
                    RecyclerView recyclerView = z06Var.I;
                    WeakHashMap weakHashMap = trc.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                h74 h74Var = ((zk8) this.b).t0;
                if (h74Var instanceof yvb) {
                    ((yvb) h74Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.Z0 == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            cg4.b("lock app");
                        }
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            qx7.n(glc.t0).Y();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                    } else if (o21.a) {
                        cg4.b("didn't pass lock check");
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                g96 g96Var = (g96) this.b;
                g96Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = g96Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((dq7) this.b).a) {
                    obj = ((dq7) this.b).f;
                    ((dq7) this.b).f = dq7.k;
                }
                ((dq7) this.b).i(obj);
                return;
            case 24:
                ((ih6) this.b).c();
                return;
            case 25:
                zm6 zm6Var = (zm6) this.b;
                if (zm6Var.h == this) {
                    zm6Var.n();
                    bm.g3(zm6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                g17 g17Var = (g17) this.b;
                g17Var.i(true);
                g17Var.V.requestLayout();
                g17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new uq(g17Var, (byte) 4));
                return;
            case 28:
                g17 g17Var2 = ((e17) this.b).b;
                if (g17Var2.d0 != null) {
                    g17Var2.d0 = null;
                    if (g17Var2.t0) {
                        g17Var2.q(g17Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            default:
                dc7 dc7Var = (dc7) this.b;
                ValueAnimator valueAnimator = dc7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                dc7Var.h.start();
                return;
        }
    }

    public /* synthetic */ ex3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
