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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qw3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ qw3() {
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
        mu6 mu6Var = (mu6) this.b;
        pa7 pa7Var = mu6Var.a;
        gnc gncVar = mu6Var.b;
        if (pa7Var == null || gncVar == null) {
            return;
        }
        String str2 = gncVar.o;
        long j2 = gncVar.p;
        long j3 = gncVar.a;
        long j4 = gncVar.c;
        long j5 = gncVar.b;
        int i5 = gncVar.k;
        int i6 = gncVar.l;
        int i7 = gncVar.g;
        int i8 = gncVar.h;
        int i9 = gncVar.i;
        int i10 = gncVar.n;
        int i11 = gncVar.m;
        int i12 = gncVar.j;
        boolean z2 = gi3.B(pa7.B0(pa7Var.k)) || gncVar.U;
        File file2 = new File(pa7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (o21.a) {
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
            mf4.b(sb.toString());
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
                long j6 = gncVar.v;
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
        if (!gncVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z3 = (j4 == -1 && gncVar.H == null && gncVar.G == null && gncVar.B == null && gncVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !gncVar.s && j3 == -1 && gncVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        i80 i80Var = new i80(z, gncVar, file3, mu6Var);
        gncVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z2, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z3, j, i80Var, gncVar);
        of.soundInfos.addAll(gncVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z4 = gncVar.V;
        if (!z4) {
            synchronized (z.b) {
                z4 = gncVar.V;
            }
        }
        if (o21.a) {
            mf4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z5 = z4;
        long length = file3.length();
        boolean z6 = convertVideo || z5;
        gnc gncVar2 = mu6Var.b;
        boolean z7 = gncVar2.W;
        if (z7) {
            gncVar2.W = false;
        }
        bm.f3(new jt6(z, z6, true, mu6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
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
        ig9 ig9Var;
        LaunchActivity launchActivity;
        Object obj;
        ByteBuffer allocateDirect;
        double d;
        byte b = 4;
        float f = 0.0f;
        switch (this.a) {
            case 0:
                xw3 xw3Var = (xw3) this.b;
                qw3 qw3Var = xw3Var.P;
                rw3 rw3Var = xw3Var.a;
                if (xw3Var.E || rw3Var == null || !xw3Var.N || xw3Var.w || bm.D || bm.E || !bm.R1()) {
                    return;
                }
                rw3Var.requestFocus();
                ww3 ww3Var = xw3Var.Q;
                if (ww3Var != null) {
                    ((f32) ((oo6) ww3Var).a).w(rw3Var);
                } else {
                    bm.H3(rw3Var);
                }
                bm.r(qw3Var);
                bm.g3(qw3Var, 100L);
                return;
            case 1:
                hl4 hl4Var = (hl4) ((k8) this.b).d;
                if (!hl4Var.a || ((ArrayList) hl4Var.c).isEmpty() || ((AnimatorSet) hl4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) hl4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                a54 a54Var = (a54) this.b;
                if (a54Var.C0.s == null) {
                    a54Var.Y1 = false;
                    a54Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            mf4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (o21.a) {
                        mf4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                rj4 rj4Var = (rj4) this.b;
                if (rj4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + rj4Var.r0;
                    rj4Var.r0 = f2;
                    rj4Var.setAnimationIdicatorProgress(rj4Var.k0.getInterpolation(f2));
                    float f3 = rj4Var.r0;
                    if (f3 > 1.0f) {
                        rj4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        bm.f3(rj4Var.x0);
                        return;
                    }
                    rj4Var.Q = false;
                    rj4Var.setEnabled(true);
                    mj4 mj4Var = rj4Var.K;
                    if (mj4Var != null) {
                        mj4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                kk4 kk4Var = (kk4) this.b;
                if (kk4Var.N) {
                    kk4Var.f.clear();
                    kk4Var.n.clear();
                    kk4Var.r.clear();
                    gf9 gf9Var = kk4Var.d;
                    if (gf9Var != null) {
                        gf9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                kl4 kl4Var = (kl4) this.b;
                Context n = kl4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                kl4Var.D0.d(1);
                vk0 vk0Var = kl4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                qp7 qp7Var = vk0Var.y;
                if (qp7Var == null) {
                    qp7Var = new qp7();
                    vk0Var.y = qp7Var;
                }
                vk0.f(qp7Var, string);
                return;
            case 7:
                tp4 tp4Var = (tp4) this.b;
                tp4Var.k();
                tp4Var.j();
                tp4Var.f.setAlpha(1.0f);
                return;
            case 8:
                qs4 qs4Var = (qs4) this.b;
                if (qs4Var.Z != null) {
                    qs4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                bm.g3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((ut4) this.b).A(true);
                return;
            case 11:
                wu4 wu4Var = (wu4) this.b;
                if (wu4Var.G.get()) {
                    wu4Var.invalidate();
                    wu4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                g95 g95Var = (g95) this.b;
                if (g95Var.d && g95Var.e && g95Var.k != null) {
                    if (SystemClock.elapsedRealtime() - g95Var.l >= 30000) {
                        g95Var.f("heartbeat timed out");
                        return;
                    }
                    g95Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - g95Var.l) + " ms ago");
                    g95Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    bm.g3(this, 15000L);
                    return;
                }
                return;
            case 13:
                xe5 xe5Var = ((jc5) this.b).b;
                xe5Var.s1.setAnimation(xe5Var.z2);
                xe5Var.B2 = false;
                return;
            case 14:
                mg5 mg5Var = (mg5) this.b;
                if (mg5Var.w) {
                    mg5Var.i(false);
                    bm.g3(this, 250L);
                    return;
                }
                return;
            case 15:
                tc5 tc5Var = (tc5) this.b;
                if (!tc5Var.b || tc5Var.R0.p2 != null) {
                    bm.g3(tc5Var.i0, 3000L);
                    return;
                } else {
                    tc5Var.h0 = false;
                    tc5Var.setUiVisible(false);
                    return;
                }
            case 16:
                mx5 mx5Var = (mx5) this.b;
                try {
                    int x0 = nwb.x0(null, nwb.d6, false);
                    lx5 lx5Var = mx5Var.J;
                    if (lx5Var == null || mx5Var.fragmentView == null || mx5Var.P == x0) {
                        return;
                    }
                    mx5Var.P = x0;
                    lx5Var.postRunnable(new v23((Object) lx5Var, x0, (byte) 18));
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 17:
                if (((lx5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    lx5 lx5Var2 = (lx5) this.b;
                    if (lx5Var2.e.equals(lx5Var2.b.eglGetCurrentContext())) {
                        lx5 lx5Var3 = (lx5) this.b;
                        break;
                    }
                    lx5 lx5Var4 = (lx5) this.b;
                    EGL10 egl10 = lx5Var4.b;
                    EGLDisplay eGLDisplay = lx5Var4.c;
                    EGLSurface eGLSurface = lx5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, lx5Var4.e)) {
                        if (o21.a) {
                            k10.w(((lx5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((lx5) this.b).s, 16L);
                    Intro.setPage(((lx5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    lx5 lx5Var5 = (lx5) this.b;
                    lx5Var5.b.eglSwapBuffers(lx5Var5.c, lx5Var5.f);
                    lx5 lx5Var6 = (lx5) this.b;
                    lx5Var6.s = currentTimeMillis;
                    if (lx5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((lx5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    lx5 lx5Var7 = (lx5) this.b;
                    lx5Var7.postRunnable(lx5Var7.x, Math.max(((long) (1000.0f / lx5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                oy5 oy5Var = (oy5) this.b;
                py5 py5Var = oy5Var.E;
                cy5 cy5Var = py5Var.L1;
                if (cy5Var != null && cy5Var.getAdapter() != null) {
                    py5Var.L1.getClass();
                    int S = RecyclerView.S(oy5Var);
                    if (S >= 0) {
                        py5Var.J1.t(py5Var.L1.U(oy5Var), S);
                    }
                }
                bm.f3(this);
                return;
            case 19:
                c06 c06Var = (c06) this.b;
                zz5 zz5Var = c06Var.y;
                if (c06Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = c06Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    tf9 layoutManager = c06Var.I.getLayoutManager();
                    Rect rect = c06Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        c06Var.R = rect;
                    }
                    layoutManager.c(c06Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (c06Var.s + c06Var.n);
                        int paddingLeft = (i3 - c06Var.R.left) - c06Var.I.getPaddingLeft();
                        float f5 = c06Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((c06Var.c.a.getWidth() + i3) + c06Var.R.right) - (c06Var.I.getWidth() - c06Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (c06Var.w + c06Var.r);
                            int paddingTop = (i4 - c06Var.R.top) - c06Var.I.getPaddingTop();
                            float f6 = c06Var.r;
                            if (f6 >= 0.0f || paddingTop >= 0) {
                                if (f6 > 0.0f) {
                                    i2 = ((c06Var.c.a.getHeight() + i4) + c06Var.R.bottom) - (c06Var.I.getHeight() - c06Var.I.getPaddingBottom());
                                    break;
                                }
                            } else {
                                i2 = paddingTop;
                            }
                            if (i != 0) {
                                int width = c06Var.c.a.getWidth();
                                c06Var.I.getWidth();
                                i = zz5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height = c06Var.c.a.getHeight();
                                c06Var.I.getHeight();
                                i2 = zz5Var.j(height, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                c06Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (c06Var.S == Long.MIN_VALUE) {
                                c06Var.S = currentTimeMillis3;
                            }
                            c06Var.I.scrollBy(i, i2);
                            ig9Var = c06Var.c;
                            if (ig9Var != null) {
                                c06Var.p(ig9Var);
                            }
                            c06Var.I.removeCallbacks(c06Var.J);
                            RecyclerView recyclerView = c06Var.I;
                            WeakHashMap weakHashMap = aqc.a;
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
                        if (c06Var.S == Long.MIN_VALUE) {
                        }
                        c06Var.I.scrollBy(i, i2);
                        ig9Var = c06Var.c;
                        if (ig9Var != null) {
                        }
                        c06Var.I.removeCallbacks(c06Var.J);
                        RecyclerView recyclerView2 = c06Var.I;
                        WeakHashMap weakHashMap2 = aqc.a;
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
                    if (c06Var.S == Long.MIN_VALUE) {
                    }
                    c06Var.I.scrollBy(i, i2);
                    ig9Var = c06Var.c;
                    if (ig9Var != null) {
                    }
                    c06Var.I.removeCallbacks(c06Var.J);
                    RecyclerView recyclerView22 = c06Var.I;
                    WeakHashMap weakHashMap22 = aqc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                r64 r64Var = ((ek8) this.b).s0;
                if (r64Var instanceof gub) {
                    ((gub) r64Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            mf4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            cx7.n(njc.t0).Y();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (o21.a) {
                            mf4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                j86 j86Var = (j86) this.b;
                j86Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = j86Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((qp7) this.b).a) {
                    obj = ((qp7) this.b).f;
                    ((qp7) this.b).f = qp7.k;
                }
                ((qp7) this.b).i(obj);
                return;
            case 24:
                ((kg6) this.b).b();
                return;
            case 25:
                bm6 bm6Var = (bm6) this.b;
                if (bm6Var.h == this) {
                    bm6Var.n();
                    bm.g3(bm6Var.h, 1000L);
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
                    mwc mwcVar = gcf.a;
                    if (mwcVar != null && read > 0) {
                        try {
                            mwcVar.n(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            mf4.g(th, true);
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
                                mf4.g(e, true);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.b(new bg7((Object) this, (Object) byteBuffer, read != byteBuffer.capacity(), (byte) 29));
                                mediaController.N1.b(mediaController.P1);
                                bm.f3(new Runnable() { // from class: tt6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) qw3.this.b;
                                        dv7.f(mediaController3.i1).k(dv7.m2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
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
                    mediaController.O1.b(new bg7((Object) this, (Object) byteBuffer, read != byteBuffer.capacity(), (byte) 29));
                    mediaController.N1.b(mediaController.P1);
                    bm.f3(new Runnable() { // from class: tt6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) qw3.this.b;
                            dv7.f(mediaController3.i1).k(dv7.m2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
                        }
                    });
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                u07 u07Var = (u07) this.b;
                u07Var.i(true);
                u07Var.V.requestLayout();
                u07Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new tq(u07Var, b));
                return;
            default:
                u07 u07Var2 = ((s07) this.b).b;
                if (u07Var2.d0 != null) {
                    u07Var2.d0 = null;
                    if (u07Var2.t0) {
                        u07Var2.q(u07Var2.u0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ qw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
