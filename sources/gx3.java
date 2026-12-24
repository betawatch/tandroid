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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gx3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ gx3() {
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
        cw6 cw6Var = (cw6) this.b;
        fc7 fc7Var = cw6Var.a;
        fsc fscVar = cw6Var.b;
        if (fc7Var == null || fscVar == null) {
            return;
        }
        String str2 = fscVar.o;
        long j2 = fscVar.p;
        long j3 = fscVar.a;
        long j4 = fscVar.c;
        long j5 = fscVar.b;
        int i5 = fscVar.k;
        int i6 = fscVar.l;
        int i7 = fscVar.g;
        int i8 = fscVar.h;
        int i9 = fscVar.i;
        int i10 = fscVar.n;
        int i11 = fscVar.m;
        int i12 = fscVar.j;
        boolean z = qi3.B(fc7.E0(fc7Var.k)) || fscVar.U;
        File file2 = new File(fc7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (l21.a) {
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
                long j6 = fscVar.v;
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
        if (!fscVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && fscVar.H == null && fscVar.G == null && fscVar.B == null && fscVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !fscVar.s && j3 == -1 && fscVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        j80 j80Var = new j80(y, fscVar, file3, cw6Var);
        fscVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, j80Var, fscVar);
        of.soundInfos.addAll(fscVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = fscVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = fscVar.V;
            }
        }
        if (l21.a) {
            zf4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        fsc fscVar2 = cw6Var.b;
        boolean z6 = fscVar2.W;
        if (z6) {
            fscVar2.W = false;
        }
        bm.g3(new ev6(y, z5, true, cw6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                nx3 nx3Var = (nx3) this.b;
                gx3 gx3Var = nx3Var.P;
                hx3 hx3Var = nx3Var.a;
                if (nx3Var.E || hx3Var == null || !nx3Var.N || nx3Var.w || bm.D || bm.E || !bm.S1()) {
                    return;
                }
                hx3Var.requestFocus();
                mx3 mx3Var = nx3Var.Q;
                if (mx3Var != null) {
                    ((u22) ((mnd) mx3Var).b).v(hx3Var);
                } else {
                    bm.I3(hx3Var);
                }
                bm.r(gx3Var);
                bm.h3(gx3Var, 100L);
                return;
            case 1:
                sl4 sl4Var = (sl4) ((k8) this.b).d;
                if (!sl4Var.a || ((ArrayList) sl4Var.c).isEmpty() || ((AnimatorSet) sl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) sl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                n54 n54Var = (n54) this.b;
                if (n54Var.C0.s == null) {
                    n54Var.Y1 = false;
                    n54Var.Y();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (bm.r2(true)) {
                        if (l21.a) {
                            zf4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (l21.a) {
                        zf4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                ck4 ck4Var = (ck4) this.b;
                if (ck4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + ck4Var.r0;
                    ck4Var.r0 = f2;
                    ck4Var.setAnimationIdicatorProgress(ck4Var.k0.getInterpolation(f2));
                    float f3 = ck4Var.r0;
                    if (f3 > 1.0f) {
                        ck4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        bm.g3(ck4Var.x0);
                        return;
                    }
                    ck4Var.Q = false;
                    ck4Var.setEnabled(true);
                    xj4 xj4Var = ck4Var.K;
                    if (xj4Var != null) {
                        xj4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                vk4 vk4Var = (vk4) this.b;
                if (vk4Var.N) {
                    vk4Var.f.clear();
                    vk4Var.n.clear();
                    vk4Var.r.clear();
                    ai9 ai9Var = vk4Var.d;
                    if (ai9Var != null) {
                        ai9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                vl4 vl4Var = (vl4) this.b;
                Context n = vl4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                vl4Var.D0.d(1);
                vk0 vk0Var = vl4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                hr7 hr7Var = vk0Var.y;
                if (hr7Var == null) {
                    hr7Var = new hr7();
                    vk0Var.y = hr7Var;
                }
                vk0.f(hr7Var, string);
                return;
            case 7:
                gq4 gq4Var = (gq4) this.b;
                gq4Var.k();
                gq4Var.j();
                gq4Var.f.setAlpha(1.0f);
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
                bm.h3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((hu4) this.b).A(true);
                return;
            case 11:
                sv4 sv4Var = (sv4) this.b;
                if (sv4Var.G.get()) {
                    sv4Var.invalidate();
                    sv4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                ia5 ia5Var = (ia5) this.b;
                if (ia5Var.d && ia5Var.e && ia5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - ia5Var.l >= 30000) {
                        ia5Var.f("heartbeat timed out");
                        return;
                    }
                    ia5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - ia5Var.l) + " ms ago");
                    ia5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    bm.h3(this, 15000L);
                    return;
                }
                return;
            case 13:
                jg5 jg5Var = ((td5) this.b).b;
                jg5Var.s1.setAnimation(jg5Var.z2);
                jg5Var.B2 = false;
                return;
            case 14:
                xh5 xh5Var = (xh5) this.b;
                if (xh5Var.w) {
                    xh5Var.i(false);
                    bm.h3(this, 250L);
                    return;
                }
                return;
            case 15:
                de5 de5Var = (de5) this.b;
                if (!de5Var.b || de5Var.R0.p2 != null) {
                    bm.h3(de5Var.i0, 3000L);
                    return;
                } else {
                    de5Var.h0 = false;
                    de5Var.setUiVisible(false);
                    return;
                }
            case 16:
                wy5 wy5Var = (wy5) this.b;
                try {
                    int v0 = p0c.v0(null, p0c.X5, false);
                    vy5 vy5Var = wy5Var.J;
                    if (vy5Var == null || wy5Var.fragmentView == null || wy5Var.P == v0) {
                        return;
                    }
                    wy5Var.P = v0;
                    vy5Var.postRunnable(new d33((Object) vy5Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 17:
                if (((vy5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    vy5 vy5Var2 = (vy5) this.b;
                    if (vy5Var2.e.equals(vy5Var2.b.eglGetCurrentContext())) {
                        vy5 vy5Var3 = (vy5) this.b;
                        break;
                    }
                    vy5 vy5Var4 = (vy5) this.b;
                    EGL10 egl10 = vy5Var4.b;
                    EGLDisplay eGLDisplay = vy5Var4.c;
                    EGLSurface eGLSurface = vy5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, vy5Var4.e)) {
                        if (l21.a) {
                            o40.x(((vy5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((vy5) this.b).s, 16L);
                    Intro.setPage(((vy5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r5.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    vy5 vy5Var5 = (vy5) this.b;
                    vy5Var5.b.eglSwapBuffers(vy5Var5.c, vy5Var5.f);
                    vy5 vy5Var6 = (vy5) this.b;
                    vy5Var6.s = currentTimeMillis;
                    if (vy5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((vy5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    vy5 vy5Var7 = (vy5) this.b;
                    vy5Var7.postRunnable(vy5Var7.x, Math.max(((long) (1000.0f / vy5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                zz5 zz5Var = (zz5) this.b;
                a06 a06Var = zz5Var.E;
                mz5 mz5Var = a06Var.L1;
                if (mz5Var != null && mz5Var.getAdapter() != null) {
                    a06Var.L1.getClass();
                    int U = RecyclerView.U(zz5Var);
                    if (U >= 0) {
                        a06Var.J1.t(a06Var.L1.W(zz5Var), U);
                    }
                }
                bm.g3(this);
                return;
            case 19:
                m16 m16Var = (m16) this.b;
                j16 j16Var = m16Var.y;
                if (m16Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = m16Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    ni9 layoutManager = m16Var.I.getLayoutManager();
                    Rect rect = m16Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        m16Var.R = rect;
                    }
                    layoutManager.c(m16Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (m16Var.s + m16Var.n);
                        i = (i3 - m16Var.R.left) - m16Var.I.getPaddingLeft();
                        float f5 = m16Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((m16Var.c.a.getWidth() + i3) + m16Var.R.right) - (m16Var.I.getWidth() - m16Var.I.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (m16Var.w + m16Var.r);
                        int paddingTop = (i4 - m16Var.R.top) - m16Var.I.getPaddingTop();
                        float f6 = m16Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((m16Var.c.a.getHeight() + i4) + m16Var.R.bottom) - (m16Var.I.getHeight() - m16Var.I.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = m16Var.c.a.getWidth();
                        m16Var.I.getWidth();
                        i = j16Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = m16Var.c.a.getHeight();
                        m16Var.I.getHeight();
                        i2 = j16Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        m16Var.S = Long.MIN_VALUE;
                        return;
                    }
                    if (m16Var.S == Long.MIN_VALUE) {
                        m16Var.S = currentTimeMillis3;
                    }
                    m16Var.I.scrollBy(i, i2);
                    cj9 cj9Var = m16Var.c;
                    if (cj9Var != null) {
                        m16Var.p(cj9Var);
                    }
                    m16Var.I.removeCallbacks(m16Var.J);
                    RecyclerView recyclerView = m16Var.I;
                    WeakHashMap weakHashMap = cvc.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                e74 e74Var = ((sm8) this.b).t0;
                if (e74Var instanceof hyb) {
                    ((hyb) e74Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.Z0 == this) {
                    if (bm.r2(true)) {
                        if (l21.a) {
                            zf4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            vy7.n(znc.t0).Y();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                    } else if (l21.a) {
                        zf4.b("didn't pass lock check");
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                u96 u96Var = (u96) this.b;
                u96Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = u96Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((hr7) this.b).a) {
                    obj = ((hr7) this.b).f;
                    ((hr7) this.b).f = hr7.k;
                }
                ((hr7) this.b).i(obj);
                return;
            case 24:
                ((wh6) this.b).b();
                return;
            case 25:
                on6 on6Var = (on6) this.b;
                if (on6Var.h == this) {
                    on6Var.n();
                    bm.h3(on6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                l27 l27Var = (l27) this.b;
                l27Var.i(true);
                l27Var.V.requestLayout();
                l27Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new uq(l27Var, (byte) 4));
                return;
            case 28:
                l27 l27Var2 = ((j27) this.b).b;
                if (l27Var2.d0 != null) {
                    l27Var2.d0 = null;
                    if (l27Var2.t0) {
                        l27Var2.q(l27Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            default:
                hd7 hd7Var = (hd7) this.b;
                ValueAnimator valueAnimator = hd7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                hd7Var.h.start();
                return;
        }
    }

    public /* synthetic */ gx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
