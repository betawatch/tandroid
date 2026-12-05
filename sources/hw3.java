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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hw3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ hw3() {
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
        bt6 bt6Var = (bt6) this.b;
        e97 e97Var = bt6Var.a;
        emc emcVar = bt6Var.b;
        if (e97Var == null || emcVar == null) {
            return;
        }
        String str2 = emcVar.o;
        long j2 = emcVar.p;
        long j3 = emcVar.a;
        long j4 = emcVar.c;
        long j5 = emcVar.b;
        int i5 = emcVar.k;
        int i6 = emcVar.l;
        int i7 = emcVar.g;
        int i8 = emcVar.h;
        int i9 = emcVar.i;
        int i10 = emcVar.n;
        int i11 = emcVar.m;
        int i12 = emcVar.j;
        boolean z2 = uh3.B(e97.B0(e97Var.k)) || emcVar.U;
        File file2 = new File(e97Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (e21.a) {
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
            ef4.b(sb.toString());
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
                long j6 = emcVar.v;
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
        if (!emcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && emcVar.H == null && emcVar.G == null && emcVar.B == null && emcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !emcVar.s && j3 == -1 && emcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        y70 y70Var = new y70(z, emcVar, file3, bt6Var);
        emcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, y70Var, emcVar);
        of.soundInfos.addAll(emcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = emcVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = emcVar.V;
            }
        }
        if (e21.a) {
            ef4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        emc emcVar2 = bt6Var.b;
        boolean z7 = emcVar2.W;
        if (z7) {
            emcVar2.W = false;
        }
        pl.e3(new yr6(z, z6, true, bt6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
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
        ue9 ue9Var;
        LaunchActivity launchActivity;
        Object obj;
        ByteBuffer allocateDirect;
        double d;
        byte b = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                pw3 pw3Var = (pw3) this.b;
                hw3 hw3Var = pw3Var.P;
                iw3 iw3Var = pw3Var.a;
                if (pw3Var.E || iw3Var == null || !pw3Var.N || pw3Var.w || pl.D || pl.E || !pl.Q1()) {
                    return;
                }
                iw3Var.requestFocus();
                ow3 ow3Var = pw3Var.Q;
                if (ow3Var != null) {
                    ((w22) ((ghd) ow3Var).a).v(iw3Var);
                } else {
                    pl.G3(iw3Var);
                }
                pl.r(hw3Var);
                pl.f3(hw3Var, 100L);
                return;
            case 1:
                bl4 bl4Var = (bl4) ((j8) this.b).d;
                if (!bl4Var.a || ((ArrayList) bl4Var.c).isEmpty() || ((AnimatorSet) bl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) bl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                s44 s44Var = (s44) this.b;
                if (s44Var.C0.s == null) {
                    s44Var.Y1 = false;
                    s44Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (pl.p2(true)) {
                        if (e21.a) {
                            ef4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (e21.a) {
                        ef4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                kj4 kj4Var = (kj4) this.b;
                if (kj4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + kj4Var.r0;
                    kj4Var.r0 = f2;
                    kj4Var.setAnimationIdicatorProgress(kj4Var.k0.getInterpolation(f2));
                    float f3 = kj4Var.r0;
                    if (f3 > 1.0f) {
                        kj4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        pl.e3(kj4Var.x0);
                        return;
                    }
                    kj4Var.Q = false;
                    kj4Var.setEnabled(true);
                    fj4 fj4Var = kj4Var.K;
                    if (fj4Var != null) {
                        fj4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ek4 ek4Var = (ek4) this.b;
                if (ek4Var.N) {
                    ek4Var.f.clear();
                    ek4Var.n.clear();
                    ek4Var.r.clear();
                    sd9 sd9Var = ek4Var.d;
                    if (sd9Var != null) {
                        sd9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                el4 el4Var = (el4) this.b;
                Context n = el4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                el4Var.D0.d(1);
                lk0 lk0Var = el4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                do7 do7Var = lk0Var.y;
                if (do7Var == null) {
                    do7Var = new do7();
                    lk0Var.y = do7Var;
                }
                lk0.f(do7Var, string);
                return;
            case 7:
                lp4 lp4Var = (lp4) this.b;
                lp4Var.k();
                lp4Var.j();
                lp4Var.f.setAlpha(1.0f);
                return;
            case 8:
                is4 is4Var = (is4) this.b;
                if (is4Var.Z != null) {
                    is4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                pl.f3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((lt4) this.b).A(true);
                return;
            case 11:
                nu4 nu4Var = (nu4) this.b;
                if (nu4Var.G.get()) {
                    nu4Var.invalidate();
                    nu4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                v75 v75Var = (v75) this.b;
                if (v75Var.d && v75Var.e && v75Var.k != null) {
                    if (SystemClock.elapsedRealtime() - v75Var.l >= 30000) {
                        v75Var.f("heartbeat timed out");
                        return;
                    }
                    v75Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - v75Var.l) + " ms ago");
                    v75Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    pl.f3(this, 15000L);
                    return;
                }
                return;
            case 13:
                nd5 nd5Var = ((ya5) this.b).b;
                nd5Var.s1.setAnimation(nd5Var.z2);
                nd5Var.B2 = false;
                return;
            case 14:
                cf5 cf5Var = (cf5) this.b;
                if (cf5Var.w) {
                    cf5Var.i(false);
                    pl.f3(this, 250L);
                    return;
                }
                return;
            case 15:
                ib5 ib5Var = (ib5) this.b;
                if (!ib5Var.b || ib5Var.R0.p2 != null) {
                    pl.f3(ib5Var.i0, 3000L);
                    return;
                } else {
                    ib5Var.h0 = false;
                    ib5Var.setUiVisible(false);
                    return;
                }
            case 16:
                cw5 cw5Var = (cw5) this.b;
                try {
                    int w0 = lvb.w0(null, lvb.d6, false);
                    bw5 bw5Var = cw5Var.J;
                    if (bw5Var == null || cw5Var.fragmentView == null || cw5Var.P == w0) {
                        return;
                    }
                    cw5Var.P = w0;
                    bw5Var.postRunnable(new en3((Object) bw5Var, w0, (byte) 17));
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 17:
                if (((bw5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    bw5 bw5Var2 = (bw5) this.b;
                    if (bw5Var2.e.equals(bw5Var2.b.eglGetCurrentContext())) {
                        bw5 bw5Var3 = (bw5) this.b;
                        break;
                    }
                    bw5 bw5Var4 = (bw5) this.b;
                    EGL10 egl10 = bw5Var4.b;
                    EGLDisplay eGLDisplay = bw5Var4.c;
                    EGLSurface eGLSurface = bw5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, bw5Var4.e)) {
                        if (e21.a) {
                            a10.w(((bw5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((bw5) this.b).s, 16L);
                    Intro.setPage(((bw5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    bw5 bw5Var5 = (bw5) this.b;
                    bw5Var5.b.eglSwapBuffers(bw5Var5.c, bw5Var5.f);
                    bw5 bw5Var6 = (bw5) this.b;
                    bw5Var6.s = currentTimeMillis;
                    if (bw5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((bw5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    bw5 bw5Var7 = (bw5) this.b;
                    bw5Var7.postRunnable(bw5Var7.x, Math.max(((long) (1000.0f / bw5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                fx5 fx5Var = (fx5) this.b;
                gx5 gx5Var = fx5Var.E;
                sw5 sw5Var = gx5Var.L1;
                if (sw5Var != null && sw5Var.getAdapter() != null) {
                    gx5Var.L1.getClass();
                    int S = RecyclerView.S(fx5Var);
                    if (S >= 0) {
                        gx5Var.J1.t(gx5Var.L1.U(fx5Var), S);
                    }
                }
                pl.e3(this);
                return;
            case 19:
                ty5 ty5Var = (ty5) this.b;
                qy5 qy5Var = ty5Var.y;
                if (ty5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = ty5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    fe9 layoutManager = ty5Var.I.getLayoutManager();
                    Rect rect = ty5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        ty5Var.R = rect;
                    }
                    layoutManager.c(ty5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (ty5Var.s + ty5Var.n);
                        int paddingLeft = (i3 - ty5Var.R.left) - ty5Var.I.getPaddingLeft();
                        float f5 = ty5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((ty5Var.c.a.getWidth() + i3) + ty5Var.R.right) - (ty5Var.I.getWidth() - ty5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (ty5Var.w + ty5Var.r);
                            int paddingTop = (i4 - ty5Var.R.top) - ty5Var.I.getPaddingTop();
                            float f6 = ty5Var.r;
                            if (f6 >= 0.0f || paddingTop >= 0) {
                                if (f6 > 0.0f) {
                                    i2 = ((ty5Var.c.a.getHeight() + i4) + ty5Var.R.bottom) - (ty5Var.I.getHeight() - ty5Var.I.getPaddingBottom());
                                    break;
                                }
                            } else {
                                i2 = paddingTop;
                            }
                            if (i != 0) {
                                int width = ty5Var.c.a.getWidth();
                                ty5Var.I.getWidth();
                                i = qy5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height = ty5Var.c.a.getHeight();
                                ty5Var.I.getHeight();
                                i2 = qy5Var.j(height, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                ty5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (ty5Var.S == Long.MIN_VALUE) {
                                ty5Var.S = currentTimeMillis3;
                            }
                            ty5Var.I.scrollBy(i, i2);
                            ue9Var = ty5Var.c;
                            if (ue9Var != null) {
                                ty5Var.p(ue9Var);
                            }
                            ty5Var.I.removeCallbacks(ty5Var.J);
                            RecyclerView recyclerView = ty5Var.I;
                            WeakHashMap weakHashMap = zoc.a;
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
                        if (ty5Var.S == Long.MIN_VALUE) {
                        }
                        ty5Var.I.scrollBy(i, i2);
                        ue9Var = ty5Var.c;
                        if (ue9Var != null) {
                        }
                        ty5Var.I.removeCallbacks(ty5Var.J);
                        RecyclerView recyclerView2 = ty5Var.I;
                        WeakHashMap weakHashMap2 = zoc.a;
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
                    if (ty5Var.S == Long.MIN_VALUE) {
                    }
                    ty5Var.I.scrollBy(i, i2);
                    ue9Var = ty5Var.c;
                    if (ue9Var != null) {
                    }
                    ty5Var.I.removeCallbacks(ty5Var.J);
                    RecyclerView recyclerView22 = ty5Var.I;
                    WeakHashMap weakHashMap22 = zoc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                j64 j64Var = ((ri8) this.b).M0;
                if (j64Var instanceof dtb) {
                    ((dtb) j64Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (pl.p2(true)) {
                        if (e21.a) {
                            ef4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            qv7.n(nic.t0).Y();
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (e21.a) {
                            ef4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                x66 x66Var = (x66) this.b;
                x66Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = x66Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((do7) this.b).a) {
                    obj = ((do7) this.b).f;
                    ((do7) this.b).f = do7.k;
                }
                ((do7) this.b).i(obj);
                return;
            case 24:
                ((af6) this.b).b();
                return;
            case 25:
                qk6 qk6Var = (qk6) this.b;
                if (qk6Var.h == this) {
                    qk6Var.n();
                    pl.f3(qk6Var.h, 1000L);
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
                    lvc lvcVar = ebf.a;
                    if (lvcVar != null && read > 0) {
                        try {
                            lvcVar.n(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            ef4.g(th, true);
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
                                ef4.g(e, true);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.b(new re7((Object) this, (Object) byteBuffer, read != byteBuffer.capacity(), (byte) 29));
                                mediaController.N1.b(mediaController.P1);
                                pl.e3(new Runnable() { // from class: is6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) hw3.this.b;
                                        rt7.f(mediaController3.i1).k(rt7.m2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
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
                    mediaController.O1.b(new re7((Object) this, (Object) byteBuffer, read != byteBuffer.capacity(), (byte) 29));
                    mediaController.N1.b(mediaController.P1);
                    pl.e3(new Runnable() { // from class: is6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) hw3.this.b;
                            rt7.f(mediaController3.i1).k(rt7.m2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
                        }
                    });
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                jz6 jz6Var = (jz6) this.b;
                jz6Var.i(true);
                jz6Var.V.requestLayout();
                jz6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new hq(jz6Var, b));
                return;
            default:
                jz6 jz6Var2 = ((hz6) this.b).b;
                if (jz6Var2.d0 != null) {
                    jz6Var2.d0 = null;
                    if (jz6Var2.t0) {
                        jz6Var2.q(jz6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
