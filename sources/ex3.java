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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        bv6 bv6Var = (bv6) this.b;
        db7 db7Var = bv6Var.a;
        bpc bpcVar = bv6Var.b;
        if (db7Var == null || bpcVar == null) {
            return;
        }
        String str2 = bpcVar.o;
        long j2 = bpcVar.p;
        long j3 = bpcVar.a;
        long j4 = bpcVar.c;
        long j5 = bpcVar.b;
        int i5 = bpcVar.k;
        int i6 = bpcVar.l;
        int i7 = bpcVar.g;
        int i8 = bpcVar.h;
        int i9 = bpcVar.i;
        int i10 = bpcVar.n;
        int i11 = bpcVar.m;
        int i12 = bpcVar.j;
        boolean z = si3.B(db7.B0(db7Var.k)) || bpcVar.U;
        File file2 = new File(db7Var.k.attachPath);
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
                long j6 = bpcVar.v;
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
        if (!bpcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && bpcVar.H == null && bpcVar.G == null && bpcVar.B == null && bpcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !bpcVar.s && j3 == -1 && bpcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        j80 j80Var = new j80(y, bpcVar, file3, bv6Var);
        bpcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, j80Var, bpcVar);
        of.soundInfos.addAll(bpcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = bpcVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = bpcVar.V;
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
        bpc bpcVar2 = bv6Var.b;
        boolean z6 = bpcVar2.W;
        if (z6) {
            bpcVar2.W = false;
        }
        bm.f3(new du6(y, z5, true, bv6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                    ((b32) ((ekd) lx3Var).a).w(fx3Var);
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
                    fg9 fg9Var = zk4Var.d;
                    if (fg9Var != null) {
                        fg9Var.f();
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
                fq7 fq7Var = wk0Var.y;
                if (fq7Var == null) {
                    fq7Var = new fq7();
                    wk0Var.y = fq7Var;
                }
                wk0.f(fq7Var, string);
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
                nv4 nv4Var = (nv4) this.b;
                if (nv4Var.G.get()) {
                    nv4Var.invalidate();
                    nv4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                ba5 ba5Var = (ba5) this.b;
                if (ba5Var.d && ba5Var.e && ba5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - ba5Var.l >= 30000) {
                        ba5Var.f("heartbeat timed out");
                        return;
                    }
                    ba5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - ba5Var.l) + " ms ago");
                    ba5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    bm.g3(this, 15000L);
                    return;
                }
                return;
            case 13:
                xf5 xf5Var = ((jd5) this.b).b;
                xf5Var.s1.setAnimation(xf5Var.z2);
                xf5Var.B2 = false;
                return;
            case 14:
                mh5 mh5Var = (mh5) this.b;
                if (mh5Var.w) {
                    mh5Var.i(false);
                    bm.g3(this, 250L);
                    return;
                }
                return;
            case 15:
                td5 td5Var = (td5) this.b;
                if (!td5Var.b || td5Var.R0.p2 != null) {
                    bm.g3(td5Var.i0, 3000L);
                    return;
                } else {
                    td5Var.h0 = false;
                    td5Var.setUiVisible(false);
                    return;
                }
            case 16:
                ly5 ly5Var = (ly5) this.b;
                try {
                    int v0 = gyb.v0(null, gyb.X5, false);
                    ky5 ky5Var = ly5Var.J;
                    if (ky5Var == null || ly5Var.fragmentView == null || ly5Var.P == v0) {
                        return;
                    }
                    ly5Var.P = v0;
                    ky5Var.postRunnable(new f33((Object) ky5Var, v0, (byte) 18));
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 17:
                if (((ky5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ky5 ky5Var2 = (ky5) this.b;
                    if (ky5Var2.e.equals(ky5Var2.b.eglGetCurrentContext())) {
                        ky5 ky5Var3 = (ky5) this.b;
                        break;
                    }
                    ky5 ky5Var4 = (ky5) this.b;
                    EGL10 egl10 = ky5Var4.b;
                    EGLDisplay eGLDisplay = ky5Var4.c;
                    EGLSurface eGLSurface = ky5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ky5Var4.e)) {
                        if (o21.a) {
                            o40.x(((ky5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((ky5) this.b).s, 16L);
                    Intro.setPage(((ky5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r5.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    ky5 ky5Var5 = (ky5) this.b;
                    ky5Var5.b.eglSwapBuffers(ky5Var5.c, ky5Var5.f);
                    ky5 ky5Var6 = (ky5) this.b;
                    ky5Var6.s = currentTimeMillis;
                    if (ky5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((ky5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    ky5 ky5Var7 = (ky5) this.b;
                    ky5Var7.postRunnable(ky5Var7.x, Math.max(((long) (1000.0f / ky5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                nz5 nz5Var = (nz5) this.b;
                oz5 oz5Var = nz5Var.E;
                bz5 bz5Var = oz5Var.L1;
                if (bz5Var != null && bz5Var.getAdapter() != null) {
                    oz5Var.L1.getClass();
                    int T = RecyclerView.T(nz5Var);
                    if (T >= 0) {
                        oz5Var.J1.t(oz5Var.L1.V(nz5Var), T);
                    }
                }
                bm.f3(this);
                return;
            case 19:
                b16 b16Var = (b16) this.b;
                y06 y06Var = b16Var.y;
                if (b16Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = b16Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    sg9 layoutManager = b16Var.I.getLayoutManager();
                    Rect rect = b16Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        b16Var.R = rect;
                    }
                    layoutManager.c(b16Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (b16Var.s + b16Var.n);
                        i = (i3 - b16Var.R.left) - b16Var.I.getPaddingLeft();
                        float f5 = b16Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((b16Var.c.a.getWidth() + i3) + b16Var.R.right) - (b16Var.I.getWidth() - b16Var.I.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (b16Var.w + b16Var.r);
                        int paddingTop = (i4 - b16Var.R.top) - b16Var.I.getPaddingTop();
                        float f6 = b16Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((b16Var.c.a.getHeight() + i4) + b16Var.R.bottom) - (b16Var.I.getHeight() - b16Var.I.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = b16Var.c.a.getWidth();
                        b16Var.I.getWidth();
                        i = y06Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = b16Var.c.a.getHeight();
                        b16Var.I.getHeight();
                        i2 = y06Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        b16Var.S = Long.MIN_VALUE;
                        return;
                    }
                    if (b16Var.S == Long.MIN_VALUE) {
                        b16Var.S = currentTimeMillis3;
                    }
                    b16Var.I.scrollBy(i, i2);
                    hh9 hh9Var = b16Var.c;
                    if (hh9Var != null) {
                        b16Var.p(hh9Var);
                    }
                    b16Var.I.removeCallbacks(b16Var.J);
                    RecyclerView recyclerView = b16Var.I;
                    WeakHashMap weakHashMap = vrc.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                h74 h74Var = ((bl8) this.b).t0;
                if (h74Var instanceof awb) {
                    ((awb) h74Var).getEditText();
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
                            sx7.n(ilc.t0).Y();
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
                i96 i96Var = (i96) this.b;
                i96Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = i96Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((fq7) this.b).a) {
                    obj = ((fq7) this.b).f;
                    ((fq7) this.b).f = fq7.k;
                }
                ((fq7) this.b).i(obj);
                return;
            case 24:
                ((kh6) this.b).c();
                return;
            case 25:
                bn6 bn6Var = (bn6) this.b;
                if (bn6Var.h == this) {
                    bn6Var.n();
                    bm.g3(bn6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                i17 i17Var = (i17) this.b;
                i17Var.i(true);
                i17Var.V.requestLayout();
                i17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new uq(i17Var, (byte) 4));
                return;
            case 28:
                i17 i17Var2 = ((g17) this.b).b;
                if (i17Var2.d0 != null) {
                    i17Var2.d0 = null;
                    if (i17Var2.t0) {
                        i17Var2.q(i17Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            default:
                fc7 fc7Var = (fc7) this.b;
                ValueAnimator valueAnimator = fc7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                fc7Var.h.start();
                return;
        }
    }

    public /* synthetic */ ex3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
