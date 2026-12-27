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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u04 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ u04() {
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
        y17 y17Var = (y17) this.b;
        vh7 vh7Var = y17Var.a;
        sje sjeVar = y17Var.b;
        if (vh7Var == null || sjeVar == null) {
            return;
        }
        String str2 = sjeVar.o;
        long j2 = sjeVar.p;
        long j3 = sjeVar.a;
        long j4 = sjeVar.c;
        long j5 = sjeVar.b;
        int i5 = sjeVar.k;
        int i6 = sjeVar.l;
        int i7 = sjeVar.g;
        int i8 = sjeVar.h;
        int i9 = sjeVar.i;
        int i10 = sjeVar.n;
        int i11 = sjeVar.m;
        int i12 = sjeVar.j;
        boolean z = dm3.B(vh7.E0(vh7Var.k)) || sjeVar.V;
        File file2 = new File(vh7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (a41.a) {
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
            mk4.b(sb.toString());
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
                long j6 = sjeVar.w;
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
        if (!sjeVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && sjeVar.I == null && sjeVar.H == null && sjeVar.C == null && sjeVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !sjeVar.s && j3 == -1 && sjeVar.b0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        s90 s90Var = new s90(x, sjeVar, file3, y17Var);
        sjeVar.X = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, s90Var, sjeVar);
        of.soundInfos.addAll(sjeVar.b0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = sjeVar.W;
        if (!z3) {
            synchronized (x.b) {
                z3 = sjeVar.W;
            }
        }
        if (a41.a) {
            mk4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        sje sjeVar2 = y17Var.b;
        boolean z6 = sjeVar2.X;
        if (z6) {
            sjeVar2.X = false;
        }
        an.h3(new c17(x, z5, true, y17Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                b14 b14Var = (b14) this.b;
                u04 u04Var = b14Var.S;
                v04 v04Var = b14Var.a;
                if (b14Var.H || v04Var == null || !b14Var.Q || b14Var.w || an.D || an.E || !an.S1()) {
                    return;
                }
                v04Var.requestFocus();
                a14 a14Var = b14Var.T;
                if (a14Var != null) {
                    ((t42) ((mgf) a14Var).b).v(v04Var);
                } else {
                    an.J3(v04Var);
                }
                an.r(u04Var);
                an.i3(u04Var, 100L);
                return;
            case 1:
                mq4 mq4Var = (mq4) ((k8) this.b).d;
                if (!mq4Var.a || ((ArrayList) mq4Var.c).isEmpty() || ((AnimatorSet) mq4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) mq4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                j94 j94Var = (j94) this.b;
                if (j94Var.F0.s == null) {
                    j94Var.b2 = false;
                    j94Var.Y();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (an.r2(true)) {
                        if (a41.a) {
                            mk4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (a41.a) {
                        mk4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                so4 so4Var = (so4) this.b;
                if (so4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + so4Var.u0;
                    so4Var.u0 = f2;
                    so4Var.setAnimationIdicatorProgress(so4Var.n0.getInterpolation(f2));
                    float f3 = so4Var.u0;
                    if (f3 > 1.0f) {
                        so4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        an.h3(so4Var.A0);
                        return;
                    }
                    so4Var.T = false;
                    so4Var.setEnabled(true);
                    no4 no4Var = so4Var.N;
                    if (no4Var != null) {
                        no4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                op4 op4Var = (op4) this.b;
                if (op4Var.Q) {
                    op4Var.f.clear();
                    op4Var.n.clear();
                    op4Var.r.clear();
                    no9 no9Var = op4Var.d;
                    if (no9Var != null) {
                        no9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                pq4 pq4Var = (pq4) this.b;
                Context n = pq4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                pq4Var.G0.d(1);
                em0 em0Var = pq4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                lx7 lx7Var = em0Var.y;
                if (lx7Var == null) {
                    lx7Var = new lx7();
                    em0Var.y = lx7Var;
                }
                em0.f(lx7Var, string);
                return;
            case 7:
                zu4 zu4Var = (zu4) this.b;
                zu4Var.k();
                zu4Var.j();
                zu4Var.f.setAlpha(1.0f);
                return;
            case 8:
                yx4 yx4Var = (yx4) this.b;
                if (yx4Var.c0 != null) {
                    yx4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.f();
                an.i3(fragmentContextView.w0, 1000L);
                return;
            case 10:
                ((bz4) this.b).A(true);
                return;
            case 11:
                n05 n05Var = (n05) this.b;
                if (n05Var.J.get()) {
                    n05Var.invalidate();
                    n05Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                rf5 rf5Var = (rf5) this.b;
                if (rf5Var.d && rf5Var.e && rf5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - rf5Var.l >= 30000) {
                        rf5Var.f("heartbeat timed out");
                        return;
                    }
                    rf5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - rf5Var.l) + " ms ago");
                    rf5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    an.i3(this, 15000L);
                    return;
                }
                return;
            case 13:
                pl5 pl5Var = ((aj5) this.b).b;
                pl5Var.v1.setAnimation(pl5Var.C2);
                pl5Var.E2 = false;
                return;
            case 14:
                dn5 dn5Var = (dn5) this.b;
                if (dn5Var.w) {
                    dn5Var.i(false);
                    an.i3(this, 250L);
                    return;
                }
                return;
            case 15:
                kj5 kj5Var = (kj5) this.b;
                if (!kj5Var.b || kj5Var.U0.s2 != null) {
                    an.i3(kj5Var.l0, 3000L);
                    return;
                } else {
                    kj5Var.k0 = false;
                    kj5Var.setUiVisible(false);
                    return;
                }
            case 16:
                o46 o46Var = (o46) this.b;
                try {
                    int v0 = ord.v0(null, ord.X5, false);
                    n46 n46Var = o46Var.M;
                    if (n46Var == null || o46Var.fragmentView == null || o46Var.S == v0) {
                        return;
                    }
                    o46Var.S = v0;
                    n46Var.postRunnable(new f53((Object) n46Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 17:
                if (((n46) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    n46 n46Var2 = (n46) this.b;
                    if (n46Var2.e.equals(n46Var2.b.eglGetCurrentContext())) {
                        n46 n46Var3 = (n46) this.b;
                        break;
                    }
                    n46 n46Var4 = (n46) this.b;
                    EGL10 egl10 = n46Var4.b;
                    EGLDisplay eGLDisplay = n46Var4.c;
                    EGLSurface eGLSurface = n46Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, n46Var4.e)) {
                        if (a41.a) {
                            w50.x(((n46) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((n46) this.b).s, 16L);
                    Intro.setPage(((n46) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    n46 n46Var5 = (n46) this.b;
                    n46Var5.b.eglSwapBuffers(n46Var5.c, n46Var5.f);
                    n46 n46Var6 = (n46) this.b;
                    n46Var6.s = currentTimeMillis;
                    if (n46Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((n46) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    n46 n46Var7 = (n46) this.b;
                    n46Var7.postRunnable(n46Var7.x, Math.max(((long) (1000.0f / n46Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                r56 r56Var = (r56) this.b;
                s56 s56Var = r56Var.H;
                f56 f56Var = s56Var.O1;
                if (f56Var != null && f56Var.getAdapter() != null) {
                    s56Var.O1.getClass();
                    int U = RecyclerView.U(r56Var);
                    if (U >= 0) {
                        s56Var.M1.t(s56Var.O1.W(r56Var), U);
                    }
                }
                an.h3(this);
                return;
            case 19:
                e76 e76Var = (e76) this.b;
                b76 b76Var = e76Var.y;
                if (e76Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = e76Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    ap9 layoutManager = e76Var.L.getLayoutManager();
                    Rect rect = e76Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        e76Var.U = rect;
                    }
                    layoutManager.c(e76Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (e76Var.s + e76Var.n);
                        i = (i3 - e76Var.U.left) - e76Var.L.getPaddingLeft();
                        float f5 = e76Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((e76Var.c.a.getWidth() + i3) + e76Var.U.right) - (e76Var.L.getWidth() - e76Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (e76Var.w + e76Var.r);
                        int paddingTop = (i4 - e76Var.U.top) - e76Var.L.getPaddingTop();
                        float f6 = e76Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((e76Var.c.a.getHeight() + i4) + e76Var.U.bottom) - (e76Var.L.getHeight() - e76Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = e76Var.c.a.getWidth();
                        e76Var.L.getWidth();
                        i = b76Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = e76Var.c.a.getHeight();
                        e76Var.L.getHeight();
                        i2 = b76Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        e76Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (e76Var.V == Long.MIN_VALUE) {
                        e76Var.V = currentTimeMillis3;
                    }
                    e76Var.L.scrollBy(i, i2);
                    pp9 pp9Var = e76Var.c;
                    if (pp9Var != null) {
                        e76Var.p(pp9Var);
                    }
                    e76Var.L.removeCallbacks(e76Var.M);
                    RecyclerView recyclerView = e76Var.L;
                    WeakHashMap weakHashMap = sne.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                db4 db4Var = ((bt8) this.b).w0;
                if (db4Var instanceof hpd) {
                    ((hpd) db4Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (an.r2(true)) {
                        if (a41.a) {
                            mk4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            c58.n(mfe.w0).Y();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                    } else if (a41.a) {
                        mk4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 22:
                nf6 nf6Var = (nf6) this.b;
                nf6Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = nf6Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((lx7) this.b).a) {
                    obj = ((lx7) this.b).f;
                    ((lx7) this.b).f = lx7.k;
                }
                ((lx7) this.b).i(obj);
                return;
            case 24:
                ((qn6) this.b).d();
                return;
            case 25:
                kt6 kt6Var = (kt6) this.b;
                if (kt6Var.h == this) {
                    kt6Var.n();
                    an.i3(kt6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                e87 e87Var = (e87) this.b;
                e87Var.i(true);
                e87Var.Y.requestLayout();
                e87Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new tr(e87Var, (byte) 4));
                return;
            case 28:
                e87 e87Var2 = ((c87) this.b).b;
                if (e87Var2.g0 != null) {
                    e87Var2.g0 = null;
                    if (e87Var2.w0) {
                        e87Var2.q(e87Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            default:
                xi7 xi7Var = (xi7) this.b;
                ValueAnimator valueAnimator = xi7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                xi7Var.h.start();
                return;
        }
    }

    public /* synthetic */ u04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
