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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t04 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ t04() {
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
        k17 k17Var = (k17) this.b;
        hh7 hh7Var = k17Var.a;
        die dieVar = k17Var.b;
        if (hh7Var == null || dieVar == null) {
            return;
        }
        String str2 = dieVar.o;
        long j2 = dieVar.p;
        long j3 = dieVar.a;
        long j4 = dieVar.c;
        long j5 = dieVar.b;
        int i5 = dieVar.k;
        int i6 = dieVar.l;
        int i7 = dieVar.g;
        int i8 = dieVar.h;
        int i9 = dieVar.i;
        int i10 = dieVar.n;
        int i11 = dieVar.m;
        int i12 = dieVar.j;
        boolean z = cm3.B(hh7.E0(hh7Var.k)) || dieVar.V;
        File file2 = new File(hh7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (z31.a) {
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
            lk4.b(sb.toString());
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
                long j6 = dieVar.w;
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
        if (!dieVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && dieVar.I == null && dieVar.H == null && dieVar.C == null && dieVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !dieVar.s && j3 == -1 && dieVar.b0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        s90 s90Var = new s90(x, dieVar, file3, k17Var);
        dieVar.X = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, s90Var, dieVar);
        of.soundInfos.addAll(dieVar.b0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = dieVar.W;
        if (!z3) {
            synchronized (x.b) {
                z3 = dieVar.W;
            }
        }
        if (z31.a) {
            lk4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        die dieVar2 = k17Var.b;
        boolean z6 = dieVar2.X;
        if (z6) {
            dieVar2.X = false;
        }
        an.h3(new o07(x, z5, true, k17Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                a14 a14Var = (a14) this.b;
                t04 t04Var = a14Var.S;
                u04 u04Var = a14Var.a;
                if (a14Var.H || u04Var == null || !a14Var.Q || a14Var.w || an.D || an.E || !an.S1()) {
                    return;
                }
                u04Var.requestFocus();
                z04 z04Var = a14Var.T;
                if (z04Var != null) {
                    ((s42) ((xef) z04Var).b).v(u04Var);
                } else {
                    an.J3(u04Var);
                }
                an.r(t04Var);
                an.i3(t04Var, 100L);
                return;
            case 1:
                lq4 lq4Var = (lq4) ((k8) this.b).d;
                if (!lq4Var.a || ((ArrayList) lq4Var.c).isEmpty() || ((AnimatorSet) lq4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) lq4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                i94 i94Var = (i94) this.b;
                if (i94Var.F0.s == null) {
                    i94Var.b2 = false;
                    i94Var.Y();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (an.r2(true)) {
                        if (z31.a) {
                            lk4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (z31.a) {
                        lk4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                ro4 ro4Var = (ro4) this.b;
                if (ro4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + ro4Var.u0;
                    ro4Var.u0 = f2;
                    ro4Var.setAnimationIdicatorProgress(ro4Var.n0.getInterpolation(f2));
                    float f3 = ro4Var.u0;
                    if (f3 > 1.0f) {
                        ro4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        an.h3(ro4Var.A0);
                        return;
                    }
                    ro4Var.T = false;
                    ro4Var.setEnabled(true);
                    mo4 mo4Var = ro4Var.N;
                    if (mo4Var != null) {
                        mo4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                np4 np4Var = (np4) this.b;
                if (np4Var.Q) {
                    np4Var.f.clear();
                    np4Var.n.clear();
                    np4Var.r.clear();
                    on9 on9Var = np4Var.d;
                    if (on9Var != null) {
                        on9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                oq4 oq4Var = (oq4) this.b;
                Context n = oq4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                oq4Var.G0.d(1);
                em0 em0Var = oq4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                xw7 xw7Var = em0Var.y;
                if (xw7Var == null) {
                    xw7Var = new xw7();
                    em0Var.y = xw7Var;
                }
                em0.f(xw7Var, string);
                return;
            case 7:
                yu4 yu4Var = (yu4) this.b;
                yu4Var.k();
                yu4Var.j();
                yu4Var.f.setAlpha(1.0f);
                return;
            case 8:
                xx4 xx4Var = (xx4) this.b;
                if (xx4Var.c0 != null) {
                    xx4Var.j();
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
                ((az4) this.b).A(true);
                return;
            case 11:
                m05 m05Var = (m05) this.b;
                if (m05Var.J.get()) {
                    m05Var.invalidate();
                    m05Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                pf5 pf5Var = (pf5) this.b;
                if (pf5Var.d && pf5Var.e && pf5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - pf5Var.l >= 30000) {
                        pf5Var.f("heartbeat timed out");
                        return;
                    }
                    pf5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - pf5Var.l) + " ms ago");
                    pf5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    an.i3(this, 15000L);
                    return;
                }
                return;
            case 13:
                nl5 nl5Var = ((yi5) this.b).b;
                nl5Var.v1.setAnimation(nl5Var.C2);
                nl5Var.E2 = false;
                return;
            case 14:
                bn5 bn5Var = (bn5) this.b;
                if (bn5Var.w) {
                    bn5Var.i(false);
                    an.i3(this, 250L);
                    return;
                }
                return;
            case 15:
                ij5 ij5Var = (ij5) this.b;
                if (!ij5Var.b || ij5Var.U0.s2 != null) {
                    an.i3(ij5Var.l0, 3000L);
                    return;
                } else {
                    ij5Var.k0 = false;
                    ij5Var.setUiVisible(false);
                    return;
                }
            case 16:
                m46 m46Var = (m46) this.b;
                try {
                    int v0 = fqd.v0(null, fqd.X5, false);
                    l46 l46Var = m46Var.M;
                    if (l46Var == null || m46Var.fragmentView == null || m46Var.S == v0) {
                        return;
                    }
                    m46Var.S = v0;
                    l46Var.postRunnable(new e53((Object) l46Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 17:
                if (((l46) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    l46 l46Var2 = (l46) this.b;
                    if (l46Var2.e.equals(l46Var2.b.eglGetCurrentContext())) {
                        l46 l46Var3 = (l46) this.b;
                        break;
                    }
                    l46 l46Var4 = (l46) this.b;
                    EGL10 egl10 = l46Var4.b;
                    EGLDisplay eGLDisplay = l46Var4.c;
                    EGLSurface eGLSurface = l46Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, l46Var4.e)) {
                        if (z31.a) {
                            w50.x(((l46) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((l46) this.b).s, 16L);
                    Intro.setPage(((l46) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    l46 l46Var5 = (l46) this.b;
                    l46Var5.b.eglSwapBuffers(l46Var5.c, l46Var5.f);
                    l46 l46Var6 = (l46) this.b;
                    l46Var6.s = currentTimeMillis;
                    if (l46Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((l46) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    l46 l46Var7 = (l46) this.b;
                    l46Var7.postRunnable(l46Var7.x, Math.max(((long) (1000.0f / l46Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                p56 p56Var = (p56) this.b;
                q56 q56Var = p56Var.H;
                d56 d56Var = q56Var.O1;
                if (d56Var != null && d56Var.getAdapter() != null) {
                    q56Var.O1.getClass();
                    int U = RecyclerView.U(p56Var);
                    if (U >= 0) {
                        q56Var.M1.t(q56Var.O1.W(p56Var), U);
                    }
                }
                an.h3(this);
                return;
            case 19:
                c76 c76Var = (c76) this.b;
                z66 z66Var = c76Var.y;
                if (c76Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = c76Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    bo9 layoutManager = c76Var.L.getLayoutManager();
                    Rect rect = c76Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        c76Var.U = rect;
                    }
                    layoutManager.c(c76Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (c76Var.s + c76Var.n);
                        i = (i3 - c76Var.U.left) - c76Var.L.getPaddingLeft();
                        float f5 = c76Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((c76Var.c.a.getWidth() + i3) + c76Var.U.right) - (c76Var.L.getWidth() - c76Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (c76Var.w + c76Var.r);
                        int paddingTop = (i4 - c76Var.U.top) - c76Var.L.getPaddingTop();
                        float f6 = c76Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((c76Var.c.a.getHeight() + i4) + c76Var.U.bottom) - (c76Var.L.getHeight() - c76Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = c76Var.c.a.getWidth();
                        c76Var.L.getWidth();
                        i = z66Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = c76Var.c.a.getHeight();
                        c76Var.L.getHeight();
                        i2 = z66Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        c76Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (c76Var.V == Long.MIN_VALUE) {
                        c76Var.V = currentTimeMillis3;
                    }
                    c76Var.L.scrollBy(i, i2);
                    qo9 qo9Var = c76Var.c;
                    if (qo9Var != null) {
                        c76Var.p(qo9Var);
                    }
                    c76Var.L.removeCallbacks(c76Var.M);
                    RecyclerView recyclerView = c76Var.L;
                    WeakHashMap weakHashMap = dme.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                cb4 cb4Var = ((bs8) this.b).w0;
                if (cb4Var instanceof ynd) {
                    ((ynd) cb4Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (an.r2(true)) {
                        if (z31.a) {
                            lk4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            o48.n(aee.w0).Y();
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                        }
                    } else if (z31.a) {
                        lk4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 22:
                lf6 lf6Var = (lf6) this.b;
                lf6Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = lf6Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((xw7) this.b).a) {
                    obj = ((xw7) this.b).f;
                    ((xw7) this.b).f = xw7.k;
                }
                ((xw7) this.b).i(obj);
                return;
            case 24:
                ((on6) this.b).d();
                return;
            case 25:
                it6 it6Var = (it6) this.b;
                if (it6Var.h == this) {
                    it6Var.n();
                    an.i3(it6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                q77 q77Var = (q77) this.b;
                q77Var.i(true);
                q77Var.Y.requestLayout();
                q77Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new tr(q77Var, (byte) 4));
                return;
            case 28:
                q77 q77Var2 = ((o77) this.b).b;
                if (q77Var2.g0 != null) {
                    q77Var2.g0 = null;
                    if (q77Var2.w0) {
                        q77Var2.q(q77Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            default:
                ji7 ji7Var = (ji7) this.b;
                ValueAnimator valueAnimator = ji7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                ji7Var.h.start();
                return;
        }
    }

    public /* synthetic */ t04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
