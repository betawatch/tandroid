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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l04 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ l04() {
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
        zq6 zq6Var = (zq6) this.b;
        a77 a77Var = zq6Var.a;
        nic nicVar = zq6Var.b;
        if (a77Var == null || nicVar == null) {
            return;
        }
        String str2 = nicVar.o;
        long j2 = nicVar.p;
        long j3 = nicVar.a;
        long j4 = nicVar.c;
        long j5 = nicVar.b;
        int i5 = nicVar.k;
        int i6 = nicVar.l;
        int i7 = nicVar.g;
        int i8 = nicVar.h;
        int i9 = nicVar.i;
        int i10 = nicVar.n;
        int i11 = nicVar.m;
        int i12 = nicVar.j;
        boolean z2 = ig3.B(a77.B0(a77Var.k)) || nicVar.U;
        File file2 = new File(a77Var.k.attachPath);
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
            ed4.b(sb.toString());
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
                long j6 = nicVar.v;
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
        if (!nicVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && nicVar.H == null && nicVar.G == null && nicVar.B == null && nicVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !nicVar.s && j3 == -1 && nicVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        a70 a70Var = new a70(z, nicVar, file3, zq6Var);
        nicVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, a70Var, nicVar);
        of.soundInfos.addAll(nicVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = nicVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = nicVar.V;
            }
        }
        if (g11.a) {
            ed4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        nic nicVar2 = zq6Var.b;
        boolean z7 = nicVar2.W;
        if (z7) {
            nicVar2.W = false;
        }
        hl.d3(new wp6(z, z6, true, zq6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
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
        ub9 ub9Var;
        LaunchActivity launchActivity;
        Object obj;
        ByteBuffer allocateDirect;
        double d;
        boolean z;
        byte b = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                a34 a34Var = (a34) this.b;
                if (a34Var.C0.s == null) {
                    a34Var.Y1 = false;
                    a34Var.Z();
                    return;
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (hl.o2(true)) {
                        if (g11.a) {
                            ed4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (g11.a) {
                        ed4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 2:
                ih4 ih4Var = (ih4) this.b;
                if (ih4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + ih4Var.r0;
                    ih4Var.r0 = f2;
                    ih4Var.setAnimationIdicatorProgress(ih4Var.k0.getInterpolation(f2));
                    float f3 = ih4Var.r0;
                    if (f3 > 1.0f) {
                        ih4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        hl.d3(ih4Var.x0);
                        return;
                    }
                    ih4Var.Q = false;
                    ih4Var.setEnabled(true);
                    dh4 dh4Var = ih4Var.K;
                    if (dh4Var != null) {
                        dh4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ci4 ci4Var = (ci4) this.b;
                if (ci4Var.N) {
                    ci4Var.f.clear();
                    ci4Var.n.clear();
                    ci4Var.r.clear();
                    qa9 qa9Var = ci4Var.d;
                    if (qa9Var != null) {
                        qa9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ej4 ej4Var = (ej4) this.b;
                Context n = ej4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                ej4Var.D0.d(1);
                mj0 mj0Var = ej4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                cm7 cm7Var = mj0Var.y;
                if (cm7Var == null) {
                    cm7Var = new cm7();
                    mj0Var.y = cm7Var;
                }
                mj0.f(cm7Var, string);
                return;
            case 5:
                ln4 ln4Var = (ln4) this.b;
                ln4Var.k();
                ln4Var.j();
                ln4Var.f.setAlpha(1.0f);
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
                hl.e3(fragmentContextView.t0, 1000L);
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
                u55 u55Var = (u55) this.b;
                if (u55Var.d && u55Var.e && u55Var.k != null) {
                    if (SystemClock.elapsedRealtime() - u55Var.l >= 30000) {
                        u55Var.f("heartbeat timed out");
                        return;
                    }
                    u55Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - u55Var.l) + " ms ago");
                    u55Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    hl.e3(this, 15000L);
                    return;
                }
                return;
            case 11:
                lb5 lb5Var = ((x85) this.b).b;
                lb5Var.w1.setAnimation(lb5Var.D2);
                lb5Var.F2 = false;
                return;
            case 12:
                bd5 bd5Var = (bd5) this.b;
                if (bd5Var.w) {
                    bd5Var.i(false);
                    hl.e3(this, 250L);
                    return;
                }
                return;
            case 13:
                h95 h95Var = (h95) this.b;
                if (!h95Var.b || h95Var.R0.t2 != null) {
                    hl.e3(h95Var.i0, 3000L);
                    return;
                } else {
                    h95Var.h0 = false;
                    h95Var.setUiVisible(false);
                    return;
                }
            case 14:
                bu5 bu5Var = (bu5) this.b;
                try {
                    int w0 = xrb.w0(null, xrb.d6, false);
                    au5 au5Var = bu5Var.J;
                    if (au5Var == null || bu5Var.fragmentView == null || bu5Var.P == w0) {
                        return;
                    }
                    bu5Var.P = w0;
                    au5Var.postRunnable(new tl3((Object) au5Var, w0, (byte) 16));
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 15:
                if (((au5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    au5 au5Var2 = (au5) this.b;
                    if (au5Var2.e.equals(au5Var2.b.eglGetCurrentContext())) {
                        au5 au5Var3 = (au5) this.b;
                        break;
                    }
                    au5 au5Var4 = (au5) this.b;
                    EGL10 egl10 = au5Var4.b;
                    EGLDisplay eGLDisplay = au5Var4.c;
                    EGLSurface eGLSurface = au5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, au5Var4.e)) {
                        if (g11.a) {
                            b00.w(((au5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((au5) this.b).s, 16L);
                    Intro.setPage(((au5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    au5 au5Var5 = (au5) this.b;
                    au5Var5.b.eglSwapBuffers(au5Var5.c, au5Var5.f);
                    au5 au5Var6 = (au5) this.b;
                    au5Var6.s = currentTimeMillis;
                    if (au5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((au5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    au5 au5Var7 = (au5) this.b;
                    au5Var7.postRunnable(au5Var7.x, Math.max(((long) (1000.0f / au5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 16:
                dv5 dv5Var = (dv5) this.b;
                ev5 ev5Var = dv5Var.E;
                ru5 ru5Var = ev5Var.P1;
                if (ru5Var != null && ru5Var.getAdapter() != null) {
                    ev5Var.P1.getClass();
                    int S = RecyclerView.S(dv5Var);
                    if (S >= 0) {
                        ev5Var.N1.t(ev5Var.P1.U(dv5Var), S);
                    }
                }
                hl.d3(this);
                return;
            case 17:
                pw5 pw5Var = (pw5) this.b;
                mw5 mw5Var = pw5Var.y;
                if (pw5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = pw5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    fb9 layoutManager = pw5Var.I.getLayoutManager();
                    Rect rect = pw5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        pw5Var.R = rect;
                    }
                    layoutManager.c(pw5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (pw5Var.s + pw5Var.n);
                        int paddingLeft = (i3 - pw5Var.R.left) - pw5Var.I.getPaddingLeft();
                        float f5 = pw5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((pw5Var.c.a.getWidth() + i3) + pw5Var.R.right) - (pw5Var.I.getWidth() - pw5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (pw5Var.w + pw5Var.r);
                            int paddingTop = (i4 - pw5Var.R.top) - pw5Var.I.getPaddingTop();
                            float f6 = pw5Var.r;
                            if (f6 >= 0.0f || paddingTop >= 0) {
                                if (f6 > 0.0f) {
                                    i2 = ((pw5Var.c.a.getHeight() + i4) + pw5Var.R.bottom) - (pw5Var.I.getHeight() - pw5Var.I.getPaddingBottom());
                                    break;
                                }
                            } else {
                                i2 = paddingTop;
                            }
                            if (i != 0) {
                                int width = pw5Var.c.a.getWidth();
                                pw5Var.I.getWidth();
                                i = mw5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height = pw5Var.c.a.getHeight();
                                pw5Var.I.getHeight();
                                i2 = mw5Var.j(height, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                pw5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (pw5Var.S == Long.MIN_VALUE) {
                                pw5Var.S = currentTimeMillis3;
                            }
                            pw5Var.I.scrollBy(i, i2);
                            ub9Var = pw5Var.c;
                            if (ub9Var != null) {
                                pw5Var.p(ub9Var);
                            }
                            pw5Var.I.removeCallbacks(pw5Var.J);
                            RecyclerView recyclerView = pw5Var.I;
                            WeakHashMap weakHashMap = hlc.a;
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
                        if (pw5Var.S == Long.MIN_VALUE) {
                        }
                        pw5Var.I.scrollBy(i, i2);
                        ub9Var = pw5Var.c;
                        if (ub9Var != null) {
                        }
                        pw5Var.I.removeCallbacks(pw5Var.J);
                        RecyclerView recyclerView2 = pw5Var.I;
                        WeakHashMap weakHashMap2 = hlc.a;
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
                    if (pw5Var.S == Long.MIN_VALUE) {
                    }
                    pw5Var.I.scrollBy(i, i2);
                    ub9Var = pw5Var.c;
                    if (ub9Var != null) {
                    }
                    pw5Var.I.removeCallbacks(pw5Var.J);
                    RecyclerView recyclerView22 = pw5Var.I;
                    WeakHashMap weakHashMap22 = hlc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                t44 t44Var = ((pf8) this.b).I0;
                if (t44Var instanceof ppb) {
                    ((ppb) t44Var).getEditText();
                    return;
                }
                return;
            case 19:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (hl.o2(true)) {
                        if (g11.a) {
                            ed4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            ls7.n(wec.t0).Y();
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (g11.a) {
                            ed4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 20:
                v46 v46Var = (v46) this.b;
                v46Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = v46Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 21:
                synchronized (((cm7) this.b).a) {
                    obj = ((cm7) this.b).f;
                    ((cm7) this.b).f = cm7.k;
                }
                ((cm7) this.b).i(obj);
                return;
            case 22:
                ((xc6) this.b).b();
                return;
            case 23:
                ni6 ni6Var = (ni6) this.b;
                if (ni6Var.h == this) {
                    ni6Var.n();
                    hl.e3(ni6Var.h, 1000L);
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
                    wrc wrcVar = j7f.a;
                    if (wrcVar != null && read > 0) {
                        try {
                            wrcVar.o(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            ed4.g(th, true);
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
                                ed4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new f0d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                hl.d3(new Runnable() { // from class: gq6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) l04.this.b;
                                        lq7.f(mediaController3.i1).k(lq7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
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
                                ed4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new f0d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                hl.d3(new Runnable() { // from class: gq6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) l04.this.b;
                                        lq7.f(mediaController3.i1).k(lq7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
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
                    mediaController.O1.c(new f0d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                    mediaController.N1.c(mediaController.P1);
                    hl.d3(new Runnable() { // from class: gq6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) l04.this.b;
                            lq7.f(mediaController3.i1).k(lq7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt22));
                        }
                    });
                    return;
                }
                return;
            case 25:
                a();
                return;
            case 26:
                hx6 hx6Var = (hx6) this.b;
                hx6Var.i(true);
                hx6Var.V.requestLayout();
                hx6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new up(hx6Var, b));
                return;
            case 27:
                hx6 hx6Var2 = ((fx6) this.b).b;
                if (hx6Var2.d0 != null) {
                    hx6Var2.d0 = null;
                    if (hx6Var2.t0) {
                        hx6Var2.q(hx6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                b87 b87Var = (b87) this.b;
                ValueAnimator valueAnimator = b87Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                b87Var.h.start();
                return;
            default:
                ((i97) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
        }
    }

    public /* synthetic */ l04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
