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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class toc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ toc(Object obj, byte b) {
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
        h2d h2dVar;
        boolean z3 = true;
        ?? r4 = 1;
        h2d h2dVar2 = null;
        switch (this.a) {
            case 0:
                sj4 sj4Var = ((voc) this.b).b;
                if (sj4Var != null) {
                    sj4Var.b(false, true, false);
                    return;
                }
                return;
            case 1:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 2:
                ((jpc) this.b).c();
                return;
            case 3:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 4:
                vpc vpcVar = (vpc) this.b;
                r94 r94Var = vpcVar.d;
                if (r94Var != null) {
                    TextureView textureView = vpcVar.n;
                    r94Var.y1();
                    if (textureView != null && textureView == r94Var.X) {
                        r94Var.y1();
                        r94Var.i1();
                        r94Var.q1(null);
                        r94Var.f1(0, 0);
                    }
                    vpcVar.d.s1(vpcVar.n);
                    ArrayList arrayList = vpcVar.O;
                    if (arrayList != null) {
                        vpcVar.j0(arrayList, vpcVar.P);
                    } else {
                        boolean z4 = vpcVar.W;
                        Uri uri = vpcVar.S;
                        String str = vpcVar.U;
                        if (z4) {
                            vpcVar.k0(uri, str, vpcVar.T, vpcVar.V);
                        } else {
                            vpcVar.i0(uri, str);
                        }
                    }
                    vpcVar.g0();
                    return;
                }
                return;
            case 5:
                vpc vpcVar2 = (vpc) ((hv9) this.b).f;
                vpcVar2.c0.removeCallbacksAndMessages(null);
                vpcVar2.L.v(false, null);
                return;
            case 6:
                ((eqc) this.b).g = false;
                return;
            case 7:
                ((kqc) this.b).a();
                return;
            case 8:
                oqc oqcVar = (oqc) this.b;
                oqcVar.h = 0.0f;
                fn fnVar = oqcVar.b;
                if (fnVar != null) {
                    fnVar.u();
                    oqcVar.b = null;
                    return;
                }
                return;
            case 9:
                ((rtc) this.b).c();
                return;
            case 10:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 11:
                ((puc) this.b).a.y();
                return;
            case 12:
                ((quc) this.b).a.y();
                return;
            case 13:
                yuc yucVar = ((ouc) this.b).b;
                yucVar.L0.e();
                pvc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                yucVar.Z.setCornerRadius(-1.0f);
                yucVar.d0.d.e();
                yucVar.e0.d.e();
                yucVar.c0.e();
                yucVar.b();
                yucVar.u0.d();
                pvc.T = false;
                yucVar.E0 = false;
                yuc.m1 = null;
                qvc.b();
                return;
            case 14:
                wuc wucVar = (wuc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!wucVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 15:
                lvc lvcVar = (lvc) this.b;
                lvcVar.e = false;
                HashMap hashMap = lvcVar.a;
                ArrayList arrayList2 = lvcVar.c;
                ArrayList arrayList3 = lvcVar.b;
                if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                if (lvcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(lvcVar, lvcVar.d);
                }
                int i = 0;
                while (i < arrayList3.size()) {
                    kvc kvcVar = (kvc) arrayList3.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (kvcVar.a.equals(((kvc) arrayList2.get(i2)).a)) {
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
                    lvcVar.addView((View) arrayList3.get(i3), j3f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    lvcVar.removeView((View) arrayList2.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < lvcVar.getChildCount(); i5++) {
                    kvc kvcVar2 = (kvc) lvcVar.getChildAt(i5);
                    hashMap.put(kvcVar2.a, kvcVar2);
                }
                arrayList3.clear();
                arrayList2.clear();
                lvcVar.e = true;
                bm.g3(new toc(lvcVar, (byte) 15), 700L);
                Runnable runnable = lvcVar.h;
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
                q0a q0aVar = (q0a) this.b;
                q0aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = q0aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    q0aVar.b.dispose();
                    q0aVar.b = null;
                }
                Surface surface = q0aVar.c;
                if (surface != null) {
                    surface.release();
                    q0aVar.c = null;
                    return;
                }
                return;
            case 19:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 20:
                TextView[] textViewArr = ((qwc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 21:
                TextView[] textViewArr2 = ((qwc) ((g22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 22:
                uwc uwcVar = (uwc) this.b;
                if (uwcVar.getVisibility() == 0) {
                    uwcVar.a();
                    return;
                }
                return;
            case 23:
                exc excVar = (exc) this.b;
                excVar.e = Bitmap.createBitmap(excVar.getMeasuredWidth(), excVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(excVar.e).drawText(excVar.d, excVar.getMeasuredWidth() / 2, (int) ((excVar.getMeasuredHeight() / 2) - ((excVar.a.ascent() + excVar.a.descent()) / 2.0f)), excVar.a);
                excVar.postInvalidate();
                return;
            case 24:
                kyc kycVar = (kyc) this.b;
                if (kycVar.s0) {
                    return;
                }
                kycVar.setVisibility(8);
                kycVar.s();
                kyc kycVar2 = kycVar.a.h;
                if (kycVar2 != null) {
                    bm.E2(kycVar2);
                    cg4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 25:
                ((s0d) this.b).a();
                return;
            case 26:
                g1d g1dVar = (g1d) this.b;
                za zaVar = g1dVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                yjc s0 = g1dVar.j.s0();
                if ((s0 == null || s0.getScrollState() == 0) && (e = g1dVar.e(g1dVar.c.g3)) != null) {
                    ob6 ob6Var = g1dVar.c.g3;
                    ob6Var.getClass();
                    int i6 = new int[]{0, qg9.y(e) - ob6Var.E()}[1];
                    if (i6 != 0) {
                        g1dVar.c.B0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ls1 ls1Var = (ls1) this.b;
                w79 w79Var = (w79) ls1Var.b;
                v79 v79Var = (v79) ls1Var.c;
                if (v79Var != null) {
                    w79Var.a(v79Var);
                    w79Var.D = 0.0f;
                    ls1Var.c = null;
                    ls1Var.invalidate();
                    return;
                }
                return;
            case 28:
                g2d g2dVar = (g2d) this.b;
                i2d[] i2dVarArr = g2dVar.f;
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
                if (i2dVarArr.length != 0) {
                    if (g2dVar.m == null) {
                        try {
                            g2dVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z2 = true;
                            z = false;
                            try {
                                cg4.g(e, z2);
                                for (i2d i2dVar : i2dVarArr) {
                                    i2dVar.a.post(new toc(i2dVar, (byte) 29));
                                }
                                g2dVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = z;
                                g2dVar.g.set(false);
                                if (z3) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = i2dVarArr.length;
                    int i7 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i7 < length) {
                        i2d i2dVar2 = i2dVarArr[i7];
                        h2d h2dVar3 = i2dVar2.e;
                        if (i2dVar2.c && h2dVar3 != null) {
                            boolean z7 = h2dVar3.c;
                            z6 |= z7;
                            if (!z7) {
                                h2dVar2 = h2dVar3;
                            }
                        }
                        i7++;
                        z5 |= (!i2dVar2.c || i2dVar2.d || h2dVar3 == null) ? false : true;
                    }
                    if (!z5) {
                        break;
                    }
                    Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = g2dVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                        g2dVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = g2dVar.i;
                        EGLSurface eGLSurface = g2dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, g2dVar.j);
                        if (h2dVar2 != null) {
                            try {
                                long j = g2dVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    mo3 mo3Var = g2dVar.m;
                                    int i8 = g2dVar.c;
                                    mo3Var.c(i8, i8, h2dVar2.a, h2dVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    g2dVar.q = uptimeMillis;
                                    g2dVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z2 = true;
                                z = true;
                                cg4.g(e, z2);
                                while (r2 < r0) {
                                }
                                g2dVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                g2dVar.g.set(false);
                                if (z3) {
                                }
                                throw th;
                            }
                        }
                        int length2 = i2dVarArr.length;
                        int i9 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (i9 < length2) {
                            i2d i2dVar3 = i2dVarArr[i9];
                            if (i2dVar3.c && ((h2dVar = i2dVar3.e) != null || !i2dVar3.i)) {
                                EGLSurface eGLSurface2 = i2dVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(g2dVar.i, g2dVar.l, i2dVar3.b, new int[]{12344}, 0);
                                    i2dVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (i2dVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(g2dVar.i, eGLSurface2, eGLSurface2, g2dVar.j)) {
                                    EGL14.eglSwapInterval(g2dVar.i, 0);
                                    if (EGL14.eglQuerySurface(g2dVar.i, i2dVar3.h, 12375, g2dVar.h, 0) && EGL14.eglQuerySurface(g2dVar.i, i2dVar3.h, 12374, g2dVar.h, r4)) {
                                        int i10 = i2dVar3.f;
                                        int[] iArr = g2dVar.h;
                                        int i11 = iArr[0];
                                        boolean z10 = (i10 == i11 && i2dVar3.g == iArr[r4]) ? false : r4;
                                        i2dVar3.f = i11;
                                        i2dVar3.g = iArr[r4];
                                        if (h2dVar == null) {
                                            if (i2dVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(g2dVar.i, i2dVar3.h) && i2dVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                i2dVar3.i = r4;
                                            }
                                        } else if (z10 || h2dVar.c || i2dVar3.j || i2dVar3.i || i2dVar3.k != g2dVar.r || i2dVar3.l != 1.0f) {
                                            mo3 mo3Var2 = g2dVar.m;
                                            if (h2dVar.c) {
                                                if (h2dVar.d) {
                                                    mo3 mo3Var3 = g2dVar.n;
                                                    mo3Var3.c(378, 378, h2dVar.a, h2dVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    mo3Var2 = mo3Var3;
                                                    z8 = true;
                                                } else {
                                                    mo3 mo3Var4 = g2dVar.o;
                                                    if (mo3Var4 == null) {
                                                        mo3Var4 = new mo3(g2dVar.a, 2);
                                                        mo3Var4.C = g2dVar.d;
                                                        g2dVar.o = mo3Var4;
                                                    }
                                                    mo3 mo3Var5 = mo3Var4;
                                                    int i12 = g2dVar.c;
                                                    mo3Var5.c(i12, i12, h2dVar.a, h2dVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    mo3Var2 = mo3Var5;
                                                    z9 = true;
                                                }
                                            }
                                            mo3Var2.d(1.0f, 0.0f, i2dVar3.f, i2dVar3.g);
                                            if (!EGL14.eglSwapBuffers(g2dVar.i, i2dVar3.h) && i2dVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            i2dVar3.i = false;
                                            i2dVar3.k = g2dVar.r;
                                            i2dVar3.l = 1.0f;
                                            i2dVar3.j = h2dVar.c;
                                            i2dVar3.d = true;
                                        }
                                    } else if (i2dVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (i2dVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r4 = 1;
                        }
                        g2dVar.g.set(false);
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
                g2dVar.g.set(false);
                return;
            default:
                i2d i2dVar4 = (i2d) this.b;
                j2d j2dVar = i2dVar4.a;
                if (j2dVar.e == i2dVar4) {
                    j2dVar.n = false;
                    j2dVar.a();
                    return;
                }
                return;
        }
    }
}
