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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fw3 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ fw3() {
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
        MediaController y = MediaController.y();
        ps6 ps6Var = (ps6) this.b;
        s87 s87Var = ps6Var.a;
        okc okcVar = ps6Var.b;
        if (s87Var == null || okcVar == null) {
            return;
        }
        String str2 = okcVar.o;
        long j2 = okcVar.p;
        long j3 = okcVar.a;
        long j4 = okcVar.c;
        long j5 = okcVar.b;
        int i5 = okcVar.k;
        int i6 = okcVar.l;
        int i7 = okcVar.g;
        int i8 = okcVar.h;
        int i9 = okcVar.i;
        int i10 = okcVar.n;
        int i11 = okcVar.m;
        int i12 = okcVar.j;
        boolean z = uh3.B(s87.B0(s87Var.k)) || okcVar.U;
        File file2 = new File(s87Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (d21.a) {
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
            ue4.b(sb.toString());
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
                long j6 = okcVar.v;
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
        if (!okcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && okcVar.H == null && okcVar.G == null && okcVar.B == null && okcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !okcVar.s && j3 == -1 && okcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        x70 x70Var = new x70(y, okcVar, file3, ps6Var);
        okcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, x70Var, okcVar);
        of.soundInfos.addAll(okcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = okcVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = okcVar.V;
            }
        }
        if (d21.a) {
            ue4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        okc okcVar2 = ps6Var.b;
        boolean z6 = okcVar2.W;
        if (z6) {
            okcVar2.W = false;
        }
        ol.d3(new mr6(y, z5, true, ps6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
        od9 od9Var;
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
                nw3 nw3Var = (nw3) this.b;
                fw3 fw3Var = nw3Var.P;
                gw3 gw3Var = nw3Var.a;
                if (nw3Var.E || gw3Var == null || !nw3Var.N || nw3Var.w || ol.D || ol.E || !ol.P1()) {
                    return;
                }
                gw3Var.requestFocus();
                mw3 mw3Var = nw3Var.Q;
                if (mw3Var != null) {
                    ((w22) ((rfd) mw3Var).a).v(gw3Var);
                } else {
                    ol.F3(gw3Var);
                }
                ol.r(fw3Var);
                ol.e3(fw3Var, 100L);
                return;
            case 1:
                pk4 pk4Var = (pk4) ((i8) this.b).d;
                if (!pk4Var.a || ((ArrayList) pk4Var.c).isEmpty() || ((AnimatorSet) pk4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) pk4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                r44 r44Var = (r44) this.b;
                if (r44Var.C0.s == null) {
                    r44Var.Y1 = false;
                    r44Var.Z();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (ol.o2(true)) {
                        if (d21.a) {
                            ue4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (d21.a) {
                        ue4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                zi4 zi4Var = (zi4) this.b;
                if (zi4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + zi4Var.r0;
                    zi4Var.r0 = f2;
                    zi4Var.setAnimationIdicatorProgress(zi4Var.k0.getInterpolation(f2));
                    float f3 = zi4Var.r0;
                    if (f3 > 1.0f) {
                        zi4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        ol.d3(zi4Var.x0);
                        return;
                    }
                    zi4Var.Q = false;
                    zi4Var.setEnabled(true);
                    ui4 ui4Var = zi4Var.K;
                    if (ui4Var != null) {
                        ui4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                tj4 tj4Var = (tj4) this.b;
                if (tj4Var.N) {
                    tj4Var.f.clear();
                    tj4Var.n.clear();
                    tj4Var.r.clear();
                    kc9 kc9Var = tj4Var.d;
                    if (kc9Var != null) {
                        kc9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                tk4 tk4Var = (tk4) this.b;
                Context n = tk4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                tk4Var.D0.d(1);
                kk0 kk0Var = tk4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                rn7 rn7Var = kk0Var.y;
                if (rn7Var == null) {
                    rn7Var = new rn7();
                    kk0Var.y = rn7Var;
                }
                kk0.f(rn7Var, string);
                return;
            case 7:
                bp4 bp4Var = (bp4) this.b;
                bp4Var.k();
                bp4Var.j();
                bp4Var.f.setAlpha(1.0f);
                return;
            case 8:
                yr4 yr4Var = (yr4) this.b;
                if (yr4Var.Z != null) {
                    yr4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.f();
                ol.e3(fragmentContextView.t0, 1000L);
                return;
            case 10:
                ((bt4) this.b).A(true);
                return;
            case 11:
                du4 du4Var = (du4) this.b;
                if (du4Var.G.get()) {
                    du4Var.invalidate();
                    du4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                l75 l75Var = (l75) this.b;
                if (l75Var.d && l75Var.e && l75Var.k != null) {
                    if (SystemClock.elapsedRealtime() - l75Var.l >= 30000) {
                        l75Var.f("heartbeat timed out");
                        return;
                    }
                    l75Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - l75Var.l) + " ms ago");
                    l75Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    ol.e3(this, 15000L);
                    return;
                }
                return;
            case 13:
                dd5 dd5Var = ((oa5) this.b).b;
                dd5Var.s1.setAnimation(dd5Var.z2);
                dd5Var.B2 = false;
                return;
            case 14:
                te5 te5Var = (te5) this.b;
                if (te5Var.w) {
                    te5Var.i(false);
                    ol.e3(this, 250L);
                    return;
                }
                return;
            case 15:
                ya5 ya5Var = (ya5) this.b;
                if (!ya5Var.b || ya5Var.R0.p2 != null) {
                    ol.e3(ya5Var.i0, 3000L);
                    return;
                } else {
                    ya5Var.h0 = false;
                    ya5Var.setUiVisible(false);
                    return;
                }
            case 16:
                sv5 sv5Var = (sv5) this.b;
                try {
                    int w0 = wtb.w0(null, wtb.d6, false);
                    rv5 rv5Var = sv5Var.J;
                    if (rv5Var == null || sv5Var.fragmentView == null || sv5Var.P == w0) {
                        return;
                    }
                    sv5Var.P = w0;
                    rv5Var.postRunnable(new en3((Object) rv5Var, w0, (byte) 17));
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 17:
                if (((rv5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    rv5 rv5Var2 = (rv5) this.b;
                    if (rv5Var2.e.equals(rv5Var2.b.eglGetCurrentContext())) {
                        rv5 rv5Var3 = (rv5) this.b;
                        break;
                    }
                    rv5 rv5Var4 = (rv5) this.b;
                    EGL10 egl10 = rv5Var4.b;
                    EGLDisplay eGLDisplay = rv5Var4.c;
                    EGLSurface eGLSurface = rv5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, rv5Var4.e)) {
                        if (d21.a) {
                            z00.w(((rv5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((rv5) this.b).s, 16L);
                    Intro.setPage(((rv5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    rv5 rv5Var5 = (rv5) this.b;
                    rv5Var5.b.eglSwapBuffers(rv5Var5.c, rv5Var5.f);
                    rv5 rv5Var6 = (rv5) this.b;
                    rv5Var6.s = currentTimeMillis;
                    if (rv5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((rv5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    rv5 rv5Var7 = (rv5) this.b;
                    rv5Var7.postRunnable(rv5Var7.x, Math.max(((long) (1000.0f / rv5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                vw5 vw5Var = (vw5) this.b;
                ww5 ww5Var = vw5Var.E;
                iw5 iw5Var = ww5Var.L1;
                if (iw5Var != null && iw5Var.getAdapter() != null) {
                    ww5Var.L1.getClass();
                    int S = RecyclerView.S(vw5Var);
                    if (S >= 0) {
                        ww5Var.J1.t(ww5Var.L1.U(vw5Var), S);
                    }
                }
                ol.d3(this);
                return;
            case 19:
                hy5 hy5Var = (hy5) this.b;
                ey5 ey5Var = hy5Var.y;
                if (hy5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = hy5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    zc9 layoutManager = hy5Var.I.getLayoutManager();
                    Rect rect = hy5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        hy5Var.R = rect;
                    }
                    layoutManager.c(hy5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (hy5Var.s + hy5Var.n);
                        int paddingLeft = (i3 - hy5Var.R.left) - hy5Var.I.getPaddingLeft();
                        float f5 = hy5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((hy5Var.c.a.getWidth() + i3) + hy5Var.R.right) - (hy5Var.I.getWidth() - hy5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (hy5Var.w + hy5Var.r);
                            i2 = (i4 - hy5Var.R.top) - hy5Var.I.getPaddingTop();
                            float f6 = hy5Var.r;
                            if (f6 >= 0.0f || i2 >= 0) {
                                if (f6 > 0.0f && (height = ((hy5Var.c.a.getHeight() + i4) + hy5Var.R.bottom) - (hy5Var.I.getHeight() - hy5Var.I.getPaddingBottom())) > 0) {
                                    i2 = height;
                                }
                            }
                            if (i != 0) {
                                int width = hy5Var.c.a.getWidth();
                                hy5Var.I.getWidth();
                                i = ey5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height2 = hy5Var.c.a.getHeight();
                                hy5Var.I.getHeight();
                                i2 = ey5Var.j(height2, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                hy5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (hy5Var.S == Long.MIN_VALUE) {
                                hy5Var.S = currentTimeMillis3;
                            }
                            hy5Var.I.scrollBy(i, i2);
                            od9Var = hy5Var.c;
                            if (od9Var != null) {
                                hy5Var.p(od9Var);
                            }
                            hy5Var.I.removeCallbacks(hy5Var.J);
                            RecyclerView recyclerView = hy5Var.I;
                            WeakHashMap weakHashMap = jnc.a;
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
                        if (hy5Var.S == Long.MIN_VALUE) {
                        }
                        hy5Var.I.scrollBy(i, i2);
                        od9Var = hy5Var.c;
                        if (od9Var != null) {
                        }
                        hy5Var.I.removeCallbacks(hy5Var.J);
                        RecyclerView recyclerView2 = hy5Var.I;
                        WeakHashMap weakHashMap2 = jnc.a;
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
                    if (hy5Var.S == Long.MIN_VALUE) {
                    }
                    hy5Var.I.scrollBy(i, i2);
                    od9Var = hy5Var.c;
                    if (od9Var != null) {
                    }
                    hy5Var.I.removeCallbacks(hy5Var.J);
                    RecyclerView recyclerView22 = hy5Var.I;
                    WeakHashMap weakHashMap22 = jnc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                j64 j64Var = ((jh8) this.b).M0;
                if (j64Var instanceof prb) {
                    ((prb) j64Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (ol.o2(true)) {
                        if (d21.a) {
                            ue4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            eu7.n(xgc.t0).Y();
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (d21.a) {
                            ue4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                m66 m66Var = (m66) this.b;
                m66Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = m66Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((rn7) this.b).a) {
                    obj = ((rn7) this.b).f;
                    ((rn7) this.b).f = rn7.k;
                }
                ((rn7) this.b).i(obj);
                return;
            case 24:
                ((oe6) this.b).b();
                return;
            case 25:
                ek6 ek6Var = (ek6) this.b;
                if (ek6Var.h == this) {
                    ek6Var.n();
                    ol.e3(ek6Var.h, 1000L);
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
                        mediaController2.F0(b2, mediaController2.E1, mediaController2.D1, mediaController2.F1);
                        return;
                    }
                    byteBuffer.limit(read);
                    char c = mediaController.B1;
                    vtc vtcVar = m9f.a;
                    if (vtcVar != null && read > 0) {
                        try {
                            vtcVar.n(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            ue4.g(th, true);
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
                                ue4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new h2d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                ol.d3(new Runnable() { // from class: wr6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) fw3.this.b;
                                        ds7.f(mediaController3.i1).k(ds7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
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
                                ue4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new h2d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                ol.d3(new Runnable() { // from class: wr6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) fw3.this.b;
                                        ds7.f(mediaController3.i1).k(ds7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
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
                    mediaController.O1.c(new h2d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                    mediaController.N1.c(mediaController.P1);
                    ol.d3(new Runnable() { // from class: wr6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) fw3.this.b;
                            ds7.f(mediaController3.i1).k(ds7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt22));
                        }
                    });
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                xy6 xy6Var = (xy6) this.b;
                xy6Var.i(true);
                xy6Var.V.requestLayout();
                xy6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new gq(xy6Var, b));
                return;
            default:
                xy6 xy6Var2 = ((vy6) this.b).b;
                if (xy6Var2.d0 != null) {
                    xy6Var2.d0 = null;
                    if (xy6Var2.t0) {
                        xy6Var2.q(xy6Var2.u0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ fw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
