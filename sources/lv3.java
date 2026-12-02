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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lv3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ lv3() {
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
        wr6 wr6Var = (wr6) this.b;
        z77 z77Var = wr6Var.a;
        vjc vjcVar = wr6Var.b;
        if (z77Var == null || vjcVar == null) {
            return;
        }
        String str2 = vjcVar.o;
        long j2 = vjcVar.p;
        long j3 = vjcVar.a;
        long j4 = vjcVar.c;
        long j5 = vjcVar.b;
        int i5 = vjcVar.k;
        int i6 = vjcVar.l;
        int i7 = vjcVar.g;
        int i8 = vjcVar.h;
        int i9 = vjcVar.i;
        int i10 = vjcVar.n;
        int i11 = vjcVar.m;
        int i12 = vjcVar.j;
        boolean z2 = bh3.B(z77.B0(z77Var.k)) || vjcVar.U;
        File file2 = new File(z77Var.k.attachPath);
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
            zd4.b(sb.toString());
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
                long j6 = vjcVar.v;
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
        if (!vjcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && vjcVar.H == null && vjcVar.G == null && vjcVar.B == null && vjcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !vjcVar.s && j3 == -1 && vjcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        k70 k70Var = new k70(z, vjcVar, file3, wr6Var);
        vjcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, k70Var, vjcVar);
        of.soundInfos.addAll(vjcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = vjcVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = vjcVar.V;
            }
        }
        if (r11.a) {
            zd4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        vjc vjcVar2 = wr6Var.b;
        boolean z7 = vjcVar2.W;
        if (z7) {
            vjcVar2.W = false;
        }
        gl.d3(new tq6(z, z6, true, wr6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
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
        zc9 zc9Var;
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
                tv3 tv3Var = (tv3) this.b;
                lv3 lv3Var = tv3Var.P;
                mv3 mv3Var = tv3Var.a;
                if (tv3Var.E || mv3Var == null || !tv3Var.N || tv3Var.w || gl.D || gl.E || !gl.P1()) {
                    return;
                }
                mv3Var.requestFocus();
                sv3 sv3Var = tv3Var.Q;
                if (sv3Var != null) {
                    ((j22) ((sed) sv3Var).a).w(mv3Var);
                } else {
                    gl.F3(mv3Var);
                }
                gl.r(lv3Var);
                gl.e3(lv3Var, 100L);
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
                w34 w34Var = (w34) this.b;
                if (w34Var.C0.s == null) {
                    w34Var.Y1 = false;
                    w34Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (gl.o2(true)) {
                        if (r11.a) {
                            zd4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (r11.a) {
                        zd4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                fi4 fi4Var = (fi4) this.b;
                if (fi4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + fi4Var.r0;
                    fi4Var.r0 = f2;
                    fi4Var.setAnimationIdicatorProgress(fi4Var.k0.getInterpolation(f2));
                    float f3 = fi4Var.r0;
                    if (f3 > 1.0f) {
                        fi4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        gl.d3(fi4Var.x0);
                        return;
                    }
                    fi4Var.Q = false;
                    fi4Var.setEnabled(true);
                    ai4 ai4Var = fi4Var.K;
                    if (ai4Var != null) {
                        ai4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                zi4 zi4Var = (zi4) this.b;
                if (zi4Var.N) {
                    zi4Var.f.clear();
                    zi4Var.n.clear();
                    zi4Var.r.clear();
                    tb9 tb9Var = zi4Var.d;
                    if (tb9Var != null) {
                        tb9Var.f();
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
                io4 io4Var = (io4) this.b;
                io4Var.k();
                io4Var.j();
                io4Var.f.setAlpha(1.0f);
                return;
            case 8:
                fr4 fr4Var = (fr4) this.b;
                if (fr4Var.Z != null) {
                    fr4Var.j();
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
                ((is4) this.b).A(true);
                return;
            case 11:
                kt4 kt4Var = (kt4) this.b;
                if (kt4Var.G.get()) {
                    kt4Var.invalidate();
                    kt4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                r65 r65Var = (r65) this.b;
                if (r65Var.d && r65Var.e && r65Var.k != null) {
                    if (SystemClock.elapsedRealtime() - r65Var.l >= 30000) {
                        r65Var.f("heartbeat timed out");
                        return;
                    }
                    r65Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - r65Var.l) + " ms ago");
                    r65Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    gl.e3(this, 15000L);
                    return;
                }
                return;
            case 13:
                jc5 jc5Var = ((u95) this.b).b;
                jc5Var.s1.setAnimation(jc5Var.z2);
                jc5Var.B2 = false;
                return;
            case 14:
                zd5 zd5Var = (zd5) this.b;
                if (zd5Var.w) {
                    zd5Var.i(false);
                    gl.e3(this, 250L);
                    return;
                }
                return;
            case 15:
                ea5 ea5Var = (ea5) this.b;
                if (!ea5Var.b || ea5Var.R0.p2 != null) {
                    gl.e3(ea5Var.i0, 3000L);
                    return;
                } else {
                    ea5Var.h0 = false;
                    ea5Var.setUiVisible(false);
                    return;
                }
            case 16:
                yu5 yu5Var = (yu5) this.b;
                try {
                    int w0 = etb.w0(null, etb.d6, false);
                    xu5 xu5Var = yu5Var.J;
                    if (xu5Var == null || yu5Var.fragmentView == null || yu5Var.P == w0) {
                        return;
                    }
                    yu5Var.P = w0;
                    xu5Var.postRunnable(new lm3((Object) xu5Var, w0, (byte) 16));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 17:
                if (((xu5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    xu5 xu5Var2 = (xu5) this.b;
                    if (xu5Var2.e.equals(xu5Var2.b.eglGetCurrentContext())) {
                        xu5 xu5Var3 = (xu5) this.b;
                        break;
                    }
                    xu5 xu5Var4 = (xu5) this.b;
                    EGL10 egl10 = xu5Var4.b;
                    EGLDisplay eGLDisplay = xu5Var4.c;
                    EGLSurface eGLSurface = xu5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, xu5Var4.e)) {
                        if (r11.a) {
                            m00.w(((xu5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((xu5) this.b).s, 16L);
                    Intro.setPage(((xu5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    xu5 xu5Var5 = (xu5) this.b;
                    xu5Var5.b.eglSwapBuffers(xu5Var5.c, xu5Var5.f);
                    xu5 xu5Var6 = (xu5) this.b;
                    xu5Var6.s = currentTimeMillis;
                    if (xu5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((xu5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    xu5 xu5Var7 = (xu5) this.b;
                    xu5Var7.postRunnable(xu5Var7.x, Math.max(((long) (1000.0f / xu5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                bw5 bw5Var = (bw5) this.b;
                cw5 cw5Var = bw5Var.E;
                ov5 ov5Var = cw5Var.L1;
                if (ov5Var != null && ov5Var.getAdapter() != null) {
                    cw5Var.L1.getClass();
                    int S = RecyclerView.S(bw5Var);
                    if (S >= 0) {
                        cw5Var.J1.t(cw5Var.L1.U(bw5Var), S);
                    }
                }
                gl.d3(this);
                return;
            case 19:
                nx5 nx5Var = (nx5) this.b;
                kx5 kx5Var = nx5Var.y;
                if (nx5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = nx5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    kc9 layoutManager = nx5Var.I.getLayoutManager();
                    Rect rect = nx5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        nx5Var.R = rect;
                    }
                    layoutManager.c(nx5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (nx5Var.s + nx5Var.n);
                        int paddingLeft = (i3 - nx5Var.R.left) - nx5Var.I.getPaddingLeft();
                        float f5 = nx5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((nx5Var.c.a.getWidth() + i3) + nx5Var.R.right) - (nx5Var.I.getWidth() - nx5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (nx5Var.w + nx5Var.r);
                            i2 = (i4 - nx5Var.R.top) - nx5Var.I.getPaddingTop();
                            float f6 = nx5Var.r;
                            if (f6 >= 0.0f || i2 >= 0) {
                                if (f6 > 0.0f && (height = ((nx5Var.c.a.getHeight() + i4) + nx5Var.R.bottom) - (nx5Var.I.getHeight() - nx5Var.I.getPaddingBottom())) > 0) {
                                    i2 = height;
                                }
                            }
                            if (i != 0) {
                                int width = nx5Var.c.a.getWidth();
                                nx5Var.I.getWidth();
                                i = kx5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height2 = nx5Var.c.a.getHeight();
                                nx5Var.I.getHeight();
                                i2 = kx5Var.j(height2, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                nx5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (nx5Var.S == Long.MIN_VALUE) {
                                nx5Var.S = currentTimeMillis3;
                            }
                            nx5Var.I.scrollBy(i, i2);
                            zc9Var = nx5Var.c;
                            if (zc9Var != null) {
                                nx5Var.p(zc9Var);
                            }
                            nx5Var.I.removeCallbacks(nx5Var.J);
                            RecyclerView recyclerView = nx5Var.I;
                            WeakHashMap weakHashMap = pmc.a;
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
                        if (nx5Var.S == Long.MIN_VALUE) {
                        }
                        nx5Var.I.scrollBy(i, i2);
                        zc9Var = nx5Var.c;
                        if (zc9Var != null) {
                        }
                        nx5Var.I.removeCallbacks(nx5Var.J);
                        RecyclerView recyclerView2 = nx5Var.I;
                        WeakHashMap weakHashMap2 = pmc.a;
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
                    if (nx5Var.S == Long.MIN_VALUE) {
                    }
                    nx5Var.I.scrollBy(i, i2);
                    zc9Var = nx5Var.c;
                    if (zc9Var != null) {
                    }
                    nx5Var.I.removeCallbacks(nx5Var.J);
                    RecyclerView recyclerView22 = nx5Var.I;
                    WeakHashMap weakHashMap22 = pmc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                o54 o54Var = ((ug8) this.b).I0;
                if (o54Var instanceof xqb) {
                    ((xqb) o54Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (gl.o2(true)) {
                        if (r11.a) {
                            zd4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            pt7.n(dgc.t0).Y();
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (r11.a) {
                            zd4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                s56 s56Var = (s56) this.b;
                s56Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = s56Var.h;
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
                ((ud6) this.b).b();
                return;
            case 25:
                kj6 kj6Var = (kj6) this.b;
                if (kj6Var.h == this) {
                    kj6Var.n();
                    gl.e3(kj6Var.h, 1000L);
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
                    btc btcVar = n8f.a;
                    if (btcVar != null && read > 0) {
                        try {
                            btcVar.o(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            zd4.g(th, true);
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
                                zd4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new j1d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                gl.d3(new Runnable() { // from class: dr6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) lv3.this.b;
                                        or7.f(mediaController3.i1).k(or7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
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
                                zd4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new j1d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                gl.d3(new Runnable() { // from class: dr6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) lv3.this.b;
                                        or7.f(mediaController3.i1).k(or7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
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
                    mediaController.O1.c(new j1d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                    mediaController.N1.c(mediaController.P1);
                    gl.d3(new Runnable() { // from class: dr6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) lv3.this.b;
                            or7.f(mediaController3.i1).k(or7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt22));
                        }
                    });
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                ey6 ey6Var = (ey6) this.b;
                ey6Var.i(true);
                ey6Var.V.requestLayout();
                ey6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new tp(ey6Var, b));
                return;
            default:
                ey6 ey6Var2 = ((cy6) this.b).b;
                if (ey6Var2.d0 != null) {
                    ey6Var2.d0 = null;
                    if (ey6Var2.t0) {
                        ey6Var2.q(ey6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ lv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
