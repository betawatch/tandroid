// default package

import android.animation.AnimatorSet;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lw3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ lw3() {
        this.a = (byte) 27;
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
        ht6 ht6Var = (ht6) this.b;
        k97 k97Var = ht6Var.a;
        lmc lmcVar = ht6Var.b;
        if (k97Var == null || lmcVar == null) {
            return;
        }
        String str2 = lmcVar.o;
        long j2 = lmcVar.p;
        long j3 = lmcVar.a;
        long j4 = lmcVar.c;
        long j5 = lmcVar.b;
        int i5 = lmcVar.k;
        int i6 = lmcVar.l;
        int i7 = lmcVar.g;
        int i8 = lmcVar.h;
        int i9 = lmcVar.i;
        int i10 = lmcVar.n;
        int i11 = lmcVar.m;
        int i12 = lmcVar.j;
        boolean z2 = ai3.B(k97.B0(k97Var.k)) || lmcVar.U;
        File file2 = new File(k97Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (j21.a) {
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
            if4.b(sb.toString());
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
                long j6 = lmcVar.v;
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
        if (!lmcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && lmcVar.H == null && lmcVar.G == null && lmcVar.B == null && lmcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !lmcVar.s && j3 == -1 && lmcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        d80 d80Var = new d80(z, lmcVar, file3, ht6Var);
        lmcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, d80Var, lmcVar);
        of.soundInfos.addAll(lmcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = lmcVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = lmcVar.V;
            }
        }
        if (j21.a) {
            if4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        lmc lmcVar2 = ht6Var.b;
        boolean z7 = lmcVar2.W;
        if (z7) {
            lmcVar2.W = false;
        }
        ul.e3(new es6(z, z6, true, ht6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x02ba, code lost:
    
        if (r8 > 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0274, code lost:
    
        if (r9 > 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0367, code lost:
    
        if (r0.f.equals(r0.b.eglGetCurrentSurface(12377)) == false) goto L163;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ef9 ef9Var;
        LaunchActivity launchActivity;
        Object obj;
        ByteBuffer allocateDirect;
        double d;
        byte b = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                tw3 tw3Var = (tw3) this.b;
                lw3 lw3Var = tw3Var.P;
                mw3 mw3Var = tw3Var.a;
                if (tw3Var.E || mw3Var == null || !tw3Var.N || tw3Var.w || ul.D || ul.E || !ul.Q1()) {
                    return;
                }
                mw3Var.requestFocus();
                sw3 sw3Var = tw3Var.Q;
                if (sw3Var != null) {
                    ((b32) ((in6) sw3Var).a).w(mw3Var);
                } else {
                    ul.G3(mw3Var);
                }
                ul.r(lw3Var);
                ul.f3(lw3Var, 100L);
                return;
            case 1:
                dl4 dl4Var = (dl4) ((k8) this.b).d;
                if (!dl4Var.a || ((ArrayList) dl4Var.c).isEmpty() || ((AnimatorSet) dl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) dl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                w44 w44Var = (w44) this.b;
                if (w44Var.C0.s == null) {
                    w44Var.Y1 = false;
                    w44Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (ul.p2(true)) {
                        if (j21.a) {
                            if4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (j21.a) {
                        if4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                nj4 nj4Var = (nj4) this.b;
                if (nj4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + nj4Var.r0;
                    nj4Var.r0 = f2;
                    nj4Var.setAnimationIdicatorProgress(nj4Var.k0.getInterpolation(f2));
                    float f3 = nj4Var.r0;
                    if (f3 > 1.0f) {
                        nj4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        ul.e3(nj4Var.x0);
                        return;
                    }
                    nj4Var.Q = false;
                    nj4Var.setEnabled(true);
                    ij4 ij4Var = nj4Var.K;
                    if (ij4Var != null) {
                        ij4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                gk4 gk4Var = (gk4) this.b;
                if (gk4Var.N) {
                    gk4Var.f.clear();
                    gk4Var.n.clear();
                    gk4Var.r.clear();
                    be9 be9Var = gk4Var.d;
                    if (be9Var != null) {
                        be9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gl4 gl4Var = (gl4) this.b;
                Context n = gl4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                gl4Var.D0.d(1);
                qk0 qk0Var = gl4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                jo7 jo7Var = qk0Var.y;
                if (jo7Var == null) {
                    jo7Var = new jo7();
                    qk0Var.y = jo7Var;
                }
                qk0.f(jo7Var, string);
                return;
            case 7:
                np4 np4Var = (np4) this.b;
                np4Var.k();
                np4Var.j();
                np4Var.f.setAlpha(1.0f);
                return;
            case 8:
                ks4 ks4Var = (ks4) this.b;
                if (ks4Var.Z != null) {
                    ks4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                ul.f3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((pt4) this.b).A(true);
                return;
            case 11:
                ru4 ru4Var = (ru4) this.b;
                if (ru4Var.G.get()) {
                    ru4Var.invalidate();
                    ru4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                b85 b85Var = (b85) this.b;
                if (b85Var.d && b85Var.e && b85Var.k != null) {
                    if (SystemClock.elapsedRealtime() - b85Var.l >= 30000) {
                        b85Var.f("heartbeat timed out");
                        return;
                    }
                    b85Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - b85Var.l) + " ms ago");
                    b85Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    ul.f3(this, 15000L);
                    return;
                }
                return;
            case 13:
                td5 td5Var = ((eb5) this.b).b;
                td5Var.s1.setAnimation(td5Var.z2);
                td5Var.B2 = false;
                return;
            case 14:
                if5 if5Var = (if5) this.b;
                if (if5Var.w) {
                    if5Var.i(false);
                    ul.f3(this, 250L);
                    return;
                }
                return;
            case 15:
                ob5 ob5Var = (ob5) this.b;
                if (!ob5Var.b || ob5Var.R0.p2 != null) {
                    ul.f3(ob5Var.i0, 3000L);
                    return;
                } else {
                    ob5Var.h0 = false;
                    ob5Var.setUiVisible(false);
                    return;
                }
            case 16:
                hw5 hw5Var = (hw5) this.b;
                try {
                    int x0 = svb.x0(null, svb.d6, false);
                    gw5 gw5Var = hw5Var.J;
                    if (gw5Var == null || hw5Var.fragmentView == null || hw5Var.P == x0) {
                        return;
                    }
                    hw5Var.P = x0;
                    gw5Var.postRunnable(new kn3((Object) gw5Var, x0, (byte) 17));
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 17:
                if (((gw5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    gw5 gw5Var2 = (gw5) this.b;
                    if (gw5Var2.e.equals(gw5Var2.b.eglGetCurrentContext())) {
                        gw5 gw5Var3 = (gw5) this.b;
                        break;
                    }
                    gw5 gw5Var4 = (gw5) this.b;
                    EGL10 egl10 = gw5Var4.b;
                    EGLDisplay eGLDisplay = gw5Var4.c;
                    EGLSurface eGLSurface = gw5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, gw5Var4.e)) {
                        if (j21.a) {
                            f10.w(((gw5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((gw5) this.b).s, 16L);
                    Intro.setPage(((gw5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    gw5 gw5Var5 = (gw5) this.b;
                    gw5Var5.b.eglSwapBuffers(gw5Var5.c, gw5Var5.f);
                    gw5 gw5Var6 = (gw5) this.b;
                    gw5Var6.s = currentTimeMillis;
                    if (gw5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((gw5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    gw5 gw5Var7 = (gw5) this.b;
                    gw5Var7.postRunnable(gw5Var7.x, Math.max(((long) (1000.0f / gw5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                kx5 kx5Var = (kx5) this.b;
                lx5 lx5Var = kx5Var.E;
                xw5 xw5Var = lx5Var.L1;
                if (xw5Var != null && xw5Var.getAdapter() != null) {
                    lx5Var.L1.getClass();
                    int S = RecyclerView.S(kx5Var);
                    if (S >= 0) {
                        lx5Var.J1.t(lx5Var.L1.U(kx5Var), S);
                    }
                }
                ul.e3(this);
                return;
            case 19:
                yy5 yy5Var = (yy5) this.b;
                vy5 vy5Var = yy5Var.y;
                if (yy5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = yy5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    pe9 layoutManager = yy5Var.I.getLayoutManager();
                    Rect rect = yy5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        yy5Var.R = rect;
                    }
                    layoutManager.c(yy5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (yy5Var.s + yy5Var.n);
                        int paddingLeft = (i3 - yy5Var.R.left) - yy5Var.I.getPaddingLeft();
                        float f5 = yy5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((yy5Var.c.a.getWidth() + i3) + yy5Var.R.right) - (yy5Var.I.getWidth() - yy5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (yy5Var.w + yy5Var.r);
                            int paddingTop = (i4 - yy5Var.R.top) - yy5Var.I.getPaddingTop();
                            float f6 = yy5Var.r;
                            if (f6 >= 0.0f || paddingTop >= 0) {
                                if (f6 > 0.0f) {
                                    i2 = ((yy5Var.c.a.getHeight() + i4) + yy5Var.R.bottom) - (yy5Var.I.getHeight() - yy5Var.I.getPaddingBottom());
                                    break;
                                }
                            } else {
                                i2 = paddingTop;
                            }
                            if (i != 0) {
                                int width = yy5Var.c.a.getWidth();
                                yy5Var.I.getWidth();
                                i = vy5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height = yy5Var.c.a.getHeight();
                                yy5Var.I.getHeight();
                                i2 = vy5Var.j(height, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                yy5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (yy5Var.S == Long.MIN_VALUE) {
                                yy5Var.S = currentTimeMillis3;
                            }
                            yy5Var.I.scrollBy(i, i2);
                            ef9Var = yy5Var.c;
                            if (ef9Var != null) {
                                yy5Var.p(ef9Var);
                            }
                            yy5Var.I.removeCallbacks(yy5Var.J);
                            RecyclerView recyclerView = yy5Var.I;
                            WeakHashMap weakHashMap = gpc.a;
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
                        if (yy5Var.S == Long.MIN_VALUE) {
                        }
                        yy5Var.I.scrollBy(i, i2);
                        ef9Var = yy5Var.c;
                        if (ef9Var != null) {
                        }
                        yy5Var.I.removeCallbacks(yy5Var.J);
                        RecyclerView recyclerView2 = yy5Var.I;
                        WeakHashMap weakHashMap2 = gpc.a;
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
                    if (yy5Var.S == Long.MIN_VALUE) {
                    }
                    yy5Var.I.scrollBy(i, i2);
                    ef9Var = yy5Var.c;
                    if (ef9Var != null) {
                    }
                    yy5Var.I.removeCallbacks(yy5Var.J);
                    RecyclerView recyclerView22 = yy5Var.I;
                    WeakHashMap weakHashMap22 = gpc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                n64 n64Var = ((zi8) this.b).s0;
                if (n64Var instanceof ktb) {
                    ((ktb) n64Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (ul.p2(true)) {
                        if (j21.a) {
                            if4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            xv7.n(uic.t0).Y();
                        } catch (Exception e2) {
                            if4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (j21.a) {
                            if4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                c76 c76Var = (c76) this.b;
                c76Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = c76Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((jo7) this.b).a) {
                    obj = ((jo7) this.b).f;
                    ((jo7) this.b).f = jo7.k;
                }
                ((jo7) this.b).i(obj);
                return;
            case 24:
                ((ff6) this.b).b();
                return;
            case 25:
                vk6 vk6Var = (vk6) this.b;
                if (vk6Var.h == this) {
                    vk6Var.n();
                    ul.f3(vk6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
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
                    svc svcVar = kbf.a;
                    if (svcVar != null && read > 0) {
                        try {
                            svcVar.n(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            if4.g(th, true);
                        }
                    }
                    try {
                        long j3 = mediaController.w1;
                        long j4 = (read / 2) + j3;
                        int length = (int) ((j3 / j4) * r0.length);
                        int length2 = mediaController.v1.length - length;
                        if (length != 0) {
                            float length3 = r0.length / length;
                            float f7 = 0.0f;
                            for (int i5 = 0; i5 < length; i5++) {
                                short[] sArr = mediaController.v1;
                                sArr[i5] = sArr[(int) f7];
                                f7 += length3;
                            }
                        }
                        float f8 = (read / 2.0f) / length2;
                        int i6 = length;
                        d = 0.0d;
                        for (int i7 = 0; i7 < read / 2; i7++) {
                            try {
                                short s = byteBuffer.getShort();
                                d += s * s;
                                if (i7 == ((int) f)) {
                                    short[] sArr2 = mediaController.v1;
                                    if (i6 < sArr2.length) {
                                        sArr2[i6] = s;
                                        f += f8;
                                        i6++;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                if4.g(e, true);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.b(new we7((Object) this, (Object) byteBuffer, read != byteBuffer.capacity(), (byte) 29));
                                mediaController.N1.b(mediaController.P1);
                                ul.e3(new Runnable() { // from class: os6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) lw3.this.b;
                                        yt7.f(mediaController3.i1).k(yt7.m2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
                                    }
                                });
                                return;
                            }
                        }
                        mediaController.w1 = j4;
                    } catch (Exception e4) {
                        e = e4;
                        d = 0.0d;
                    }
                    byteBuffer.position(0);
                    final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                    mediaController.O1.b(new we7((Object) this, (Object) byteBuffer, read != byteBuffer.capacity(), (byte) 29));
                    mediaController.N1.b(mediaController.P1);
                    ul.e3(new Runnable() { // from class: os6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) lw3.this.b;
                            yt7.f(mediaController3.i1).k(yt7.m2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
                        }
                    });
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                pz6 pz6Var = (pz6) this.b;
                pz6Var.i(true);
                pz6Var.V.requestLayout();
                pz6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new mq(pz6Var, b));
                return;
            default:
                pz6 pz6Var2 = ((nz6) this.b).b;
                if (pz6Var2.d0 != null) {
                    pz6Var2.d0 = null;
                    if (pz6Var2.t0) {
                        pz6Var2.q(pz6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ lw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
