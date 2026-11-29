// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e14 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ e14() {
        this.a = (byte) 25;
    }

    private final void a() {
        File file;
        int i;
        String str;
        int i2;
        int i3;
        int i4;
        long j;
        MediaController z = MediaController.z();
        qq6 qq6Var = (qq6) this.b;
        s67 s67Var = qq6Var.a;
        qhc qhcVar = qq6Var.b;
        if (s67Var == null || qhcVar == null) {
            return;
        }
        String str2 = qhcVar.o;
        long j2 = qhcVar.p;
        long j3 = qhcVar.a;
        long j4 = qhcVar.c;
        long j5 = qhcVar.b;
        int i5 = qhcVar.k;
        int i6 = qhcVar.l;
        int i7 = qhcVar.g;
        int i8 = qhcVar.h;
        int i9 = qhcVar.i;
        int i10 = qhcVar.n;
        int i11 = qhcVar.m;
        int i12 = qhcVar.j;
        boolean z2 = fh3.B(s67.B0(s67Var.k)) || qhcVar.U;
        File file2 = new File(s67Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (f21.a) {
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
            fd4.b(sb.toString());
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
                long j6 = qhcVar.v;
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
        if (!qhcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && qhcVar.H == null && qhcVar.G == null && qhcVar.B == null && qhcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !qhcVar.s && j3 == -1 && qhcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        a80 a80Var = new a80(z, qhcVar, file3, qq6Var);
        qhcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, a80Var, qhcVar);
        of.soundInfos.addAll(qhcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = qhcVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = qhcVar.V;
            }
        }
        if (f21.a) {
            fd4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        qhc qhcVar2 = qq6Var.b;
        boolean z7 = qhcVar2.W;
        if (z7) {
            qhcVar2.W = false;
        }
        hm.c3(new np6(z, z6, true, qq6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:179:0x02ea, code lost:
    
        if (r7 > 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02a4, code lost:
    
        if (r9 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0397, code lost:
    
        if (r0.f.equals(r0.b.eglGetCurrentSurface(12377)) == false) goto L175;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0315 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0132  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        xa9 xa9Var;
        LaunchActivity launchActivity;
        Object obj;
        ByteBuffer allocateDirect;
        double d;
        boolean z;
        byte b = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                t34 t34Var = (t34) this.b;
                if (t34Var.C0.s == null) {
                    t34Var.Y1 = false;
                    t34Var.Z();
                    return;
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (hm.n2(true)) {
                        if (f21.a) {
                            fd4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (f21.a) {
                        fd4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 2:
                kh4 kh4Var = (kh4) this.b;
                if (kh4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + kh4Var.r0;
                    kh4Var.r0 = f2;
                    kh4Var.setAnimationIdicatorProgress(kh4Var.k0.getInterpolation(f2));
                    float f3 = kh4Var.r0;
                    if (f3 > 1.0f) {
                        kh4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        hm.c3(kh4Var.x0);
                        return;
                    }
                    kh4Var.Q = false;
                    kh4Var.setEnabled(true);
                    fh4 fh4Var = kh4Var.K;
                    if (fh4Var != null) {
                        fh4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                fi4 fi4Var = (fi4) this.b;
                if (fi4Var.N) {
                    fi4Var.f.clear();
                    fi4Var.n.clear();
                    fi4Var.r.clear();
                    t99 t99Var = fi4Var.d;
                    if (t99Var != null) {
                        t99Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                gj4 gj4Var = (gj4) this.b;
                Context n = gj4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                gj4Var.D0.d(1);
                mk0 mk0Var = gj4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                vl7 vl7Var = mk0Var.y;
                if (vl7Var == null) {
                    vl7Var = new vl7();
                    mk0Var.y = vl7Var;
                }
                mk0.f(vl7Var, string);
                return;
            case 5:
                mn4 mn4Var = (mn4) this.b;
                mn4Var.k();
                mn4Var.j();
                mn4Var.f.setAlpha(1.0f);
                return;
            case 6:
                jq4 jq4Var = (jq4) this.b;
                if (jq4Var.Z != null) {
                    jq4Var.j();
                    return;
                }
                return;
            case 7:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                hm.d3(fragmentContextView.t0, 1000L);
                return;
            case 8:
                ((mr4) this.b).A(true);
                return;
            case 9:
                os4 os4Var = (os4) this.b;
                if (os4Var.G.get()) {
                    os4Var.invalidate();
                    os4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 10:
                m55 m55Var = (m55) this.b;
                if (m55Var.d && m55Var.e && m55Var.k != null) {
                    if (SystemClock.elapsedRealtime() - m55Var.l >= 30000) {
                        m55Var.f("heartbeat timed out");
                        return;
                    }
                    m55Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - m55Var.l) + " ms ago");
                    m55Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    hm.d3(this, 15000L);
                    return;
                }
                return;
            case 11:
                db5 db5Var = ((o85) this.b).b;
                db5Var.w1.setAnimation(db5Var.D2);
                db5Var.F2 = false;
                return;
            case 12:
                tc5 tc5Var = (tc5) this.b;
                if (tc5Var.w) {
                    tc5Var.i(false);
                    hm.d3(this, 250L);
                    return;
                }
                return;
            case 13:
                y85 y85Var = (y85) this.b;
                if (!y85Var.b || y85Var.R0.t2 != null) {
                    hm.d3(y85Var.i0, 3000L);
                    return;
                } else {
                    y85Var.h0 = false;
                    y85Var.setUiVisible(false);
                    return;
                }
            case 14:
                tt5 tt5Var = (tt5) this.b;
                try {
                    int w0 = brb.w0(null, brb.d6, false);
                    st5 st5Var = tt5Var.J;
                    if (st5Var == null || tt5Var.fragmentView == null || tt5Var.P == w0) {
                        return;
                    }
                    tt5Var.P = w0;
                    st5Var.postRunnable(new om3((Object) st5Var, w0, (byte) 16));
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 15:
                if (((st5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    st5 st5Var2 = (st5) this.b;
                    if (st5Var2.e.equals(st5Var2.b.eglGetCurrentContext())) {
                        st5 st5Var3 = (st5) this.b;
                        break;
                    }
                    st5 st5Var4 = (st5) this.b;
                    EGL10 egl10 = st5Var4.b;
                    EGLDisplay eGLDisplay = st5Var4.c;
                    EGLSurface eGLSurface = st5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, st5Var4.e)) {
                        if (f21.a) {
                            b10.w(((st5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((st5) this.b).s, 16L);
                    Intro.setPage(((st5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    st5 st5Var5 = (st5) this.b;
                    st5Var5.b.eglSwapBuffers(st5Var5.c, st5Var5.f);
                    st5 st5Var6 = (st5) this.b;
                    st5Var6.s = currentTimeMillis;
                    if (st5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((st5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    st5 st5Var7 = (st5) this.b;
                    st5Var7.postRunnable(st5Var7.x, Math.max(((long) (1000.0f / st5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 16:
                vu5 vu5Var = (vu5) this.b;
                wu5 wu5Var = vu5Var.E;
                ju5 ju5Var = wu5Var.P1;
                if (ju5Var != null && ju5Var.getAdapter() != null) {
                    wu5Var.P1.getClass();
                    int S = RecyclerView.S(vu5Var);
                    if (S >= 0) {
                        wu5Var.N1.t(wu5Var.P1.U(vu5Var), S);
                    }
                }
                hm.c3(this);
                return;
            case 17:
                hw5 hw5Var = (hw5) this.b;
                ew5 ew5Var = hw5Var.y;
                if (hw5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = hw5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    ia9 layoutManager = hw5Var.I.getLayoutManager();
                    Rect rect = hw5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        hw5Var.R = rect;
                    }
                    layoutManager.c(hw5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (hw5Var.s + hw5Var.n);
                        int paddingLeft = (i3 - hw5Var.R.left) - hw5Var.I.getPaddingLeft();
                        float f5 = hw5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((hw5Var.c.a.getWidth() + i3) + hw5Var.R.right) - (hw5Var.I.getWidth() - hw5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (hw5Var.w + hw5Var.r);
                            int paddingTop = (i4 - hw5Var.R.top) - hw5Var.I.getPaddingTop();
                            float f6 = hw5Var.r;
                            if (f6 >= 0.0f || paddingTop >= 0) {
                                if (f6 > 0.0f) {
                                    i2 = ((hw5Var.c.a.getHeight() + i4) + hw5Var.R.bottom) - (hw5Var.I.getHeight() - hw5Var.I.getPaddingBottom());
                                    break;
                                }
                            } else {
                                i2 = paddingTop;
                            }
                            if (i != 0) {
                                int width = hw5Var.c.a.getWidth();
                                hw5Var.I.getWidth();
                                i = ew5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height = hw5Var.c.a.getHeight();
                                hw5Var.I.getHeight();
                                i2 = ew5Var.j(height, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                hw5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (hw5Var.S == Long.MIN_VALUE) {
                                hw5Var.S = currentTimeMillis3;
                            }
                            hw5Var.I.scrollBy(i, i2);
                            xa9Var = hw5Var.c;
                            if (xa9Var != null) {
                                hw5Var.p(xa9Var);
                            }
                            hw5Var.I.removeCallbacks(hw5Var.J);
                            RecyclerView recyclerView = hw5Var.I;
                            WeakHashMap weakHashMap = lkc.a;
                            recyclerView.postOnAnimation(this);
                            return;
                        }
                        i2 = 0;
                        if (i != 0) {
                        }
                        if (i2 != 0) {
                        }
                        if (i != 0) {
                        }
                        if (hw5Var.S == Long.MIN_VALUE) {
                        }
                        hw5Var.I.scrollBy(i, i2);
                        xa9Var = hw5Var.c;
                        if (xa9Var != null) {
                        }
                        hw5Var.I.removeCallbacks(hw5Var.J);
                        RecyclerView recyclerView2 = hw5Var.I;
                        WeakHashMap weakHashMap2 = lkc.a;
                        recyclerView2.postOnAnimation(this);
                        return;
                    }
                    i = 0;
                    if (layoutManager.e()) {
                    }
                    i2 = 0;
                    if (i != 0) {
                    }
                    if (i2 != 0) {
                    }
                    if (i != 0) {
                    }
                    if (hw5Var.S == Long.MIN_VALUE) {
                    }
                    hw5Var.I.scrollBy(i, i2);
                    xa9Var = hw5Var.c;
                    if (xa9Var != null) {
                    }
                    hw5Var.I.removeCallbacks(hw5Var.J);
                    RecyclerView recyclerView22 = hw5Var.I;
                    WeakHashMap weakHashMap22 = lkc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                m54 m54Var = ((re8) this.b).I0;
                if (m54Var instanceof tob) {
                    ((tob) m54Var).getEditText();
                    return;
                }
                return;
            case 19:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (hm.n2(true)) {
                        if (f21.a) {
                            fd4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            nr7.n(aec.t0).Y();
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (f21.a) {
                            fd4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 20:
                n46 n46Var = (n46) this.b;
                n46Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = n46Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 21:
                synchronized (((vl7) this.b).a) {
                    obj = ((vl7) this.b).f;
                    ((vl7) this.b).f = vl7.k;
                }
                ((vl7) this.b).i(obj);
                return;
            case 22:
                ((oc6) this.b).b();
                return;
            case 23:
                ei6 ei6Var = (ei6) this.b;
                if (ei6Var.h == this) {
                    ei6Var.n();
                    hm.d3(ei6Var.h, 1000L);
                    return;
                }
                return;
            case 24:
                MediaController mediaController = (MediaController) this.b;
                if (mediaController.f1 != null) {
                    if (mediaController.y1.isEmpty()) {
                        allocateDirect = ByteBuffer.allocateDirect(mediaController.A1);
                        allocateDirect.order(ByteOrder.nativeOrder());
                    } else {
                        allocateDirect = (ByteBuffer) mediaController.y1.get(0);
                        mediaController.y1.remove(0);
                    }
                    ByteBuffer byteBuffer = allocateDirect;
                    byteBuffer.rewind();
                    int read = mediaController.f1.read(byteBuffer, byteBuffer.capacity());
                    if (read <= 0) {
                        mediaController.y1.add(byteBuffer);
                        MediaController mediaController2 = (MediaController) this.b;
                        byte b2 = mediaController2.C1;
                        if (b2 == 3 || b2 == 4) {
                            return;
                        }
                        mediaController2.G0(b2, mediaController2.E1, mediaController2.D1, mediaController2.F1);
                        return;
                    }
                    byteBuffer.limit(read);
                    char c = mediaController.B1;
                    wqc wqcVar = b6f.a;
                    if (wqcVar != null && read > 0) {
                        try {
                            wqcVar.o(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            fd4.g(th, true);
                        }
                    }
                    try {
                        long j3 = mediaController.w1;
                        long j4 = (read / 2) + j3;
                        int length = (int) ((j3 / j4) * r0.length);
                        int length2 = mediaController.v1.length - length;
                        if (length != 0) {
                            try {
                                float length3 = r0.length / length;
                                float f7 = 0.0f;
                                for (int i5 = 0; i5 < length; i5++) {
                                    short[] sArr = mediaController.v1;
                                    sArr[i5] = sArr[(int) f7];
                                    f7 += length3;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                z = true;
                                d = 0.0d;
                                fd4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new yyc(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                hm.c3(new Runnable() { // from class: xp6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) e14.this.b;
                                        op7.f(mediaController3.i1).k(op7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
                                    }
                                });
                                return;
                            }
                        }
                        float f8 = (read / 2.0f) / length2;
                        d = 0.0d;
                        for (int i6 = 0; i6 < read / 2; i6++) {
                            try {
                                short s = byteBuffer.getShort();
                                d += s * s;
                                if (i6 == ((int) f)) {
                                    short[] sArr2 = mediaController.v1;
                                    if (length < sArr2.length) {
                                        sArr2[length] = s;
                                        f += f8;
                                        length++;
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                z = true;
                                fd4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new yyc(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                hm.c3(new Runnable() { // from class: xp6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) e14.this.b;
                                        op7.f(mediaController3.i1).k(op7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
                                    }
                                });
                                return;
                            }
                        }
                        mediaController.w1 = j4;
                    } catch (Exception e5) {
                        e = e5;
                        d = 0.0d;
                    }
                    byteBuffer.position(0);
                    final double sqrt22 = Math.sqrt((d / read) / 2.0d);
                    mediaController.O1.c(new yyc(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                    mediaController.N1.c(mediaController.P1);
                    hm.c3(new Runnable() { // from class: xp6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) e14.this.b;
                            op7.f(mediaController3.i1).k(op7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt22));
                        }
                    });
                    return;
                }
                return;
            case 25:
                a();
                return;
            case 26:
                zw6 zw6Var = (zw6) this.b;
                zw6Var.i(true);
                zw6Var.V.requestLayout();
                zw6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new uq(zw6Var, b));
                return;
            case 27:
                zw6 zw6Var2 = ((xw6) this.b).b;
                if (zw6Var2.d0 != null) {
                    zw6Var2.d0 = null;
                    if (zw6Var2.t0) {
                        zw6Var2.q(zw6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                t77 t77Var = (t77) this.b;
                ValueAnimator valueAnimator = t77Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                t77Var.h.start();
                return;
            default:
                ((a97) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
        }
    }

    public /* synthetic */ e14(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
