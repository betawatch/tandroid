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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i04 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ i04() {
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
        wp6 wp6Var = (wp6) this.b;
        y57 y57Var = wp6Var.a;
        fhc fhcVar = wp6Var.b;
        if (y57Var == null || fhcVar == null) {
            return;
        }
        String str2 = fhcVar.o;
        long j2 = fhcVar.p;
        long j3 = fhcVar.a;
        long j4 = fhcVar.c;
        long j5 = fhcVar.b;
        int i5 = fhcVar.k;
        int i6 = fhcVar.l;
        int i7 = fhcVar.g;
        int i8 = fhcVar.h;
        int i9 = fhcVar.i;
        int i10 = fhcVar.n;
        int i11 = fhcVar.m;
        int i12 = fhcVar.j;
        boolean z2 = fg3.B(y57.B0(y57Var.k)) || fhcVar.U;
        File file2 = new File(y57Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (g11.a) {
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
            yc4.b(sb.toString());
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
                long j6 = fhcVar.v;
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
        if (!fhcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && fhcVar.H == null && fhcVar.G == null && fhcVar.B == null && fhcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !fhcVar.s && j3 == -1 && fhcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        a70 a70Var = new a70(z, fhcVar, file3, wp6Var);
        fhcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, a70Var, fhcVar);
        of.soundInfos.addAll(fhcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = fhcVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = fhcVar.V;
            }
        }
        if (g11.a) {
            yc4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        fhc fhcVar2 = wp6Var.b;
        boolean z7 = fhcVar2.W;
        if (z7) {
            fhcVar2.W = false;
        }
        gl.d3(new so6(z, z6, true, wp6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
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
        na9 na9Var;
        LaunchActivity launchActivity;
        Object obj;
        ByteBuffer allocateDirect;
        double d;
        boolean z;
        byte b = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                x24 x24Var = (x24) this.b;
                if (x24Var.C0.s == null) {
                    x24Var.Y1 = false;
                    x24Var.Y();
                    return;
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (gl.o2(true)) {
                        if (g11.a) {
                            yc4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (g11.a) {
                        yc4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 2:
                ch4 ch4Var = (ch4) this.b;
                if (ch4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + ch4Var.r0;
                    ch4Var.r0 = f2;
                    ch4Var.setAnimationIdicatorProgress(ch4Var.k0.getInterpolation(f2));
                    float f3 = ch4Var.r0;
                    if (f3 > 1.0f) {
                        ch4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        gl.d3(ch4Var.x0);
                        return;
                    }
                    ch4Var.Q = false;
                    ch4Var.setEnabled(true);
                    xg4 xg4Var = ch4Var.K;
                    if (xg4Var != null) {
                        xg4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                vh4 vh4Var = (vh4) this.b;
                if (vh4Var.N) {
                    vh4Var.f.clear();
                    vh4Var.n.clear();
                    vh4Var.r.clear();
                    k99 k99Var = vh4Var.d;
                    if (k99Var != null) {
                        k99Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                xi4 xi4Var = (xi4) this.b;
                Context n = xi4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                xi4Var.D0.d(1);
                mj0 mj0Var = xi4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                al7 al7Var = mj0Var.y;
                if (al7Var == null) {
                    al7Var = new al7();
                    mj0Var.y = al7Var;
                }
                mj0.f(al7Var, string);
                return;
            case 5:
                gn4 gn4Var = (gn4) this.b;
                gn4Var.k();
                gn4Var.j();
                gn4Var.f.setAlpha(1.0f);
                return;
            case 6:
                eq4 eq4Var = (eq4) this.b;
                if (eq4Var.Z != null) {
                    eq4Var.j();
                    return;
                }
                return;
            case 7:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                gl.e3(fragmentContextView.t0, 1000L);
                return;
            case 8:
                ((hr4) this.b).A(true);
                return;
            case 9:
                js4 js4Var = (js4) this.b;
                if (js4Var.G.get()) {
                    js4Var.invalidate();
                    js4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 10:
                q45 q45Var = (q45) this.b;
                if (q45Var.d && q45Var.e && q45Var.k != null) {
                    if (SystemClock.elapsedRealtime() - q45Var.l >= 30000) {
                        q45Var.f("heartbeat timed out");
                        return;
                    }
                    q45Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - q45Var.l) + " ms ago");
                    q45Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    gl.e3(this, 15000L);
                    return;
                }
                return;
            case 11:
                ha5 ha5Var = ((t75) this.b).b;
                ha5Var.w1.setAnimation(ha5Var.D2);
                ha5Var.F2 = false;
                return;
            case 12:
                xb5 xb5Var = (xb5) this.b;
                if (xb5Var.w) {
                    xb5Var.i(false);
                    gl.e3(this, 250L);
                    return;
                }
                return;
            case 13:
                d85 d85Var = (d85) this.b;
                if (!d85Var.b || d85Var.R0.t2 != null) {
                    gl.e3(d85Var.i0, 3000L);
                    return;
                } else {
                    d85Var.h0 = false;
                    d85Var.setUiVisible(false);
                    return;
                }
            case 14:
                ys5 ys5Var = (ys5) this.b;
                try {
                    int w0 = pqb.w0(null, pqb.d6, false);
                    xs5 xs5Var = ys5Var.J;
                    if (xs5Var == null || ys5Var.fragmentView == null || ys5Var.P == w0) {
                        return;
                    }
                    ys5Var.P = w0;
                    xs5Var.postRunnable(new rl3((Object) xs5Var, w0, (byte) 16));
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 15:
                if (((xs5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    xs5 xs5Var2 = (xs5) this.b;
                    if (xs5Var2.e.equals(xs5Var2.b.eglGetCurrentContext())) {
                        xs5 xs5Var3 = (xs5) this.b;
                        break;
                    }
                    xs5 xs5Var4 = (xs5) this.b;
                    EGL10 egl10 = xs5Var4.b;
                    EGLDisplay eGLDisplay = xs5Var4.c;
                    EGLSurface eGLSurface = xs5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, xs5Var4.e)) {
                        if (g11.a) {
                            b00.w(((xs5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((xs5) this.b).s, 16L);
                    Intro.setPage(((xs5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    xs5 xs5Var5 = (xs5) this.b;
                    xs5Var5.b.eglSwapBuffers(xs5Var5.c, xs5Var5.f);
                    xs5 xs5Var6 = (xs5) this.b;
                    xs5Var6.s = currentTimeMillis;
                    if (xs5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((xs5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    xs5 xs5Var7 = (xs5) this.b;
                    xs5Var7.postRunnable(xs5Var7.x, Math.max(((long) (1000.0f / xs5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 16:
                au5 au5Var = (au5) this.b;
                bu5 bu5Var = au5Var.E;
                ot5 ot5Var = bu5Var.P1;
                if (ot5Var != null && ot5Var.getAdapter() != null) {
                    bu5Var.P1.getClass();
                    int S = RecyclerView.S(au5Var);
                    if (S >= 0) {
                        bu5Var.N1.t(bu5Var.P1.U(au5Var), S);
                    }
                }
                gl.d3(this);
                return;
            case 17:
                mv5 mv5Var = (mv5) this.b;
                jv5 jv5Var = mv5Var.y;
                if (mv5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = mv5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    y99 layoutManager = mv5Var.I.getLayoutManager();
                    Rect rect = mv5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        mv5Var.R = rect;
                    }
                    layoutManager.c(mv5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (mv5Var.s + mv5Var.n);
                        int paddingLeft = (i3 - mv5Var.R.left) - mv5Var.I.getPaddingLeft();
                        float f5 = mv5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((mv5Var.c.a.getWidth() + i3) + mv5Var.R.right) - (mv5Var.I.getWidth() - mv5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (mv5Var.w + mv5Var.r);
                            int paddingTop = (i4 - mv5Var.R.top) - mv5Var.I.getPaddingTop();
                            float f6 = mv5Var.r;
                            if (f6 >= 0.0f || paddingTop >= 0) {
                                if (f6 > 0.0f) {
                                    i2 = ((mv5Var.c.a.getHeight() + i4) + mv5Var.R.bottom) - (mv5Var.I.getHeight() - mv5Var.I.getPaddingBottom());
                                    break;
                                }
                            } else {
                                i2 = paddingTop;
                            }
                            if (i != 0) {
                                int width = mv5Var.c.a.getWidth();
                                mv5Var.I.getWidth();
                                i = jv5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height = mv5Var.c.a.getHeight();
                                mv5Var.I.getHeight();
                                i2 = jv5Var.j(height, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                mv5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (mv5Var.S == Long.MIN_VALUE) {
                                mv5Var.S = currentTimeMillis3;
                            }
                            mv5Var.I.scrollBy(i, i2);
                            na9Var = mv5Var.c;
                            if (na9Var != null) {
                                mv5Var.p(na9Var);
                            }
                            mv5Var.I.removeCallbacks(mv5Var.J);
                            RecyclerView recyclerView = mv5Var.I;
                            WeakHashMap weakHashMap = zjc.a;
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
                        if (mv5Var.S == Long.MIN_VALUE) {
                        }
                        mv5Var.I.scrollBy(i, i2);
                        na9Var = mv5Var.c;
                        if (na9Var != null) {
                        }
                        mv5Var.I.removeCallbacks(mv5Var.J);
                        RecyclerView recyclerView2 = mv5Var.I;
                        WeakHashMap weakHashMap2 = zjc.a;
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
                    if (mv5Var.S == Long.MIN_VALUE) {
                    }
                    mv5Var.I.scrollBy(i, i2);
                    na9Var = mv5Var.c;
                    if (na9Var != null) {
                    }
                    mv5Var.I.removeCallbacks(mv5Var.J);
                    RecyclerView recyclerView22 = mv5Var.I;
                    WeakHashMap weakHashMap22 = zjc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                q44 q44Var = ((he8) this.b).C0;
                if (q44Var instanceof hob) {
                    ((hob) q44Var).getEditText();
                    return;
                }
                return;
            case 19:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (gl.o2(true)) {
                        if (g11.a) {
                            yc4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            dr7.n(pdc.t0).Y();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (g11.a) {
                            yc4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 20:
                s36 s36Var = (s36) this.b;
                s36Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = s36Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 21:
                synchronized (((al7) this.b).a) {
                    obj = ((al7) this.b).f;
                    ((al7) this.b).f = al7.k;
                }
                ((al7) this.b).i(obj);
                return;
            case 22:
                ((tb6) this.b).b();
                return;
            case 23:
                ih6 ih6Var = (ih6) this.b;
                if (ih6Var.h == this) {
                    ih6Var.n();
                    gl.e3(ih6Var.h, 1000L);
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
                        mediaController2.H0(b2, mediaController2.E1, mediaController2.D1, mediaController2.F1);
                        return;
                    }
                    byteBuffer.limit(read);
                    char c = mediaController.B1;
                    mqc mqcVar = p5f.a;
                    if (mqcVar != null && read > 0) {
                        try {
                            mqcVar.o(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            yc4.g(th, true);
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
                                yc4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new nyc(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                gl.d3(new Runnable() { // from class: dp6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) i04.this.b;
                                        ep7.f(mediaController3.i1).k(ep7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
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
                                yc4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new nyc(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                gl.d3(new Runnable() { // from class: dp6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) i04.this.b;
                                        ep7.f(mediaController3.i1).k(ep7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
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
                    mediaController.O1.c(new nyc(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                    mediaController.N1.c(mediaController.P1);
                    gl.d3(new Runnable() { // from class: dp6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) i04.this.b;
                            ep7.f(mediaController3.i1).k(ep7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt22));
                        }
                    });
                    return;
                }
                return;
            case 25:
                a();
                return;
            case 26:
                fw6 fw6Var = (fw6) this.b;
                fw6Var.i(true);
                fw6Var.V.requestLayout();
                fw6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new up(fw6Var, b));
                return;
            case 27:
                fw6 fw6Var2 = ((dw6) this.b).b;
                if (fw6Var2.d0 != null) {
                    fw6Var2.d0 = null;
                    if (fw6Var2.t0) {
                        fw6Var2.q(fw6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                z67 z67Var = (z67) this.b;
                ValueAnimator valueAnimator = z67Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                z67Var.h.start();
                return;
            default:
                ((g87) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
        }
    }

    public /* synthetic */ i04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
