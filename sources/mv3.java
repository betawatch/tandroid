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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mv3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ mv3() {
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
        xr6 xr6Var = (xr6) this.b;
        a87 a87Var = xr6Var.a;
        sjc sjcVar = xr6Var.b;
        if (a87Var == null || sjcVar == null) {
            return;
        }
        String str2 = sjcVar.o;
        long j2 = sjcVar.p;
        long j3 = sjcVar.a;
        long j4 = sjcVar.c;
        long j5 = sjcVar.b;
        int i5 = sjcVar.k;
        int i6 = sjcVar.l;
        int i7 = sjcVar.g;
        int i8 = sjcVar.h;
        int i9 = sjcVar.i;
        int i10 = sjcVar.n;
        int i11 = sjcVar.m;
        int i12 = sjcVar.j;
        boolean z2 = bh3.B(a87.B0(a87Var.k)) || sjcVar.U;
        File file2 = new File(a87Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (r11.a) {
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
            ae4.b(sb.toString());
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
                long j6 = sjcVar.v;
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
        if (!sjcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && sjcVar.H == null && sjcVar.G == null && sjcVar.B == null && sjcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !sjcVar.s && j3 == -1 && sjcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        k70 k70Var = new k70(z, sjcVar, file3, xr6Var);
        sjcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, k70Var, sjcVar);
        of.soundInfos.addAll(sjcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = sjcVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = sjcVar.V;
            }
        }
        if (r11.a) {
            ae4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        sjc sjcVar2 = xr6Var.b;
        boolean z7 = sjcVar2.W;
        if (z7) {
            sjcVar2.W = false;
        }
        gl.d3(new uq6(z, z6, true, xr6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x027d, code lost:
    
        if (r9 > 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0370, code lost:
    
        if (r0.f.equals(r0.b.eglGetCurrentSurface(12377)) == false) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        yc9 yc9Var;
        int height;
        LaunchActivity launchActivity;
        Object obj;
        ByteBuffer allocateDirect;
        double d;
        boolean z;
        byte b = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                uv3 uv3Var = (uv3) this.b;
                mv3 mv3Var = uv3Var.P;
                nv3 nv3Var = uv3Var.a;
                if (uv3Var.E || nv3Var == null || !uv3Var.N || uv3Var.w || gl.D || gl.E || !gl.P1()) {
                    return;
                }
                nv3Var.requestFocus();
                tv3 tv3Var = uv3Var.Q;
                if (tv3Var != null) {
                    ((j22) ((red) tv3Var).a).w(nv3Var);
                } else {
                    gl.F3(nv3Var);
                }
                gl.r(mv3Var);
                gl.e3(mv3Var, 100L);
                return;
            case 1:
                wj4 wj4Var = (wj4) ((i8) this.b).d;
                if (!wj4Var.a || ((ArrayList) wj4Var.c).isEmpty() || ((AnimatorSet) wj4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) wj4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                x34 x34Var = (x34) this.b;
                if (x34Var.C0.s == null) {
                    x34Var.Y1 = false;
                    x34Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (gl.o2(true)) {
                        if (r11.a) {
                            ae4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (r11.a) {
                        ae4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                gi4 gi4Var = (gi4) this.b;
                if (gi4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + gi4Var.r0;
                    gi4Var.r0 = f2;
                    gi4Var.setAnimationIdicatorProgress(gi4Var.k0.getInterpolation(f2));
                    float f3 = gi4Var.r0;
                    if (f3 > 1.0f) {
                        gi4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        gl.d3(gi4Var.x0);
                        return;
                    }
                    gi4Var.Q = false;
                    gi4Var.setEnabled(true);
                    bi4 bi4Var = gi4Var.K;
                    if (bi4Var != null) {
                        bi4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                aj4 aj4Var = (aj4) this.b;
                if (aj4Var.N) {
                    aj4Var.f.clear();
                    aj4Var.n.clear();
                    aj4Var.r.clear();
                    sb9 sb9Var = aj4Var.d;
                    if (sb9Var != null) {
                        sb9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ak4 ak4Var = (ak4) this.b;
                Context n = ak4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                ak4Var.D0.d(1);
                xj0 xj0Var = ak4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                cn7 cn7Var = xj0Var.y;
                if (cn7Var == null) {
                    cn7Var = new cn7();
                    xj0Var.y = cn7Var;
                }
                xj0.f(cn7Var, string);
                return;
            case 7:
                jo4 jo4Var = (jo4) this.b;
                jo4Var.k();
                jo4Var.j();
                jo4Var.f.setAlpha(1.0f);
                return;
            case 8:
                gr4 gr4Var = (gr4) this.b;
                if (gr4Var.Z != null) {
                    gr4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                gl.e3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((js4) this.b).A(true);
                return;
            case 11:
                lt4 lt4Var = (lt4) this.b;
                if (lt4Var.G.get()) {
                    lt4Var.invalidate();
                    lt4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                s65 s65Var = (s65) this.b;
                if (s65Var.d && s65Var.e && s65Var.k != null) {
                    if (SystemClock.elapsedRealtime() - s65Var.l >= 30000) {
                        s65Var.f("heartbeat timed out");
                        return;
                    }
                    s65Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - s65Var.l) + " ms ago");
                    s65Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    gl.e3(this, 15000L);
                    return;
                }
                return;
            case 13:
                jc5 jc5Var = ((v95) this.b).b;
                jc5Var.s1.setAnimation(jc5Var.z2);
                jc5Var.B2 = false;
                return;
            case 14:
                ae5 ae5Var = (ae5) this.b;
                if (ae5Var.w) {
                    ae5Var.i(false);
                    gl.e3(this, 250L);
                    return;
                }
                return;
            case 15:
                fa5 fa5Var = (fa5) this.b;
                if (!fa5Var.b || fa5Var.R0.p2 != null) {
                    gl.e3(fa5Var.i0, 3000L);
                    return;
                } else {
                    fa5Var.h0 = false;
                    fa5Var.setUiVisible(false);
                    return;
                }
            case 16:
                zu5 zu5Var = (zu5) this.b;
                try {
                    int w0 = ctb.w0(null, ctb.d6, false);
                    yu5 yu5Var = zu5Var.J;
                    if (yu5Var == null || zu5Var.fragmentView == null || zu5Var.P == w0) {
                        return;
                    }
                    zu5Var.P = w0;
                    yu5Var.postRunnable(new lm3((Object) yu5Var, w0, (byte) 16));
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 17:
                if (((yu5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    yu5 yu5Var2 = (yu5) this.b;
                    if (yu5Var2.e.equals(yu5Var2.b.eglGetCurrentContext())) {
                        yu5 yu5Var3 = (yu5) this.b;
                        break;
                    }
                    yu5 yu5Var4 = (yu5) this.b;
                    EGL10 egl10 = yu5Var4.b;
                    EGLDisplay eGLDisplay = yu5Var4.c;
                    EGLSurface eGLSurface = yu5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, yu5Var4.e)) {
                        if (r11.a) {
                            m00.w(((yu5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((yu5) this.b).s, 16L);
                    Intro.setPage(((yu5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    yu5 yu5Var5 = (yu5) this.b;
                    yu5Var5.b.eglSwapBuffers(yu5Var5.c, yu5Var5.f);
                    yu5 yu5Var6 = (yu5) this.b;
                    yu5Var6.s = currentTimeMillis;
                    if (yu5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((yu5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    yu5 yu5Var7 = (yu5) this.b;
                    yu5Var7.postRunnable(yu5Var7.x, Math.max(((long) (1000.0f / yu5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                cw5 cw5Var = (cw5) this.b;
                dw5 dw5Var = cw5Var.E;
                pv5 pv5Var = dw5Var.L1;
                if (pv5Var != null && pv5Var.getAdapter() != null) {
                    dw5Var.L1.getClass();
                    int S = RecyclerView.S(cw5Var);
                    if (S >= 0) {
                        dw5Var.J1.t(dw5Var.L1.U(cw5Var), S);
                    }
                }
                gl.d3(this);
                return;
            case 19:
                ox5 ox5Var = (ox5) this.b;
                lx5 lx5Var = ox5Var.y;
                if (ox5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = ox5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    jc9 layoutManager = ox5Var.I.getLayoutManager();
                    Rect rect = ox5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        ox5Var.R = rect;
                    }
                    layoutManager.c(ox5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (ox5Var.s + ox5Var.n);
                        int paddingLeft = (i3 - ox5Var.R.left) - ox5Var.I.getPaddingLeft();
                        float f5 = ox5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((ox5Var.c.a.getWidth() + i3) + ox5Var.R.right) - (ox5Var.I.getWidth() - ox5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (ox5Var.w + ox5Var.r);
                            i2 = (i4 - ox5Var.R.top) - ox5Var.I.getPaddingTop();
                            float f6 = ox5Var.r;
                            if (f6 >= 0.0f || i2 >= 0) {
                                if (f6 > 0.0f && (height = ((ox5Var.c.a.getHeight() + i4) + ox5Var.R.bottom) - (ox5Var.I.getHeight() - ox5Var.I.getPaddingBottom())) > 0) {
                                    i2 = height;
                                }
                            }
                            if (i != 0) {
                                int width = ox5Var.c.a.getWidth();
                                ox5Var.I.getWidth();
                                i = lx5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height2 = ox5Var.c.a.getHeight();
                                ox5Var.I.getHeight();
                                i2 = lx5Var.j(height2, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                ox5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (ox5Var.S == Long.MIN_VALUE) {
                                ox5Var.S = currentTimeMillis3;
                            }
                            ox5Var.I.scrollBy(i, i2);
                            yc9Var = ox5Var.c;
                            if (yc9Var != null) {
                                ox5Var.p(yc9Var);
                            }
                            ox5Var.I.removeCallbacks(ox5Var.J);
                            RecyclerView recyclerView = ox5Var.I;
                            WeakHashMap weakHashMap = lmc.a;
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
                        if (ox5Var.S == Long.MIN_VALUE) {
                        }
                        ox5Var.I.scrollBy(i, i2);
                        yc9Var = ox5Var.c;
                        if (yc9Var != null) {
                        }
                        ox5Var.I.removeCallbacks(ox5Var.J);
                        RecyclerView recyclerView2 = ox5Var.I;
                        WeakHashMap weakHashMap2 = lmc.a;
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
                    if (ox5Var.S == Long.MIN_VALUE) {
                    }
                    ox5Var.I.scrollBy(i, i2);
                    yc9Var = ox5Var.c;
                    if (yc9Var != null) {
                    }
                    ox5Var.I.removeCallbacks(ox5Var.J);
                    RecyclerView recyclerView22 = ox5Var.I;
                    WeakHashMap weakHashMap22 = lmc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                p54 p54Var = ((tg8) this.b).I0;
                if (p54Var instanceof vqb) {
                    ((vqb) p54Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (gl.o2(true)) {
                        if (r11.a) {
                            ae4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            ot7.n(bgc.t0).Y();
                        } catch (Exception e2) {
                            ae4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (r11.a) {
                            ae4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                t56 t56Var = (t56) this.b;
                t56Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = t56Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((cn7) this.b).a) {
                    obj = ((cn7) this.b).f;
                    ((cn7) this.b).f = cn7.k;
                }
                ((cn7) this.b).i(obj);
                return;
            case 24:
                ((vd6) this.b).b();
                return;
            case 25:
                lj6 lj6Var = (lj6) this.b;
                if (lj6Var.h == this) {
                    lj6Var.n();
                    gl.e3(lj6Var.h, 1000L);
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
                    zsc zscVar = m8f.a;
                    if (zscVar != null && read > 0) {
                        try {
                            zscVar.o(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            ae4.g(th, true);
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
                                ae4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new i1d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                gl.d3(new Runnable() { // from class: er6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) mv3.this.b;
                                        nr7.f(mediaController3.i1).k(nr7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
                                    }
                                });
                                return;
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
                            } catch (Exception e4) {
                                e = e4;
                                z = true;
                                ae4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new i1d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                gl.d3(new Runnable() { // from class: er6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) mv3.this.b;
                                        nr7.f(mediaController3.i1).k(nr7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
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
                    mediaController.O1.c(new i1d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                    mediaController.N1.c(mediaController.P1);
                    gl.d3(new Runnable() { // from class: er6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) mv3.this.b;
                            nr7.f(mediaController3.i1).k(nr7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt22));
                        }
                    });
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                fy6 fy6Var = (fy6) this.b;
                fy6Var.i(true);
                fy6Var.V.requestLayout();
                fy6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new tp(fy6Var, b));
                return;
            default:
                fy6 fy6Var2 = ((dy6) this.b).b;
                if (fy6Var2.d0 != null) {
                    fy6Var2.d0 = null;
                    if (fy6Var2.t0) {
                        fy6Var2.q(fy6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ mv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
