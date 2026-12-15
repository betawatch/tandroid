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
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tlc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
    
        if ((r10 - r8.p) < (r14 ? 16 : 33)) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0277 A[Catch: all -> 0x028e, TRY_LEAVE, TryCatch #7 {all -> 0x028e, blocks: (B:41:0x0270, B:43:0x0277), top: B:40:0x0270 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0298  */
    /* JADX WARN: Type inference failed for: r5v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        boolean z;
        boolean z2;
        k2d k2dVar;
        mo3 mo3Var;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        ?? r5 = 1;
        Map map = null;
        k2d k2dVar2 = null;
        boolean z6 = false;
        switch (this.a) {
            case 0:
                wl4 wl4Var = (wl4) this.b;
                ((AtomicReference) wl4Var.c).set(null);
                synchronized (wl4Var) {
                    if (((AtomicMarkableReference) wl4Var.b).isMarked()) {
                        map = ((k46) ((AtomicMarkableReference) wl4Var.b).getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) wl4Var.b;
                        atomicMarkableReference.set((k46) atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    it2 it2Var = (it2) wl4Var.d;
                    ((jm7) it2Var.a).h((String) it2Var.c, map, wl4Var.a);
                    return;
                }
                return;
            case 1:
                sj4 sj4Var = ((xoc) this.b).b;
                if (sj4Var != null) {
                    sj4Var.b(false, true, false);
                    return;
                }
                return;
            case 2:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 3:
                ((lpc) this.b).c();
                return;
            case 4:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 5:
                xpc xpcVar = (xpc) this.b;
                r94 r94Var = xpcVar.d;
                if (r94Var != null) {
                    TextureView textureView = xpcVar.n;
                    r94Var.y1();
                    if (textureView != null && textureView == r94Var.X) {
                        r94Var.y1();
                        r94Var.i1();
                        r94Var.q1(null);
                        r94Var.f1(0, 0);
                    }
                    xpcVar.d.s1(xpcVar.n);
                    ArrayList arrayList = xpcVar.O;
                    if (arrayList != null) {
                        xpcVar.j0(arrayList, xpcVar.P);
                    } else {
                        boolean z7 = xpcVar.W;
                        Uri uri = xpcVar.S;
                        String str = xpcVar.U;
                        if (z7) {
                            xpcVar.k0(uri, str, xpcVar.T, xpcVar.V);
                        } else {
                            xpcVar.i0(uri, str);
                        }
                    }
                    xpcVar.g0();
                    return;
                }
                return;
            case 6:
                xpc xpcVar2 = (xpc) ((kv9) this.b).f;
                xpcVar2.c0.removeCallbacksAndMessages(null);
                xpcVar2.L.v(false, null);
                return;
            case 7:
                ((gqc) this.b).g = false;
                return;
            case 8:
                ((mqc) this.b).a();
                return;
            case 9:
                qqc qqcVar = (qqc) this.b;
                qqcVar.h = 0.0f;
                fn fnVar = qqcVar.b;
                if (fnVar != null) {
                    fnVar.u();
                    qqcVar.b = null;
                    return;
                }
                return;
            case 10:
                ((ttc) this.b).c();
                return;
            case 11:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 12:
                ((ruc) this.b).a.y();
                return;
            case 13:
                ((suc) this.b).a.y();
                return;
            case 14:
                avc avcVar = ((quc) this.b).b;
                avcVar.L0.e();
                rvc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                avcVar.Z.setCornerRadius(-1.0f);
                avcVar.d0.d.e();
                avcVar.e0.d.e();
                avcVar.c0.e();
                avcVar.b();
                avcVar.u0.d();
                rvc.T = false;
                avcVar.E0 = false;
                avc.m1 = null;
                svc.b();
                return;
            case 15:
                yuc yucVar = (yuc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!yucVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 16:
                nvc nvcVar = (nvc) this.b;
                nvcVar.e = false;
                HashMap hashMap = nvcVar.a;
                ArrayList arrayList2 = nvcVar.c;
                ArrayList arrayList3 = nvcVar.b;
                if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                if (nvcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(nvcVar, nvcVar.d);
                }
                int i = 0;
                while (i < arrayList3.size()) {
                    mvc mvcVar = (mvc) arrayList3.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (mvcVar.a.equals(((mvc) arrayList2.get(i2)).a)) {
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
                    nvcVar.addView((View) arrayList3.get(i3), l3f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    nvcVar.removeView((View) arrayList2.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < nvcVar.getChildCount(); i5++) {
                    mvc mvcVar2 = (mvc) nvcVar.getChildAt(i5);
                    hashMap.put(mvcVar2.a, mvcVar2);
                }
                arrayList3.clear();
                arrayList2.clear();
                nvcVar.e = true;
                bm.g3(new tlc(nvcVar, (byte) 16), 700L);
                Runnable runnable = nvcVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 17:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 18:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 19:
                s0a s0aVar = (s0a) this.b;
                s0aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = s0aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    s0aVar.b.dispose();
                    s0aVar.b = null;
                }
                Surface surface = s0aVar.c;
                if (surface != null) {
                    surface.release();
                    s0aVar.c = null;
                    return;
                }
                return;
            case 20:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 21:
                TextView[] textViewArr = ((swc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 22:
                TextView[] textViewArr2 = ((swc) ((g22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 23:
                wwc wwcVar = (wwc) this.b;
                if (wwcVar.getVisibility() == 0) {
                    wwcVar.a();
                    return;
                }
                return;
            case 24:
                gxc gxcVar = (gxc) this.b;
                gxcVar.e = Bitmap.createBitmap(gxcVar.getMeasuredWidth(), gxcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(gxcVar.e).drawText(gxcVar.d, gxcVar.getMeasuredWidth() / 2, (int) ((gxcVar.getMeasuredHeight() / 2) - ((gxcVar.a.ascent() + gxcVar.a.descent()) / 2.0f)), gxcVar.a);
                gxcVar.postInvalidate();
                return;
            case 25:
                myc mycVar = (myc) this.b;
                if (mycVar.s0) {
                    return;
                }
                mycVar.setVisibility(8);
                mycVar.s();
                myc mycVar2 = mycVar.a.h;
                if (mycVar2 != null) {
                    bm.E2(mycVar2);
                    cg4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 26:
                ((u0d) this.b).a();
                return;
            case 27:
                i1d i1dVar = (i1d) this.b;
                za zaVar = i1dVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                akc s0 = i1dVar.j.s0();
                if ((s0 == null || s0.getScrollState() == 0) && (e = i1dVar.e(i1dVar.c.g3)) != null) {
                    qb6 qb6Var = i1dVar.c.g3;
                    qb6Var.getClass();
                    int i6 = new int[]{0, sg9.y(e) - qb6Var.E()}[1];
                    if (i6 != 0) {
                        i1dVar.c.B0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ls1 ls1Var = (ls1) this.b;
                y79 y79Var = (y79) ls1Var.b;
                x79 x79Var = (x79) ls1Var.c;
                if (x79Var != null) {
                    y79Var.a(x79Var);
                    y79Var.D = 0.0f;
                    ls1Var.c = null;
                    ls1Var.invalidate();
                    return;
                }
                return;
            default:
                j2d j2dVar = (j2d) this.b;
                l2d[] l2dVarArr = j2dVar.f;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        z5 = false;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    z = false;
                    z2 = true;
                }
                if (l2dVarArr.length != 0) {
                    if (j2dVar.m == null) {
                        try {
                            j2dVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z2 = true;
                            z = false;
                            try {
                                cg4.g(e, z2);
                                for (l2d l2dVar : l2dVarArr) {
                                    l2dVar.a.post(new i2d(l2dVar, z6 ? 1 : 0));
                                }
                                j2dVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z5 = z;
                                j2dVar.g.set(false);
                                if (z5) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = l2dVarArr.length;
                    int i7 = 0;
                    boolean z8 = false;
                    boolean z9 = false;
                    while (i7 < length) {
                        l2d l2dVar2 = l2dVarArr[i7];
                        k2d k2dVar3 = l2dVar2.e;
                        if (l2dVar2.c && k2dVar3 != null) {
                            boolean z10 = k2dVar3.c;
                            z9 |= z10;
                            if (!z10) {
                                k2dVar2 = k2dVar3;
                            }
                        }
                        i7++;
                        z8 |= (!l2dVar2.c || l2dVar2.d || k2dVar3 == null) ? false : true;
                    }
                    if (!z8) {
                        break;
                    }
                    Trace.beginSection(z9 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = j2dVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
                        j2dVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = j2dVar.i;
                        EGLSurface eGLSurface = j2dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, j2dVar.j);
                        if (k2dVar2 != null) {
                            try {
                                long j = j2dVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    mo3 mo3Var2 = j2dVar.m;
                                    int i8 = j2dVar.c;
                                    mo3Var2.c(i8, i8, k2dVar2.a, k2dVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    j2dVar.q = uptimeMillis;
                                    j2dVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z2 = true;
                                z = true;
                                cg4.g(e, z2);
                                while (r1 < r0) {
                                }
                                j2dVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                j2dVar.g.set(false);
                                if (z5) {
                                }
                                throw th;
                            }
                        }
                        int length2 = l2dVarArr.length;
                        int i9 = 0;
                        boolean z11 = false;
                        boolean z12 = false;
                        while (i9 < length2) {
                            l2d l2dVar3 = l2dVarArr[i9];
                            if (l2dVar3.c && ((k2dVar = l2dVar3.e) != null || !l2dVar3.i)) {
                                EGLSurface eGLSurface2 = l2dVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(j2dVar.i, j2dVar.l, l2dVar3.b, new int[]{12344}, 0);
                                    l2dVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (l2dVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(j2dVar.i, eGLSurface2, eGLSurface2, j2dVar.j)) {
                                    EGL14.eglSwapInterval(j2dVar.i, 0);
                                    if (EGL14.eglQuerySurface(j2dVar.i, l2dVar3.h, 12375, j2dVar.h, 0) && EGL14.eglQuerySurface(j2dVar.i, l2dVar3.h, 12374, j2dVar.h, r5)) {
                                        int i10 = l2dVar3.f;
                                        int[] iArr = j2dVar.h;
                                        int i11 = iArr[0];
                                        boolean z13 = (i10 == i11 && l2dVar3.g == iArr[r5]) ? false : r5;
                                        l2dVar3.f = i11;
                                        l2dVar3.g = iArr[r5];
                                        if (k2dVar == null) {
                                            if (l2dVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(j2dVar.i, l2dVar3.h) && l2dVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                l2dVar3.i = r5;
                                            }
                                        } else if (z13 || k2dVar.c || l2dVar3.j || l2dVar3.i || l2dVar3.k != j2dVar.r || l2dVar3.l != 1.0f) {
                                            mo3 mo3Var3 = j2dVar.m;
                                            z11 = z11;
                                            z12 = z12;
                                            if (k2dVar.c) {
                                                if (k2dVar.d) {
                                                    mo3Var = j2dVar.n;
                                                    mo3Var.c(378, 378, k2dVar.a, k2dVar.b, 0.0f, z11 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z4 = r5;
                                                    z3 = z12;
                                                } else {
                                                    mo3 mo3Var4 = j2dVar.o;
                                                    if (mo3Var4 == null) {
                                                        mo3Var4 = new mo3(j2dVar.a, 2);
                                                        mo3Var4.C = j2dVar.d;
                                                        j2dVar.o = mo3Var4;
                                                    }
                                                    mo3Var = mo3Var4;
                                                    int i12 = j2dVar.c;
                                                    mo3Var.c(i12, i12, k2dVar.a, k2dVar.b, 0.0f, z12 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z3 = r5;
                                                    z4 = z11;
                                                }
                                                mo3Var3 = mo3Var;
                                                z11 = z4;
                                                z12 = z3;
                                            }
                                            mo3Var3.d(1.0f, 0.0f, l2dVar3.f, l2dVar3.g);
                                            if (!EGL14.eglSwapBuffers(j2dVar.i, l2dVar3.h) && l2dVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            l2dVar3.i = false;
                                            l2dVar3.k = j2dVar.r;
                                            l2dVar3.l = 1.0f;
                                            l2dVar3.j = k2dVar.c;
                                            l2dVar3.d = true;
                                        }
                                    } else if (l2dVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (l2dVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r5 = 1;
                            z11 = z11;
                            z12 = z12;
                        }
                        j2dVar.g.set(false);
                    } catch (RuntimeException e5) {
                        e = e5;
                        z2 = true;
                        z = true;
                    } catch (Throwable th4) {
                        th = th4;
                        z5 = true;
                    }
                    Trace.endSection();
                    return;
                }
                j2dVar.g.set(false);
                return;
        }
    }
}
