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
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class inc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ inc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x006f, code lost:
    
        if ((r8 - r1.p) < (r12 ? 16 : 33)) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x028e A[Catch: all -> 0x02a7, TRY_LEAVE, TryCatch #3 {all -> 0x02a7, blocks: (B:49:0x0287, B:51:0x028e), top: B:48:0x0287 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02b1  */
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
        m0d m0dVar;
        boolean z3 = true;
        ?? r4 = 1;
        m0d m0dVar2 = null;
        switch (this.a) {
            case 0:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 1:
                ((rnc) this.b).c();
                return;
            case 2:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 3:
                doc docVar = (doc) this.b;
                b94 b94Var = docVar.d;
                if (b94Var != null) {
                    TextureView textureView = docVar.n;
                    b94Var.y1();
                    if (textureView != null && textureView == b94Var.X) {
                        b94Var.y1();
                        b94Var.i1();
                        b94Var.q1(null);
                        b94Var.f1(0, 0);
                    }
                    docVar.d.s1(docVar.n);
                    ArrayList arrayList = docVar.O;
                    if (arrayList != null) {
                        docVar.j0(arrayList, docVar.P);
                    } else {
                        boolean z4 = docVar.W;
                        Uri uri = docVar.S;
                        String str = docVar.U;
                        if (z4) {
                            docVar.k0(uri, str, docVar.T, docVar.V);
                        } else {
                            docVar.i0(uri, str);
                        }
                    }
                    docVar.g0();
                    return;
                }
                return;
            case 4:
                doc docVar2 = (doc) ((gu9) this.b).f;
                docVar2.c0.removeCallbacksAndMessages(null);
                docVar2.L.r(false, null);
                return;
            case 5:
                ((loc) this.b).g = false;
                return;
            case 6:
                ((roc) this.b).a();
                return;
            case 7:
                voc vocVar = (voc) this.b;
                vocVar.h = 0.0f;
                fn fnVar = vocVar.b;
                if (fnVar != null) {
                    fnVar.u();
                    vocVar.b = null;
                    return;
                }
                return;
            case 8:
                ((yrc) this.b).c();
                return;
            case 9:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 10:
                ((vsc) this.b).a.y();
                return;
            case 11:
                ((wsc) this.b).a.y();
                return;
            case 12:
                etc etcVar = ((usc) this.b).b;
                etcVar.L0.e();
                vtc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                etcVar.Z.setCornerRadius(-1.0f);
                etcVar.d0.d.e();
                etcVar.e0.d.e();
                etcVar.c0.e();
                etcVar.b();
                etcVar.u0.d();
                vtc.T = false;
                etcVar.E0 = false;
                etc.m1 = null;
                wtc.c();
                return;
            case 13:
                ctc ctcVar = (ctc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!ctcVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 14:
                rtc rtcVar = (rtc) this.b;
                rtcVar.e = false;
                HashMap hashMap = rtcVar.a;
                ArrayList arrayList2 = rtcVar.c;
                ArrayList arrayList3 = rtcVar.b;
                if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                if (rtcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(rtcVar, rtcVar.d);
                }
                int i = 0;
                while (i < arrayList3.size()) {
                    qtc qtcVar = (qtc) arrayList3.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (qtcVar.a.equals(((qtc) arrayList2.get(i2)).a)) {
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
                    rtcVar.addView((View) arrayList3.get(i3), k1f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    rtcVar.removeView((View) arrayList2.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < rtcVar.getChildCount(); i5++) {
                    qtc qtcVar2 = (qtc) rtcVar.getChildAt(i5);
                    hashMap.put(qtcVar2.a, qtcVar2);
                }
                arrayList3.clear();
                arrayList2.clear();
                rtcVar.e = true;
                bm.g3(new inc(rtcVar, (byte) 14), 700L);
                Runnable runnable = rtcVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 16:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 17:
                qz9 qz9Var = (qz9) this.b;
                qz9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = qz9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    qz9Var.b.dispose();
                    qz9Var.b = null;
                }
                Surface surface = qz9Var.c;
                if (surface != null) {
                    surface.release();
                    qz9Var.c = null;
                    return;
                }
                return;
            case 18:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 19:
                TextView[] textViewArr = ((vuc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 20:
                TextView[] textViewArr2 = ((vuc) ((k22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 21:
                zuc zucVar = (zuc) this.b;
                if (zucVar.getVisibility() == 0) {
                    zucVar.a();
                    return;
                }
                return;
            case 22:
                ivc ivcVar = (ivc) this.b;
                ivcVar.e = Bitmap.createBitmap(ivcVar.getMeasuredWidth(), ivcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(ivcVar.e).drawText(ivcVar.d, ivcVar.getMeasuredWidth() / 2, (int) ((ivcVar.getMeasuredHeight() / 2) - ((ivcVar.a.ascent() + ivcVar.a.descent()) / 2.0f)), ivcVar.a);
                ivcVar.postInvalidate();
                return;
            case 23:
                pwc pwcVar = (pwc) this.b;
                if (pwcVar.s0) {
                    return;
                }
                pwcVar.setVisibility(8);
                pwcVar.s();
                pwc pwcVar2 = pwcVar.a.h;
                if (pwcVar2 != null) {
                    bm.E2(pwcVar2);
                    mf4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 24:
                ((wyc) this.b).a();
                return;
            case 25:
                kzc kzcVar = (kzc) this.b;
                za zaVar = kzcVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                gic r0 = kzcVar.j.r0();
                if ((r0 == null || r0.getScrollState() == 0) && (e = kzcVar.e(kzcVar.c.g3)) != null) {
                    ra6 ra6Var = kzcVar.c.g3;
                    ra6Var.getClass();
                    int i6 = new int[]{0, tf9.y(e) - ra6Var.E()}[1];
                    if (i6 != 0) {
                        kzcVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ep4 ep4Var = (ep4) this.b;
                b79 b79Var = (b79) ep4Var.b;
                a79 a79Var = (a79) ep4Var.c;
                if (a79Var != null) {
                    b79Var.a(a79Var);
                    b79Var.D = 0.0f;
                    ep4Var.c = null;
                    ep4Var.invalidate();
                    return;
                }
                return;
            case 27:
                l0d l0dVar = (l0d) this.b;
                n0d[] n0dVarArr = l0dVar.f;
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
                if (n0dVarArr.length != 0) {
                    if (l0dVar.m == null) {
                        try {
                            l0dVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z2 = true;
                            z = false;
                            try {
                                mf4.g(e, z2);
                                for (n0d n0dVar : n0dVarArr) {
                                    n0dVar.a.post(new inc(n0dVar, (byte) 28));
                                }
                                l0dVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = z;
                                l0dVar.g.set(false);
                                if (z3) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = n0dVarArr.length;
                    int i7 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i7 < length) {
                        n0d n0dVar2 = n0dVarArr[i7];
                        m0d m0dVar3 = n0dVar2.e;
                        if (n0dVar2.c && m0dVar3 != null) {
                            boolean z7 = m0dVar3.c;
                            z6 |= z7;
                            if (!z7) {
                                m0dVar2 = m0dVar3;
                            }
                        }
                        i7++;
                        z5 |= (!n0dVar2.c || n0dVar2.d || m0dVar3 == null) ? false : true;
                    }
                    if (!z5) {
                        break;
                    }
                    Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = l0dVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                        l0dVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = l0dVar.i;
                        EGLSurface eGLSurface = l0dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, l0dVar.j);
                        if (m0dVar2 != null) {
                            try {
                                long j = l0dVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    ao3 ao3Var = l0dVar.m;
                                    int i8 = l0dVar.c;
                                    ao3Var.c(i8, i8, m0dVar2.a, m0dVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    l0dVar.q = uptimeMillis;
                                    l0dVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z2 = true;
                                z = true;
                                mf4.g(e, z2);
                                while (r2 < r0) {
                                }
                                l0dVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                l0dVar.g.set(false);
                                if (z3) {
                                }
                                throw th;
                            }
                        }
                        int length2 = n0dVarArr.length;
                        int i9 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (i9 < length2) {
                            n0d n0dVar3 = n0dVarArr[i9];
                            if (n0dVar3.c && ((m0dVar = n0dVar3.e) != null || !n0dVar3.i)) {
                                EGLSurface eGLSurface2 = n0dVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(l0dVar.i, l0dVar.l, n0dVar3.b, new int[]{12344}, 0);
                                    n0dVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (n0dVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(l0dVar.i, eGLSurface2, eGLSurface2, l0dVar.j)) {
                                    EGL14.eglSwapInterval(l0dVar.i, 0);
                                    if (EGL14.eglQuerySurface(l0dVar.i, n0dVar3.h, 12375, l0dVar.h, 0) && EGL14.eglQuerySurface(l0dVar.i, n0dVar3.h, 12374, l0dVar.h, r4)) {
                                        int i10 = n0dVar3.f;
                                        int[] iArr = l0dVar.h;
                                        int i11 = iArr[0];
                                        boolean z10 = (i10 == i11 && n0dVar3.g == iArr[r4]) ? false : r4;
                                        n0dVar3.f = i11;
                                        n0dVar3.g = iArr[r4];
                                        if (m0dVar == null) {
                                            if (n0dVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(l0dVar.i, n0dVar3.h) && n0dVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                n0dVar3.i = r4;
                                            }
                                        } else if (z10 || m0dVar.c || n0dVar3.j || n0dVar3.i || n0dVar3.k != l0dVar.r || n0dVar3.l != 1.0f) {
                                            ao3 ao3Var2 = l0dVar.m;
                                            if (m0dVar.c) {
                                                if (m0dVar.d) {
                                                    ao3 ao3Var3 = l0dVar.n;
                                                    ao3Var3.c(378, 378, m0dVar.a, m0dVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    ao3Var2 = ao3Var3;
                                                    z8 = true;
                                                } else {
                                                    ao3 ao3Var4 = l0dVar.o;
                                                    if (ao3Var4 == null) {
                                                        ao3Var4 = new ao3(l0dVar.a, 2);
                                                        ao3Var4.C = l0dVar.d;
                                                        l0dVar.o = ao3Var4;
                                                    }
                                                    ao3 ao3Var5 = ao3Var4;
                                                    int i12 = l0dVar.c;
                                                    ao3Var5.c(i12, i12, m0dVar.a, m0dVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    ao3Var2 = ao3Var5;
                                                    z9 = true;
                                                }
                                            }
                                            ao3Var2.d(1.0f, 0.0f, n0dVar3.f, n0dVar3.g);
                                            if (!EGL14.eglSwapBuffers(l0dVar.i, n0dVar3.h) && n0dVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            n0dVar3.i = false;
                                            n0dVar3.k = l0dVar.r;
                                            n0dVar3.l = 1.0f;
                                            n0dVar3.j = m0dVar.c;
                                            n0dVar3.d = true;
                                        }
                                    } else if (n0dVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (n0dVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r4 = 1;
                        }
                        l0dVar.g.set(false);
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
                l0dVar.g.set(false);
                return;
            case 28:
                n0d n0dVar4 = (n0d) this.b;
                o0d o0dVar = n0dVar4.a;
                if (o0dVar.e == n0dVar4) {
                    o0dVar.n = false;
                    o0dVar.a();
                    return;
                }
                return;
            default:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
        }
    }
}
