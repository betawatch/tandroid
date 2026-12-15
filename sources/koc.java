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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class koc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ koc(Object obj, byte b) {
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
        w1d w1dVar;
        boolean z3 = true;
        ?? r4 = 1;
        w1d w1dVar2 = null;
        switch (this.a) {
            case 0:
                pj4 pj4Var = ((moc) this.b).b;
                if (pj4Var != null) {
                    pj4Var.b(false, true, false);
                    return;
                }
                return;
            case 1:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 2:
                ((apc) this.b).c();
                return;
            case 3:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 4:
                mpc mpcVar = (mpc) this.b;
                o94 o94Var = mpcVar.d;
                if (o94Var != null) {
                    TextureView textureView = mpcVar.n;
                    o94Var.y1();
                    if (textureView != null && textureView == o94Var.X) {
                        o94Var.y1();
                        o94Var.i1();
                        o94Var.q1(null);
                        o94Var.f1(0, 0);
                    }
                    mpcVar.d.s1(mpcVar.n);
                    ArrayList arrayList = mpcVar.O;
                    if (arrayList != null) {
                        mpcVar.j0(arrayList, mpcVar.P);
                    } else {
                        boolean z4 = mpcVar.W;
                        Uri uri = mpcVar.S;
                        String str = mpcVar.U;
                        if (z4) {
                            mpcVar.k0(uri, str, mpcVar.T, mpcVar.V);
                        } else {
                            mpcVar.i0(uri, str);
                        }
                    }
                    mpcVar.g0();
                    return;
                }
                return;
            case 5:
                mpc mpcVar2 = (mpc) ((dv9) this.b).f;
                mpcVar2.c0.removeCallbacksAndMessages(null);
                mpcVar2.L.v(false, null);
                return;
            case 6:
                ((upc) this.b).g = false;
                return;
            case 7:
                ((aqc) this.b).a();
                return;
            case 8:
                eqc eqcVar = (eqc) this.b;
                eqcVar.h = 0.0f;
                fn fnVar = eqcVar.b;
                if (fnVar != null) {
                    fnVar.u();
                    eqcVar.b = null;
                    return;
                }
                return;
            case 9:
                ((htc) this.b).c();
                return;
            case 10:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 11:
                ((fuc) this.b).a.y();
                return;
            case 12:
                ((guc) this.b).a.y();
                return;
            case 13:
                ouc oucVar = ((euc) this.b).b;
                oucVar.L0.e();
                fvc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                oucVar.Z.setCornerRadius(-1.0f);
                oucVar.d0.d.e();
                oucVar.e0.d.e();
                oucVar.c0.e();
                oucVar.b();
                oucVar.u0.d();
                fvc.T = false;
                oucVar.E0 = false;
                ouc.m1 = null;
                gvc.b();
                return;
            case 14:
                muc mucVar = (muc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!mucVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 15:
                bvc bvcVar = (bvc) this.b;
                bvcVar.e = false;
                HashMap hashMap = bvcVar.a;
                ArrayList arrayList2 = bvcVar.c;
                ArrayList arrayList3 = bvcVar.b;
                if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                if (bvcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(bvcVar, bvcVar.d);
                }
                int i = 0;
                while (i < arrayList3.size()) {
                    avc avcVar = (avc) arrayList3.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (avcVar.a.equals(((avc) arrayList2.get(i2)).a)) {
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
                    bvcVar.addView((View) arrayList3.get(i3), x2f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    bvcVar.removeView((View) arrayList2.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < bvcVar.getChildCount(); i5++) {
                    avc avcVar2 = (avc) bvcVar.getChildAt(i5);
                    hashMap.put(avcVar2.a, avcVar2);
                }
                arrayList3.clear();
                arrayList2.clear();
                bvcVar.e = true;
                bm.g3(new koc(bvcVar, (byte) 15), 700L);
                Runnable runnable = bvcVar.h;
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
                m0a m0aVar = (m0a) this.b;
                m0aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = m0aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    m0aVar.b.dispose();
                    m0aVar.b = null;
                }
                Surface surface = m0aVar.c;
                if (surface != null) {
                    surface.release();
                    m0aVar.c = null;
                    return;
                }
                return;
            case 19:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 20:
                TextView[] textViewArr = ((fwc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 21:
                TextView[] textViewArr2 = ((fwc) ((g22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 22:
                jwc jwcVar = (jwc) this.b;
                if (jwcVar.getVisibility() == 0) {
                    jwcVar.a();
                    return;
                }
                return;
            case 23:
                twc twcVar = (twc) this.b;
                twcVar.e = Bitmap.createBitmap(twcVar.getMeasuredWidth(), twcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(twcVar.e).drawText(twcVar.d, twcVar.getMeasuredWidth() / 2, (int) ((twcVar.getMeasuredHeight() / 2) - ((twcVar.a.ascent() + twcVar.a.descent()) / 2.0f)), twcVar.a);
                twcVar.postInvalidate();
                return;
            case 24:
                zxc zxcVar = (zxc) this.b;
                if (zxcVar.s0) {
                    return;
                }
                zxcVar.setVisibility(8);
                zxcVar.s();
                zxc zxcVar2 = zxcVar.a.h;
                if (zxcVar2 != null) {
                    bm.E2(zxcVar2);
                    zf4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 25:
                ((h0d) this.b).a();
                return;
            case 26:
                v0d v0dVar = (v0d) this.b;
                za zaVar = v0dVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                pjc s0 = v0dVar.j.s0();
                if ((s0 == null || s0.getScrollState() == 0) && (e = v0dVar.e(v0dVar.c.g3)) != null) {
                    lb6 lb6Var = v0dVar.c.g3;
                    lb6Var.getClass();
                    int i6 = new int[]{0, mg9.y(e) - lb6Var.E()}[1];
                    if (i6 != 0) {
                        v0dVar.c.B0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ls1 ls1Var = (ls1) this.b;
                s79 s79Var = (s79) ls1Var.b;
                r79 r79Var = (r79) ls1Var.c;
                if (r79Var != null) {
                    s79Var.a(r79Var);
                    s79Var.D = 0.0f;
                    ls1Var.c = null;
                    ls1Var.invalidate();
                    return;
                }
                return;
            case 28:
                v1d v1dVar = (v1d) this.b;
                x1d[] x1dVarArr = v1dVar.f;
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
                if (x1dVarArr.length != 0) {
                    if (v1dVar.m == null) {
                        try {
                            v1dVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z2 = true;
                            z = false;
                            try {
                                zf4.g(e, z2);
                                for (x1d x1dVar : x1dVarArr) {
                                    x1dVar.a.post(new koc(x1dVar, (byte) 29));
                                }
                                v1dVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = z;
                                v1dVar.g.set(false);
                                if (z3) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = x1dVarArr.length;
                    int i7 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i7 < length) {
                        x1d x1dVar2 = x1dVarArr[i7];
                        w1d w1dVar3 = x1dVar2.e;
                        if (x1dVar2.c && w1dVar3 != null) {
                            boolean z7 = w1dVar3.c;
                            z6 |= z7;
                            if (!z7) {
                                w1dVar2 = w1dVar3;
                            }
                        }
                        i7++;
                        z5 |= (!x1dVar2.c || x1dVar2.d || w1dVar3 == null) ? false : true;
                    }
                    if (!z5) {
                        break;
                    }
                    Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = v1dVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                        v1dVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = v1dVar.i;
                        EGLSurface eGLSurface = v1dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, v1dVar.j);
                        if (w1dVar2 != null) {
                            try {
                                long j = v1dVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    mo3 mo3Var = v1dVar.m;
                                    int i8 = v1dVar.c;
                                    mo3Var.c(i8, i8, w1dVar2.a, w1dVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    v1dVar.q = uptimeMillis;
                                    v1dVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z2 = true;
                                z = true;
                                zf4.g(e, z2);
                                while (r2 < r0) {
                                }
                                v1dVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                v1dVar.g.set(false);
                                if (z3) {
                                }
                                throw th;
                            }
                        }
                        int length2 = x1dVarArr.length;
                        int i9 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (i9 < length2) {
                            x1d x1dVar3 = x1dVarArr[i9];
                            if (x1dVar3.c && ((w1dVar = x1dVar3.e) != null || !x1dVar3.i)) {
                                EGLSurface eGLSurface2 = x1dVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(v1dVar.i, v1dVar.l, x1dVar3.b, new int[]{12344}, 0);
                                    x1dVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (x1dVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(v1dVar.i, eGLSurface2, eGLSurface2, v1dVar.j)) {
                                    EGL14.eglSwapInterval(v1dVar.i, 0);
                                    if (EGL14.eglQuerySurface(v1dVar.i, x1dVar3.h, 12375, v1dVar.h, 0) && EGL14.eglQuerySurface(v1dVar.i, x1dVar3.h, 12374, v1dVar.h, r4)) {
                                        int i10 = x1dVar3.f;
                                        int[] iArr = v1dVar.h;
                                        int i11 = iArr[0];
                                        boolean z10 = (i10 == i11 && x1dVar3.g == iArr[r4]) ? false : r4;
                                        x1dVar3.f = i11;
                                        x1dVar3.g = iArr[r4];
                                        if (w1dVar == null) {
                                            if (x1dVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(v1dVar.i, x1dVar3.h) && x1dVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                x1dVar3.i = r4;
                                            }
                                        } else if (z10 || w1dVar.c || x1dVar3.j || x1dVar3.i || x1dVar3.k != v1dVar.r || x1dVar3.l != 1.0f) {
                                            mo3 mo3Var2 = v1dVar.m;
                                            if (w1dVar.c) {
                                                if (w1dVar.d) {
                                                    mo3 mo3Var3 = v1dVar.n;
                                                    mo3Var3.c(378, 378, w1dVar.a, w1dVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    mo3Var2 = mo3Var3;
                                                    z8 = true;
                                                } else {
                                                    mo3 mo3Var4 = v1dVar.o;
                                                    if (mo3Var4 == null) {
                                                        mo3Var4 = new mo3(v1dVar.a, 2);
                                                        mo3Var4.C = v1dVar.d;
                                                        v1dVar.o = mo3Var4;
                                                    }
                                                    mo3 mo3Var5 = mo3Var4;
                                                    int i12 = v1dVar.c;
                                                    mo3Var5.c(i12, i12, w1dVar.a, w1dVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    mo3Var2 = mo3Var5;
                                                    z9 = true;
                                                }
                                            }
                                            mo3Var2.d(1.0f, 0.0f, x1dVar3.f, x1dVar3.g);
                                            if (!EGL14.eglSwapBuffers(v1dVar.i, x1dVar3.h) && x1dVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            x1dVar3.i = false;
                                            x1dVar3.k = v1dVar.r;
                                            x1dVar3.l = 1.0f;
                                            x1dVar3.j = w1dVar.c;
                                            x1dVar3.d = true;
                                        }
                                    } else if (x1dVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (x1dVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r4 = 1;
                        }
                        v1dVar.g.set(false);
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
                v1dVar.g.set(false);
                return;
            default:
                x1d x1dVar4 = (x1d) this.b;
                y1d y1dVar = x1dVar4.a;
                if (y1dVar.e == x1dVar4) {
                    y1dVar.n = false;
                    y1dVar.a();
                    return;
                }
                return;
        }
    }
}
