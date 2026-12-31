// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.os.Trace;
import android.transition.TransitionManager;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tof implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        EditTextBoldCursor editTextBoldCursor;
        t3g t3gVar = (t3g) this.b;
        if (t3gVar.X && (editTextBoldCursor = t3gVar.h) != null && editTextBoldCursor.isAttachedToWindow() && t3gVar.h.hasWindowFocus()) {
            t3gVar.h.requestFocus();
            if (pm.J3(t3gVar.h)) {
                t3gVar.X = false;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0128, code lost:
    
        if ((r10 - r1.p) < (r12 ? 16 : 33)) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0344 A[Catch: all -> 0x035d, TRY_LEAVE, TryCatch #6 {all -> 0x035d, blocks: (B:101:0x033d, B:103:0x0344), top: B:100:0x033d }] */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0367  */
    /* JADX WARN: Type inference failed for: r8v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v32 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        View e;
        boolean z;
        t0g t0gVar;
        byte b = 8;
        t0g t0gVar2 = null;
        boolean z2 = true;
        r8 = true;
        r8 = true;
        boolean z3 = true;
        ?? r8 = 1;
        z2 = true;
        boolean z4 = true;
        int i = 0;
        switch (this.a) {
            case 0:
                xof xofVar = (xof) this.b;
                xofVar.h = 0.0f;
                tn tnVar = xofVar.b;
                if (tnVar != null) {
                    tnVar.u();
                    xofVar.b = null;
                    return;
                }
                return;
            case 1:
                kpf kpfVar = (kpf) this.b;
                dze dzeVar = kpfVar.O;
                if (kpfVar.r) {
                    int l = kpfVar.l(kpfVar.x);
                    if (l == -1) {
                        return;
                    }
                    float f2 = kpfVar.s;
                    float f3 = kpfVar.H;
                    if (f2 != f3) {
                        kpfVar.s = f3;
                        jpf jpfVar = kpfVar.U;
                        if (jpfVar != null) {
                            ((a01) jpfVar).m(f3);
                        }
                    }
                    kpfVar.r = false;
                    jpf jpfVar2 = kpfVar.U;
                    if (jpfVar2 != null) {
                        ((a01) jpfVar2).c(l);
                    }
                    if (l == 0) {
                        kpfVar.h = true;
                        kpfVar.w = kpfVar.y - kpfVar.h(kpfVar.d);
                    } else {
                        kpfVar.n = true;
                        kpfVar.w = kpfVar.y - kpfVar.h(kpfVar.e);
                    }
                }
                if (kpfVar.h) {
                    f = kpfVar.d;
                } else if (!kpfVar.n) {
                    return;
                } else {
                    f = kpfVar.e;
                }
                kpfVar.P.c();
                dzeVar.g(f, Math.round(Utilities.i(kpfVar.a / 2500.0f, 12.0f, 2.0f)));
                dzeVar.f(kpfVar.y, kpf.j(), kpfVar.k());
                dzeVar.d(kpfVar.e(), false);
                kpfVar.m();
                return;
            case 2:
                ((gsf) this.b).c();
                return;
            case 3:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 4:
                ((ftf) this.b).a.y();
                return;
            case 5:
                ((gtf) this.b).a.y();
                return;
            case 6:
                mtf mtfVar = ((etf) this.b).b;
                mtfVar.O0.e();
                duf.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                mtfVar.c0.setCornerRadius(-1.0f);
                mtfVar.g0.d.e();
                mtfVar.h0.d.e();
                mtfVar.f0.e();
                mtfVar.b();
                mtfVar.x0.d();
                duf.W = false;
                mtfVar.H0 = false;
                mtf.p1 = null;
                euf.b();
                return;
            case 7:
                m59 m59Var = (m59) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!((mtf) m59Var.b).q0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 8:
                ztf ztfVar = (ztf) this.b;
                ztfVar.e = false;
                HashMap hashMap = ztfVar.a;
                ArrayList arrayList = ztfVar.c;
                ArrayList arrayList2 = ztfVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (ztfVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(ztfVar, ztfVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    ytf ytfVar = (ytf) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (ytfVar.a.equals(((ytf) arrayList.get(i3)).a)) {
                                arrayList2.remove(i2);
                                arrayList.remove(i3);
                                i2--;
                            } else {
                                i3++;
                            }
                        }
                    }
                    i2++;
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ztfVar.addView((View) arrayList2.get(i4), g2i.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ztfVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < ztfVar.getChildCount()) {
                    ytf ytfVar2 = (ytf) ztfVar.getChildAt(i);
                    hashMap.put(ytfVar2.a, ytfVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                ztfVar.e = true;
                pm.i3(new tof(ztfVar, b), 700L);
                Runnable runnable = ztfVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 10:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 11:
                rv9 rv9Var = (rv9) this.b;
                rv9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = rv9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    rv9Var.b.dispose();
                    rv9Var.b = null;
                }
                Surface surface = rv9Var.c;
                if (surface != null) {
                    surface.release();
                    rv9Var.c = null;
                    return;
                }
                return;
            case 12:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 13:
                TextView[] textViewArr = ((evf) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 14:
                TextView[] textViewArr2 = ((evf) ((z02) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 15:
                ivf ivfVar = (ivf) this.b;
                if (ivfVar.getVisibility() == 0) {
                    ivfVar.a();
                    return;
                }
                return;
            case 16:
                rvf rvfVar = (rvf) this.b;
                rvfVar.e = Bitmap.createBitmap(rvfVar.getMeasuredWidth(), rvfVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(rvfVar.e).drawText(rvfVar.d, rvfVar.getMeasuredWidth() / 2, (int) ((rvfVar.getMeasuredHeight() / 2) - ((rvfVar.a.ascent() + rvfVar.a.descent()) / 2.0f)), rvfVar.a);
                rvfVar.postInvalidate();
                return;
            case 17:
                ywf ywfVar = (ywf) this.b;
                if (ywfVar.v0) {
                    return;
                }
                ywfVar.setVisibility(8);
                ywfVar.s();
                ywf ywfVar2 = ywfVar.a.h;
                if (ywfVar2 != null) {
                    pm.F2(ywfVar2);
                    qe4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 18:
                ((fzf) this.b).a();
                return;
            case 19:
                rzf rzfVar = (rzf) this.b;
                za zaVar = rzfVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                pgf y0 = rzfVar.j.y0();
                if ((y0 == null || y0.getScrollState() == 0) && (e = rzfVar.e(rzfVar.c.i3)) != null) {
                    l86 l86Var = rzfVar.c.i3;
                    l86Var.getClass();
                    int i6 = new int[]{0, cc9.y(e) - l86Var.E()}[1];
                    if (i6 != 0) {
                        rzfVar.c.C0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                bd bdVar = (bd) this.b;
                r39 r39Var = (r39) bdVar.b;
                q39 q39Var = (q39) bdVar.c;
                if (q39Var != null) {
                    r39Var.a(q39Var);
                    r39Var.D = 0.0f;
                    bdVar.c = null;
                    bdVar.invalidate();
                    return;
                }
                return;
            case 21:
                s0g s0gVar = (s0g) this.b;
                u0g[] u0gVarArr = s0gVar.f;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        z4 = false;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    z = false;
                    z2 = true;
                }
                if (u0gVarArr.length != 0) {
                    if (s0gVar.m == null) {
                        try {
                            s0gVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z = false;
                            try {
                                qe4.g(e, z2);
                                for (u0g u0gVar : u0gVarArr) {
                                    u0gVar.a.post(new tof(u0gVar, (byte) 22));
                                }
                                s0gVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z4 = z;
                                s0gVar.g.set(false);
                                if (z4) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = u0gVarArr.length;
                    int i7 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i7 < length) {
                        u0g u0gVar2 = u0gVarArr[i7];
                        t0g t0gVar3 = u0gVar2.e;
                        if (u0gVar2.c && t0gVar3 != null) {
                            boolean z7 = t0gVar3.c;
                            z6 |= z7;
                            if (!z7) {
                                t0gVar2 = t0gVar3;
                            }
                        }
                        i7++;
                        z5 |= (!u0gVar2.c || u0gVar2.d || t0gVar3 == null) ? false : true;
                    }
                    if (!z5) {
                        break;
                    }
                    Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = s0gVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r3) / 1000.0f);
                        s0gVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = s0gVar.i;
                        EGLSurface eGLSurface = s0gVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, s0gVar.j);
                        if (t0gVar2 != null) {
                            try {
                                long j = s0gVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    jn3 jn3Var = s0gVar.m;
                                    int i8 = s0gVar.c;
                                    jn3Var.c(i8, i8, t0gVar2.a, t0gVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    s0gVar.q = uptimeMillis;
                                    s0gVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z = true;
                                qe4.g(e, z2);
                                while (r3 < r0) {
                                }
                                s0gVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                s0gVar.g.set(false);
                                if (z4) {
                                }
                                throw th;
                            }
                        }
                        int length2 = u0gVarArr.length;
                        int i9 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (i9 < length2) {
                            u0g u0gVar3 = u0gVarArr[i9];
                            if (u0gVar3.c && ((t0gVar = u0gVar3.e) != null || !u0gVar3.i)) {
                                EGLSurface eGLSurface2 = u0gVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(s0gVar.i, s0gVar.l, u0gVar3.b, new int[]{12344}, 0);
                                    u0gVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (u0gVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(s0gVar.i, eGLSurface2, eGLSurface2, s0gVar.j)) {
                                    EGL14.eglSwapInterval(s0gVar.i, 0);
                                    if (EGL14.eglQuerySurface(s0gVar.i, u0gVar3.h, 12375, s0gVar.h, 0) && EGL14.eglQuerySurface(s0gVar.i, u0gVar3.h, 12374, s0gVar.h, r8)) {
                                        int i10 = u0gVar3.f;
                                        int[] iArr = s0gVar.h;
                                        int i11 = iArr[0];
                                        boolean z10 = (i10 == i11 && u0gVar3.g == iArr[r8]) ? false : r8;
                                        u0gVar3.f = i11;
                                        u0gVar3.g = iArr[r8];
                                        if (t0gVar == null) {
                                            if (u0gVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(s0gVar.i, u0gVar3.h) && u0gVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                u0gVar3.i = r8;
                                            }
                                        } else if (z10 || t0gVar.c || u0gVar3.j || u0gVar3.i || u0gVar3.k != s0gVar.r || u0gVar3.l != 1.0f) {
                                            jn3 jn3Var2 = s0gVar.m;
                                            if (t0gVar.c) {
                                                if (t0gVar.d) {
                                                    jn3 jn3Var3 = s0gVar.n;
                                                    jn3Var3.c(378, 378, t0gVar.a, t0gVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    jn3Var2 = jn3Var3;
                                                    z8 = true;
                                                } else {
                                                    jn3 jn3Var4 = s0gVar.o;
                                                    if (jn3Var4 == null) {
                                                        jn3Var4 = new jn3(s0gVar.a, 2);
                                                        jn3Var4.C = s0gVar.d;
                                                        s0gVar.o = jn3Var4;
                                                    }
                                                    jn3 jn3Var5 = jn3Var4;
                                                    int i12 = s0gVar.c;
                                                    jn3Var5.c(i12, i12, t0gVar.a, t0gVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    jn3Var2 = jn3Var5;
                                                    z9 = true;
                                                }
                                            }
                                            jn3Var2.d(1.0f, 0.0f, u0gVar3.f, u0gVar3.g);
                                            if (!EGL14.eglSwapBuffers(s0gVar.i, u0gVar3.h) && u0gVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            u0gVar3.i = false;
                                            u0gVar3.k = s0gVar.r;
                                            u0gVar3.l = 1.0f;
                                            u0gVar3.j = t0gVar.c;
                                            u0gVar3.d = true;
                                        }
                                    } else if (u0gVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (u0gVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r8 = 1;
                        }
                        s0gVar.g.set(false);
                    } catch (RuntimeException e5) {
                        e = e5;
                        z2 = true;
                        z = true;
                    } catch (Throwable th4) {
                        th = th4;
                        z4 = true;
                    }
                    Trace.endSection();
                    return;
                }
                s0gVar.g.set(false);
                return;
            case 22:
                u0g u0gVar4 = (u0g) this.b;
                v0g v0gVar = u0gVar4.a;
                if (v0gVar.e == u0gVar4) {
                    v0gVar.n = false;
                    v0gVar.a();
                    return;
                }
                return;
            case 23:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 24:
                l2g l2gVar = (l2g) this.b;
                boolean z11 = l2gVar.h != -1;
                if (!z11 && !l2gVar.s) {
                    l2gVar.c = l2gVar.c();
                    l2gVar.d = 0.0f;
                }
                if (!z11 && !l2gVar.s && l2gVar.e <= 1.001f) {
                    z3 = false;
                }
                cyf cyfVar = l2gVar.b;
                float f4 = l2gVar.c;
                float f5 = l2gVar.d;
                cyfVar.r = f4;
                cyfVar.s = f5;
                cyfVar.w = z3;
                cyfVar.x = z3;
                return;
            case 25:
                q2g q2gVar = (q2g) this.b;
                q2gVar.removeSelfFromStack();
                Runnable runnable2 = q2gVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 26:
                ((ek) this.b).requestLayout();
                return;
            case 27:
                a();
                return;
            case 28:
                ((x3g) this.b).e0();
                return;
            default:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (k4g.a.matcher(str).matches()) {
                                new File(h, str).delete();
                            }
                        }
                    }
                    File file = new File(h, "rasterized/wallpaper");
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        int length3 = listFiles.length;
                        while (i < length3) {
                            listFiles[i].delete();
                            i++;
                        }
                    }
                    file.delete();
                    sharedPreferences.edit().putInt("wallpaperFilesCleanup", 1).apply();
                    return;
                } catch (Throwable th5) {
                    qe4.g(th5, true);
                    return;
                }
        }
    }
}
