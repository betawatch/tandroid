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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rz3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ rz3() {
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
        MediaController x = MediaController.x();
        u07 u07Var = (u07) this.b;
        ug7 ug7Var = u07Var.a;
        byc bycVar = u07Var.b;
        if (ug7Var == null || bycVar == null) {
            return;
        }
        String str2 = bycVar.o;
        long j2 = bycVar.p;
        long j3 = bycVar.a;
        long j4 = bycVar.c;
        long j5 = bycVar.b;
        int i5 = bycVar.k;
        int i6 = bycVar.l;
        int i7 = bycVar.g;
        int i8 = bycVar.h;
        int i9 = bycVar.i;
        int i10 = bycVar.n;
        int i11 = bycVar.m;
        int i12 = bycVar.j;
        boolean z = gl3.B(ug7.B0(ug7Var.k)) || bycVar.V;
        File file2 = new File(ug7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (g31.a) {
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
            pj4.b(sb.toString());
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
                long j6 = bycVar.w;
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
        if (!bycVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && bycVar.I == null && bycVar.H == null && bycVar.C == null && bycVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !bycVar.s && j3 == -1 && bycVar.b0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        u80 u80Var = new u80(x, bycVar, file3, u07Var);
        bycVar.X = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, u80Var, bycVar);
        of.soundInfos.addAll(bycVar.b0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = bycVar.W;
        if (!z3) {
            synchronized (x.b) {
                z3 = bycVar.W;
            }
        }
        if (g31.a) {
            pj4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        byc bycVar2 = u07Var.b;
        boolean z6 = bycVar2.X;
        if (z6) {
            bycVar2.X = false;
        }
        cm.f3(new yz6(x, z5, true, u07Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                yz3 yz3Var = (yz3) this.b;
                rz3 rz3Var = yz3Var.S;
                sz3 sz3Var = yz3Var.a;
                if (yz3Var.H || sz3Var == null || !yz3Var.Q || yz3Var.w || cm.D || cm.E || !cm.R1()) {
                    return;
                }
                sz3Var.requestFocus();
                xz3 xz3Var = yz3Var.T;
                if (xz3Var != null) {
                    ((d42) ((sud) xz3Var).b).v(sz3Var);
                } else {
                    cm.H3(sz3Var);
                }
                cm.r(rz3Var);
                cm.g3(rz3Var, 100L);
                return;
            case 1:
                pp4 pp4Var = (pp4) ((k8) this.b).d;
                if (!pp4Var.a || ((ArrayList) pp4Var.c).isEmpty() || ((AnimatorSet) pp4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) pp4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                i84 i84Var = (i84) this.b;
                if (i84Var.F0.s == null) {
                    i84Var.b2 = false;
                    i84Var.Y();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (cm.q2(true)) {
                        if (g31.a) {
                            pj4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (g31.a) {
                        pj4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                wn4 wn4Var = (wn4) this.b;
                if (wn4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + wn4Var.u0;
                    wn4Var.u0 = f2;
                    wn4Var.setAnimationIdicatorProgress(wn4Var.n0.getInterpolation(f2));
                    float f3 = wn4Var.u0;
                    if (f3 > 1.0f) {
                        wn4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        cm.f3(wn4Var.A0);
                        return;
                    }
                    wn4Var.T = false;
                    wn4Var.setEnabled(true);
                    rn4 rn4Var = wn4Var.N;
                    if (rn4Var != null) {
                        rn4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                po4 po4Var = (po4) this.b;
                if (po4Var.Q) {
                    po4Var.f.clear();
                    po4Var.n.clear();
                    po4Var.r.clear();
                    an9 an9Var = po4Var.d;
                    if (an9Var != null) {
                        an9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                sp4 sp4Var = (sp4) this.b;
                Context n = sp4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                sp4Var.G0.d(1);
                hl0 hl0Var = sp4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                ew7 ew7Var = hl0Var.y;
                if (ew7Var == null) {
                    ew7Var = new ew7();
                    hl0Var.y = ew7Var;
                }
                hl0.f(ew7Var, string);
                return;
            case 7:
                au4 au4Var = (au4) this.b;
                au4Var.k();
                au4Var.j();
                au4Var.f.setAlpha(1.0f);
                return;
            case 8:
                ax4 ax4Var = (ax4) this.b;
                if (ax4Var.c0 != null) {
                    ax4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.f();
                cm.g3(fragmentContextView.w0, 1000L);
                return;
            case 10:
                ((dy4) this.b).A(true);
                return;
            case 11:
                oz4 oz4Var = (oz4) this.b;
                if (oz4Var.J.get()) {
                    oz4Var.invalidate();
                    oz4Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                pe5 pe5Var = (pe5) this.b;
                if (pe5Var.d && pe5Var.e && pe5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - pe5Var.l >= 30000) {
                        pe5Var.f("heartbeat timed out");
                        return;
                    }
                    pe5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - pe5Var.l) + " ms ago");
                    pe5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    cm.g3(this, 15000L);
                    return;
                }
                return;
            case 13:
                rk5 rk5Var = ((ci5) this.b).b;
                rk5Var.v1.setAnimation(rk5Var.C2);
                rk5Var.E2 = false;
                return;
            case 14:
                fm5 fm5Var = (fm5) this.b;
                if (fm5Var.w) {
                    fm5Var.i(false);
                    cm.g3(this, 250L);
                    return;
                }
                return;
            case 15:
                mi5 mi5Var = (mi5) this.b;
                if (!mi5Var.b || mi5Var.U0.s2 != null) {
                    cm.g3(mi5Var.l0, 3000L);
                    return;
                } else {
                    mi5Var.k0 = false;
                    mi5Var.setUiVisible(false);
                    return;
                }
            case 16:
                o36 o36Var = (o36) this.b;
                try {
                    int v0 = j6c.v0(null, j6c.X5, false);
                    n36 n36Var = o36Var.M;
                    if (n36Var == null || o36Var.fragmentView == null || o36Var.S == v0) {
                        return;
                    }
                    o36Var.S = v0;
                    n36Var.postRunnable(new k43((Object) n36Var, v0, (byte) 18));
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 17:
                if (((n36) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    n36 n36Var2 = (n36) this.b;
                    if (n36Var2.e.equals(n36Var2.b.eglGetCurrentContext())) {
                        n36 n36Var3 = (n36) this.b;
                        break;
                    }
                    n36 n36Var4 = (n36) this.b;
                    EGL10 egl10 = n36Var4.b;
                    EGLDisplay eGLDisplay = n36Var4.c;
                    EGLSurface eGLSurface = n36Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, n36Var4.e)) {
                        if (g31.a) {
                            y40.x(((n36) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((n36) this.b).s, 16L);
                    Intro.setPage(((n36) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    n36 n36Var5 = (n36) this.b;
                    n36Var5.b.eglSwapBuffers(n36Var5.c, n36Var5.f);
                    n36 n36Var6 = (n36) this.b;
                    n36Var6.s = currentTimeMillis;
                    if (n36Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((n36) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    n36 n36Var7 = (n36) this.b;
                    n36Var7.postRunnable(n36Var7.x, Math.max(((long) (1000.0f / n36Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                q46 q46Var = (q46) this.b;
                r46 r46Var = q46Var.H;
                e46 e46Var = r46Var.O1;
                if (e46Var != null && e46Var.getAdapter() != null) {
                    r46Var.O1.getClass();
                    int U = RecyclerView.U(q46Var);
                    if (U >= 0) {
                        r46Var.M1.t(r46Var.O1.W(q46Var), U);
                    }
                }
                cm.f3(this);
                return;
            case 19:
                e66 e66Var = (e66) this.b;
                b66 b66Var = e66Var.y;
                if (e66Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = e66Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    nn9 layoutManager = e66Var.L.getLayoutManager();
                    Rect rect = e66Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        e66Var.U = rect;
                    }
                    layoutManager.c(e66Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (e66Var.s + e66Var.n);
                        i = (i3 - e66Var.U.left) - e66Var.L.getPaddingLeft();
                        float f5 = e66Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((e66Var.c.a.getWidth() + i3) + e66Var.U.right) - (e66Var.L.getWidth() - e66Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (e66Var.w + e66Var.r);
                        int paddingTop = (i4 - e66Var.U.top) - e66Var.L.getPaddingTop();
                        float f6 = e66Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((e66Var.c.a.getHeight() + i4) + e66Var.U.bottom) - (e66Var.L.getHeight() - e66Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = e66Var.c.a.getWidth();
                        e66Var.L.getWidth();
                        i = b66Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = e66Var.c.a.getHeight();
                        e66Var.L.getHeight();
                        i2 = b66Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        e66Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (e66Var.V == Long.MIN_VALUE) {
                        e66Var.V = currentTimeMillis3;
                    }
                    e66Var.L.scrollBy(i, i2);
                    co9 co9Var = e66Var.c;
                    if (co9Var != null) {
                        e66Var.p(co9Var);
                    }
                    e66Var.L.removeCallbacks(e66Var.M);
                    RecyclerView recyclerView = e66Var.L;
                    WeakHashMap weakHashMap = c2d.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                ca4 ca4Var = ((sr8) this.b).w0;
                if (ca4Var instanceof b4c) {
                    ((b4c) ca4Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (cm.q2(true)) {
                        if (g31.a) {
                            pj4.b("lock app");
                        }
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            t38.n(ztc.w0).Y();
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                    } else if (g31.a) {
                        pj4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 22:
                me6 me6Var = (me6) this.b;
                me6Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = me6Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((ew7) this.b).a) {
                    obj = ((ew7) this.b).f;
                    ((ew7) this.b).f = ew7.k;
                }
                ((ew7) this.b).i(obj);
                return;
            case 24:
                ((om6) this.b).d();
                return;
            case 25:
                gs6 gs6Var = (gs6) this.b;
                if (gs6Var.h == this) {
                    gs6Var.n();
                    cm.g3(gs6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                a77 a77Var = (a77) this.b;
                a77Var.i(true);
                a77Var.Y.requestLayout();
                a77Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new vq(a77Var, (byte) 4));
                return;
            case 28:
                a77 a77Var2 = ((y67) this.b).b;
                if (a77Var2.g0 != null) {
                    a77Var2.g0 = null;
                    if (a77Var2.w0) {
                        a77Var2.q(a77Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            default:
                vh7 vh7Var = (vh7) this.b;
                ValueAnimator valueAnimator = vh7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                vh7Var.h.start();
                return;
        }
    }

    public /* synthetic */ rz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
