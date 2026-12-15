// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.os.Trace;
import android.transition.TransitionManager;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class roc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ roc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0067, code lost:
    
        if ((r8 - r1.p) < (r12 ? 16 : 33)) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0286 A[Catch: all -> 0x029f, TRY_LEAVE, TryCatch #6 {all -> 0x029f, blocks: (B:47:0x027f, B:49:0x0286), top: B:46:0x027f }] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02a9  */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v37 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        boolean z;
        boolean z2;
        f2d f2dVar;
        boolean z3 = true;
        ?? r4 = 1;
        f2d f2dVar2 = null;
        switch (this.a) {
            case 0:
                rj4 rj4Var = ((toc) this.b).b;
                if (rj4Var != null) {
                    rj4Var.b(false, true, false);
                    return;
                }
                return;
            case 1:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 2:
                ((hpc) this.b).c();
                return;
            case 3:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 4:
                tpc tpcVar = (tpc) this.b;
                q94 q94Var = tpcVar.d;
                if (q94Var != null) {
                    TextureView textureView = tpcVar.n;
                    q94Var.y1();
                    if (textureView != null && textureView == q94Var.X) {
                        q94Var.y1();
                        q94Var.i1();
                        q94Var.q1(null);
                        q94Var.f1(0, 0);
                    }
                    tpcVar.d.s1(tpcVar.n);
                    ArrayList arrayList = tpcVar.O;
                    if (arrayList != null) {
                        tpcVar.j0(arrayList, tpcVar.P);
                    } else {
                        boolean z4 = tpcVar.W;
                        Uri uri = tpcVar.S;
                        String str = tpcVar.U;
                        if (z4) {
                            tpcVar.k0(uri, str, tpcVar.T, tpcVar.V);
                        } else {
                            tpcVar.i0(uri, str);
                        }
                    }
                    tpcVar.g0();
                    return;
                }
                return;
            case 5:
                tpc tpcVar2 = (tpc) ((gv9) this.b).f;
                tpcVar2.c0.removeCallbacksAndMessages(null);
                tpcVar2.L.v(false, null);
                return;
            case 6:
                ((cqc) this.b).g = false;
                return;
            case 7:
                ((iqc) this.b).a();
                return;
            case 8:
                mqc mqcVar = (mqc) this.b;
                mqcVar.h = 0.0f;
                fn fnVar = mqcVar.b;
                if (fnVar != null) {
                    fnVar.u();
                    mqcVar.b = null;
                    return;
                }
                return;
            case 9:
                ((ptc) this.b).c();
                return;
            case 10:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 11:
                ((nuc) this.b).a.y();
                return;
            case 12:
                ((ouc) this.b).a.y();
                return;
            case 13:
                wuc wucVar = ((muc) this.b).b;
                wucVar.L0.e();
                nvc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                wucVar.Z.setCornerRadius(-1.0f);
                wucVar.d0.d.e();
                wucVar.e0.d.e();
                wucVar.c0.e();
                wucVar.b();
                wucVar.u0.d();
                nvc.T = false;
                wucVar.E0 = false;
                wuc.m1 = null;
                ovc.b();
                return;
            case 14:
                uuc uucVar = (uuc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!uucVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 15:
                jvc jvcVar = (jvc) this.b;
                jvcVar.e = false;
                HashMap hashMap = jvcVar.a;
                ArrayList arrayList2 = jvcVar.c;
                ArrayList arrayList3 = jvcVar.b;
                if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                if (jvcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(jvcVar, jvcVar.d);
                }
                int i = 0;
                while (i < arrayList3.size()) {
                    ivc ivcVar = (ivc) arrayList3.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (ivcVar.a.equals(((ivc) arrayList2.get(i2)).a)) {
                                arrayList3.remove(i);
                                arrayList2.remove(i2);
                                i--;
                            } else {
                                i2++;
                            }
                        }
                    }
                    i++;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    jvcVar.addView((View) arrayList3.get(i3), h3f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    jvcVar.removeView((View) arrayList2.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < jvcVar.getChildCount(); i5++) {
                    ivc ivcVar2 = (ivc) jvcVar.getChildAt(i5);
                    hashMap.put(ivcVar2.a, ivcVar2);
                }
                arrayList3.clear();
                arrayList2.clear();
                jvcVar.e = true;
                bm.g3(new roc(jvcVar, (byte) 15), 700L);
                Runnable runnable = jvcVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 16:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 17:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 18:
                p0a p0aVar = (p0a) this.b;
                p0aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = p0aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    p0aVar.b.dispose();
                    p0aVar.b = null;
                }
                Surface surface = p0aVar.c;
                if (surface != null) {
                    surface.release();
                    p0aVar.c = null;
                    return;
                }
                return;
            case 19:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 20:
                TextView[] textViewArr = ((nwc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 21:
                TextView[] textViewArr2 = ((nwc) ((g22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 22:
                rwc rwcVar = (rwc) this.b;
                if (rwcVar.getVisibility() == 0) {
                    rwcVar.a();
                    return;
                }
                return;
            case 23:
                bxc bxcVar = (bxc) this.b;
                bxcVar.e = Bitmap.createBitmap(bxcVar.getMeasuredWidth(), bxcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(bxcVar.e).drawText(bxcVar.d, bxcVar.getMeasuredWidth() / 2, (int) ((bxcVar.getMeasuredHeight() / 2) - ((bxcVar.a.ascent() + bxcVar.a.descent()) / 2.0f)), bxcVar.a);
                bxcVar.postInvalidate();
                return;
            case 24:
                iyc iycVar = (iyc) this.b;
                if (iycVar.s0) {
                    return;
                }
                iycVar.setVisibility(8);
                iycVar.s();
                iyc iycVar2 = iycVar.a.h;
                if (iycVar2 != null) {
                    bm.E2(iycVar2);
                    bg4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 25:
                ((q0d) this.b).a();
                return;
            case 26:
                e1d e1dVar = (e1d) this.b;
                za zaVar = e1dVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                wjc s0 = e1dVar.j.s0();
                if ((s0 == null || s0.getScrollState() == 0) && (e = e1dVar.e(e1dVar.c.g3)) != null) {
                    nb6 nb6Var = e1dVar.c.g3;
                    nb6Var.getClass();
                    int i6 = new int[]{0, pg9.y(e) - nb6Var.E()}[1];
                    if (i6 != 0) {
                        e1dVar.c.B0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ls1 ls1Var = (ls1) this.b;
                v79 v79Var = (v79) ls1Var.b;
                u79 u79Var = (u79) ls1Var.c;
                if (u79Var != null) {
                    v79Var.a(u79Var);
                    v79Var.D = 0.0f;
                    ls1Var.c = null;
                    ls1Var.invalidate();
                    return;
                }
                return;
            case 28:
                e2d e2dVar = (e2d) this.b;
                g2d[] g2dVarArr = e2dVar.f;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        z3 = false;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    z = false;
                    z2 = true;
                }
                if (g2dVarArr.length != 0) {
                    if (e2dVar.m == null) {
                        try {
                            e2dVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z2 = true;
                            z = false;
                            try {
                                bg4.g(e, z2);
                                for (g2d g2dVar : g2dVarArr) {
                                    g2dVar.a.post(new roc(g2dVar, (byte) 29));
                                }
                                e2dVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = z;
                                e2dVar.g.set(false);
                                if (z3) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = g2dVarArr.length;
                    int i7 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i7 < length) {
                        g2d g2dVar2 = g2dVarArr[i7];
                        f2d f2dVar3 = g2dVar2.e;
                        if (g2dVar2.c && f2dVar3 != null) {
                            boolean z7 = f2dVar3.c;
                            z6 |= z7;
                            if (!z7) {
                                f2dVar2 = f2dVar3;
                            }
                        }
                        i7++;
                        z5 |= (!g2dVar2.c || g2dVar2.d || f2dVar3 == null) ? false : true;
                    }
                    if (!z5) {
                        break;
                    }
                    Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = e2dVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                        e2dVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = e2dVar.i;
                        EGLSurface eGLSurface = e2dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, e2dVar.j);
                        if (f2dVar2 != null) {
                            try {
                                long j = e2dVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    mo3 mo3Var = e2dVar.m;
                                    int i8 = e2dVar.c;
                                    mo3Var.c(i8, i8, f2dVar2.a, f2dVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    e2dVar.q = uptimeMillis;
                                    e2dVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z2 = true;
                                z = true;
                                bg4.g(e, z2);
                                while (r2 < r0) {
                                }
                                e2dVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                e2dVar.g.set(false);
                                if (z3) {
                                }
                                throw th;
                            }
                        }
                        int length2 = g2dVarArr.length;
                        int i9 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (i9 < length2) {
                            g2d g2dVar3 = g2dVarArr[i9];
                            if (g2dVar3.c && ((f2dVar = g2dVar3.e) != null || !g2dVar3.i)) {
                                EGLSurface eGLSurface2 = g2dVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(e2dVar.i, e2dVar.l, g2dVar3.b, new int[]{12344}, 0);
                                    g2dVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (g2dVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(e2dVar.i, eGLSurface2, eGLSurface2, e2dVar.j)) {
                                    EGL14.eglSwapInterval(e2dVar.i, 0);
                                    if (EGL14.eglQuerySurface(e2dVar.i, g2dVar3.h, 12375, e2dVar.h, 0) && EGL14.eglQuerySurface(e2dVar.i, g2dVar3.h, 12374, e2dVar.h, r4)) {
                                        int i10 = g2dVar3.f;
                                        int[] iArr = e2dVar.h;
                                        int i11 = iArr[0];
                                        boolean z10 = (i10 == i11 && g2dVar3.g == iArr[r4]) ? false : r4;
                                        g2dVar3.f = i11;
                                        g2dVar3.g = iArr[r4];
                                        if (f2dVar == null) {
                                            if (g2dVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(e2dVar.i, g2dVar3.h) && g2dVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                g2dVar3.i = r4;
                                            }
                                        } else if (z10 || f2dVar.c || g2dVar3.j || g2dVar3.i || g2dVar3.k != e2dVar.r || g2dVar3.l != 1.0f) {
                                            mo3 mo3Var2 = e2dVar.m;
                                            if (f2dVar.c) {
                                                if (f2dVar.d) {
                                                    mo3 mo3Var3 = e2dVar.n;
                                                    mo3Var3.c(378, 378, f2dVar.a, f2dVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    mo3Var2 = mo3Var3;
                                                    z8 = true;
                                                } else {
                                                    mo3 mo3Var4 = e2dVar.o;
                                                    if (mo3Var4 == null) {
                                                        mo3Var4 = new mo3(e2dVar.a, 2);
                                                        mo3Var4.C = e2dVar.d;
                                                        e2dVar.o = mo3Var4;
                                                    }
                                                    mo3 mo3Var5 = mo3Var4;
                                                    int i12 = e2dVar.c;
                                                    mo3Var5.c(i12, i12, f2dVar.a, f2dVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    mo3Var2 = mo3Var5;
                                                    z9 = true;
                                                }
                                            }
                                            mo3Var2.d(1.0f, 0.0f, g2dVar3.f, g2dVar3.g);
                                            if (!EGL14.eglSwapBuffers(e2dVar.i, g2dVar3.h) && g2dVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            g2dVar3.i = false;
                                            g2dVar3.k = e2dVar.r;
                                            g2dVar3.l = 1.0f;
                                            g2dVar3.j = f2dVar.c;
                                            g2dVar3.d = true;
                                        }
                                    } else if (g2dVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (g2dVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r4 = 1;
                        }
                        e2dVar.g.set(false);
                    } catch (RuntimeException e5) {
                        e = e5;
                        z2 = true;
                        z = true;
                    } catch (Throwable th4) {
                        th = th4;
                        z3 = true;
                    }
                    Trace.endSection();
                    return;
                }
                e2dVar.g.set(false);
                return;
            default:
                g2d g2dVar4 = (g2d) this.b;
                h2d h2dVar = g2dVar4.a;
                if (h2dVar.e == g2dVar4) {
                    h2dVar.n = false;
                    h2dVar.a();
                    return;
                }
                return;
        }
    }
}
