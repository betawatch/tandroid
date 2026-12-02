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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        qs6 qs6Var = (qs6) this.b;
        t87 t87Var = qs6Var.a;
        pkc pkcVar = qs6Var.b;
        if (t87Var == null || pkcVar == null) {
            return;
        }
        String str2 = pkcVar.o;
        long j2 = pkcVar.p;
        long j3 = pkcVar.a;
        long j4 = pkcVar.c;
        long j5 = pkcVar.b;
        int i5 = pkcVar.k;
        int i6 = pkcVar.l;
        int i7 = pkcVar.g;
        int i8 = pkcVar.h;
        int i9 = pkcVar.i;
        int i10 = pkcVar.n;
        int i11 = pkcVar.m;
        int i12 = pkcVar.j;
        boolean z = uh3.B(t87.B0(t87Var.k)) || pkcVar.U;
        File file2 = new File(t87Var.k.attachPath);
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
            ve4.b(sb.toString());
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
                long j6 = pkcVar.v;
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
        if (!pkcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && pkcVar.H == null && pkcVar.G == null && pkcVar.B == null && pkcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !pkcVar.s && j3 == -1 && pkcVar.a0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        x70 x70Var = new x70(y, pkcVar, file3, qs6Var);
        pkcVar.W = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, x70Var, pkcVar);
        of.soundInfos.addAll(pkcVar.a0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = pkcVar.V;
        if (!z3) {
            synchronized (y.b) {
                z3 = pkcVar.V;
            }
        }
        if (d21.a) {
            ve4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        pkc pkcVar2 = qs6Var.b;
        boolean z6 = pkcVar2.W;
        if (z6) {
            pkcVar2.W = false;
        }
        ol.d3(new nr6(y, z5, true, qs6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
        pd9 pd9Var;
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
                    ((w22) ((sfd) mw3Var).a).v(gw3Var);
                } else {
                    ol.F3(gw3Var);
                }
                ol.r(fw3Var);
                ol.e3(fw3Var, 100L);
                return;
            case 1:
                qk4 qk4Var = (qk4) ((i8) this.b).d;
                if (!qk4Var.a || ((ArrayList) qk4Var.c).isEmpty() || ((AnimatorSet) qk4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) qk4Var.d).start();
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
                            ve4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (d21.a) {
                        ve4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                aj4 aj4Var = (aj4) this.b;
                if (aj4Var.Q) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + aj4Var.r0;
                    aj4Var.r0 = f2;
                    aj4Var.setAnimationIdicatorProgress(aj4Var.k0.getInterpolation(f2));
                    float f3 = aj4Var.r0;
                    if (f3 > 1.0f) {
                        aj4Var.r0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        ol.d3(aj4Var.x0);
                        return;
                    }
                    aj4Var.Q = false;
                    aj4Var.setEnabled(true);
                    vi4 vi4Var = aj4Var.K;
                    if (vi4Var != null) {
                        vi4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                uj4 uj4Var = (uj4) this.b;
                if (uj4Var.N) {
                    uj4Var.f.clear();
                    uj4Var.n.clear();
                    uj4Var.r.clear();
                    lc9 lc9Var = uj4Var.d;
                    if (lc9Var != null) {
                        lc9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                uk4 uk4Var = (uk4) this.b;
                Context n = uk4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                uk4Var.D0.d(1);
                kk0 kk0Var = uk4Var.D0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                sn7 sn7Var = kk0Var.y;
                if (sn7Var == null) {
                    sn7Var = new sn7();
                    kk0Var.y = sn7Var;
                }
                kk0.f(sn7Var, string);
                return;
            case 7:
                cp4 cp4Var = (cp4) this.b;
                cp4Var.k();
                cp4Var.j();
                cp4Var.f.setAlpha(1.0f);
                return;
            case 8:
                zr4 zr4Var = (zr4) this.b;
                if (zr4Var.Z != null) {
                    zr4Var.j();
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
                ((ct4) this.b).A(true);
                return;
            case 11:
                eu4 eu4Var = (eu4) this.b;
                if (eu4Var.G.get()) {
                    eu4Var.invalidate();
                    eu4Var.I.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                m75 m75Var = (m75) this.b;
                if (m75Var.d && m75Var.e && m75Var.k != null) {
                    if (SystemClock.elapsedRealtime() - m75Var.l >= 30000) {
                        m75Var.f("heartbeat timed out");
                        return;
                    }
                    m75Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - m75Var.l) + " ms ago");
                    m75Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    ol.e3(this, 15000L);
                    return;
                }
                return;
            case 13:
                ed5 ed5Var = ((pa5) this.b).b;
                ed5Var.s1.setAnimation(ed5Var.z2);
                ed5Var.B2 = false;
                return;
            case 14:
                ue5 ue5Var = (ue5) this.b;
                if (ue5Var.w) {
                    ue5Var.i(false);
                    ol.e3(this, 250L);
                    return;
                }
                return;
            case 15:
                za5 za5Var = (za5) this.b;
                if (!za5Var.b || za5Var.R0.p2 != null) {
                    ol.e3(za5Var.i0, 3000L);
                    return;
                } else {
                    za5Var.h0 = false;
                    za5Var.setUiVisible(false);
                    return;
                }
            case 16:
                tv5 tv5Var = (tv5) this.b;
                try {
                    int w0 = xtb.w0(null, xtb.d6, false);
                    sv5 sv5Var = tv5Var.J;
                    if (sv5Var == null || tv5Var.fragmentView == null || tv5Var.P == w0) {
                        return;
                    }
                    tv5Var.P = w0;
                    sv5Var.postRunnable(new en3((Object) sv5Var, w0, (byte) 17));
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 17:
                if (((sv5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    sv5 sv5Var2 = (sv5) this.b;
                    if (sv5Var2.e.equals(sv5Var2.b.eglGetCurrentContext())) {
                        sv5 sv5Var3 = (sv5) this.b;
                        break;
                    }
                    sv5 sv5Var4 = (sv5) this.b;
                    EGL10 egl10 = sv5Var4.b;
                    EGLDisplay eGLDisplay = sv5Var4.c;
                    EGLSurface eGLSurface = sv5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, sv5Var4.e)) {
                        if (d21.a) {
                            z00.w(((sv5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((sv5) this.b).s, 16L);
                    Intro.setPage(((sv5) this.b).y.I);
                    Intro.setDate((currentTimeMillis - r6.K) / 1000.0f);
                    Intro.onDrawFrame(min);
                    sv5 sv5Var5 = (sv5) this.b;
                    sv5Var5.b.eglSwapBuffers(sv5Var5.c, sv5Var5.f);
                    sv5 sv5Var6 = (sv5) this.b;
                    sv5Var6.s = currentTimeMillis;
                    if (sv5Var6.r == 0.0f) {
                        for (float f4 : ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates()) {
                            if (f4 > f) {
                                f = f4;
                            }
                        }
                        ((sv5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    sv5 sv5Var7 = (sv5) this.b;
                    sv5Var7.postRunnable(sv5Var7.x, Math.max(((long) (1000.0f / sv5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                ww5 ww5Var = (ww5) this.b;
                xw5 xw5Var = ww5Var.E;
                jw5 jw5Var = xw5Var.L1;
                if (jw5Var != null && jw5Var.getAdapter() != null) {
                    xw5Var.L1.getClass();
                    int S = RecyclerView.S(ww5Var);
                    if (S >= 0) {
                        xw5Var.J1.t(xw5Var.L1.U(ww5Var), S);
                    }
                }
                ol.d3(this);
                return;
            case 19:
                iy5 iy5Var = (iy5) this.b;
                fy5 fy5Var = iy5Var.y;
                if (iy5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = iy5Var.S;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    ad9 layoutManager = iy5Var.I.getLayoutManager();
                    Rect rect = iy5Var.R;
                    if (rect == null) {
                        rect = new Rect();
                        iy5Var.R = rect;
                    }
                    layoutManager.c(iy5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (iy5Var.s + iy5Var.n);
                        int paddingLeft = (i3 - iy5Var.R.left) - iy5Var.I.getPaddingLeft();
                        float f5 = iy5Var.n;
                        if (f5 >= 0.0f || paddingLeft >= 0) {
                            if (f5 > 0.0f) {
                                i = ((iy5Var.c.a.getWidth() + i3) + iy5Var.R.right) - (iy5Var.I.getWidth() - iy5Var.I.getPaddingRight());
                                break;
                            }
                        } else {
                            i = paddingLeft;
                        }
                        if (layoutManager.e()) {
                            int i4 = (int) (iy5Var.w + iy5Var.r);
                            i2 = (i4 - iy5Var.R.top) - iy5Var.I.getPaddingTop();
                            float f6 = iy5Var.r;
                            if (f6 >= 0.0f || i2 >= 0) {
                                if (f6 > 0.0f && (height = ((iy5Var.c.a.getHeight() + i4) + iy5Var.R.bottom) - (iy5Var.I.getHeight() - iy5Var.I.getPaddingBottom())) > 0) {
                                    i2 = height;
                                }
                            }
                            if (i != 0) {
                                int width = iy5Var.c.a.getWidth();
                                iy5Var.I.getWidth();
                                i = fy5Var.j(width, i, j2);
                            }
                            if (i2 != 0) {
                                int height2 = iy5Var.c.a.getHeight();
                                iy5Var.I.getHeight();
                                i2 = fy5Var.j(height2, i2, j2);
                            }
                            if (i != 0 && i2 == 0) {
                                iy5Var.S = Long.MIN_VALUE;
                                return;
                            }
                            if (iy5Var.S == Long.MIN_VALUE) {
                                iy5Var.S = currentTimeMillis3;
                            }
                            iy5Var.I.scrollBy(i, i2);
                            pd9Var = iy5Var.c;
                            if (pd9Var != null) {
                                iy5Var.p(pd9Var);
                            }
                            iy5Var.I.removeCallbacks(iy5Var.J);
                            RecyclerView recyclerView = iy5Var.I;
                            WeakHashMap weakHashMap = knc.a;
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
                        if (iy5Var.S == Long.MIN_VALUE) {
                        }
                        iy5Var.I.scrollBy(i, i2);
                        pd9Var = iy5Var.c;
                        if (pd9Var != null) {
                        }
                        iy5Var.I.removeCallbacks(iy5Var.J);
                        RecyclerView recyclerView2 = iy5Var.I;
                        WeakHashMap weakHashMap2 = knc.a;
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
                    if (iy5Var.S == Long.MIN_VALUE) {
                    }
                    iy5Var.I.scrollBy(i, i2);
                    pd9Var = iy5Var.c;
                    if (pd9Var != null) {
                    }
                    iy5Var.I.removeCallbacks(iy5Var.J);
                    RecyclerView recyclerView22 = iy5Var.I;
                    WeakHashMap weakHashMap22 = knc.a;
                    recyclerView22.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                j64 j64Var = ((kh8) this.b).M0;
                if (j64Var instanceof qrb) {
                    ((qrb) j64Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                if (launchActivity2.Z0 == this) {
                    if (ol.o2(true)) {
                        if (d21.a) {
                            ve4.b("lock app");
                        }
                        launchActivity = launchActivity2;
                        launchActivity.K0(true, false, -1, -1, null);
                        try {
                            fu7.n(ygc.t0).Y();
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                        }
                    } else {
                        launchActivity = launchActivity2;
                        if (d21.a) {
                            ve4.b("didn't pass lock check");
                        }
                    }
                    launchActivity.Z0 = null;
                    return;
                }
                return;
            case 22:
                n66 n66Var = (n66) this.b;
                n66Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = n66Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((sn7) this.b).a) {
                    obj = ((sn7) this.b).f;
                    ((sn7) this.b).f = sn7.k;
                }
                ((sn7) this.b).i(obj);
                return;
            case 24:
                ((pe6) this.b).b();
                return;
            case 25:
                fk6 fk6Var = (fk6) this.b;
                if (fk6Var.h == this) {
                    fk6Var.n();
                    ol.e3(fk6Var.h, 1000L);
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
                    wtc wtcVar = n9f.a;
                    if (wtcVar != null && read > 0) {
                        try {
                            wtcVar.n(byteBuffer, read, c, 1);
                        } catch (Throwable th) {
                            ve4.g(th, true);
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
                                ve4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new i2d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                ol.d3(new Runnable() { // from class: xr6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) fw3.this.b;
                                        es7.f(mediaController3.i1).k(es7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt));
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
                                ve4.g(e, z);
                                byteBuffer.position(0);
                                final double sqrt2 = Math.sqrt((d / read) / 2.0d);
                                mediaController.O1.c(new i2d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                                mediaController.N1.c(mediaController.P1);
                                ol.d3(new Runnable() { // from class: xr6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MediaController mediaController3 = (MediaController) fw3.this.b;
                                        es7.f(mediaController3.i1).k(es7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt2));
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
                    mediaController.O1.c(new i2d(this, byteBuffer, read != byteBuffer.capacity(), (byte) 1));
                    mediaController.N1.c(mediaController.P1);
                    ol.d3(new Runnable() { // from class: xr6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaController mediaController3 = (MediaController) fw3.this.b;
                            es7.f(mediaController3.i1).k(es7.k2, Integer.valueOf(mediaController3.h1), Double.valueOf(sqrt22));
                        }
                    });
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                yy6 yy6Var = (yy6) this.b;
                yy6Var.i(true);
                yy6Var.V.requestLayout();
                yy6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new gq(yy6Var, b));
                return;
            default:
                yy6 yy6Var2 = ((wy6) this.b).b;
                if (yy6Var2.d0 != null) {
                    yy6Var2.d0 = null;
                    if (yy6Var2.t0) {
                        yy6Var2.q(yy6Var2.u0);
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
