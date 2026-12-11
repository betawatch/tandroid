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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class jnc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jnc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b7, code lost:
    
        if ((r8 - r1.p) < (r12 ? 16 : 33)) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d6 A[Catch: all -> 0x02ef, TRY_LEAVE, TryCatch #6 {all -> 0x02ef, blocks: (B:70:0x02cf, B:72:0x02d6), top: B:69:0x02cf }] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02f9  */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v39 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        boolean z;
        boolean z2;
        e0d e0dVar;
        boolean z3 = true;
        r4 = true;
        r4 = true;
        boolean z4 = true;
        ?? r4 = 1;
        e0d e0dVar2 = null;
        switch (this.a) {
            case 0:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 1:
                tnc tncVar = (tnc) this.b;
                a94 a94Var = tncVar.d;
                if (a94Var != null) {
                    TextureView textureView = tncVar.n;
                    a94Var.y1();
                    if (textureView != null && textureView == a94Var.X) {
                        a94Var.y1();
                        a94Var.i1();
                        a94Var.q1(null);
                        a94Var.f1(0, 0);
                    }
                    tncVar.d.s1(tncVar.n);
                    ArrayList arrayList = tncVar.O;
                    if (arrayList != null) {
                        tncVar.j0(arrayList, tncVar.P);
                    } else {
                        boolean z5 = tncVar.W;
                        Uri uri = tncVar.S;
                        String str = tncVar.U;
                        if (z5) {
                            tncVar.k0(uri, str, tncVar.T, tncVar.V);
                        } else {
                            tncVar.i0(uri, str);
                        }
                    }
                    tncVar.g0();
                    return;
                }
                return;
            case 2:
                tnc tncVar2 = (tnc) ((yt9) this.b).f;
                tncVar2.c0.removeCallbacksAndMessages(null);
                tncVar2.L.r(false, null);
                return;
            case 3:
                ((boc) this.b).g = false;
                return;
            case 4:
                ((hoc) this.b).a();
                return;
            case 5:
                loc locVar = (loc) this.b;
                locVar.h = 0.0f;
                en enVar = locVar.b;
                if (enVar != null) {
                    enVar.u();
                    locVar.b = null;
                    return;
                }
                return;
            case 6:
                ((orc) this.b).c();
                return;
            case 7:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 8:
                ((msc) this.b).a.y();
                return;
            case 9:
                ((nsc) this.b).a.y();
                return;
            case 10:
                vsc vscVar = ((lsc) this.b).b;
                vscVar.L0.e();
                mtc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                vscVar.Z.setCornerRadius(-1.0f);
                vscVar.d0.d.e();
                vscVar.e0.d.e();
                vscVar.c0.e();
                vscVar.b();
                vscVar.u0.d();
                mtc.T = false;
                vscVar.E0 = false;
                vsc.m1 = null;
                ntc.c();
                return;
            case 11:
                tsc tscVar = (tsc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!tscVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 12:
                itc itcVar = (itc) this.b;
                itcVar.e = false;
                HashMap hashMap = itcVar.a;
                ArrayList arrayList2 = itcVar.c;
                ArrayList arrayList3 = itcVar.b;
                if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                if (itcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(itcVar, itcVar.d);
                }
                int i = 0;
                while (i < arrayList3.size()) {
                    htc htcVar = (htc) arrayList3.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (htcVar.a.equals(((htc) arrayList2.get(i2)).a)) {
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
                    itcVar.addView((View) arrayList3.get(i3), b1f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    itcVar.removeView((View) arrayList2.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < itcVar.getChildCount(); i5++) {
                    htc htcVar2 = (htc) itcVar.getChildAt(i5);
                    hashMap.put(htcVar2.a, htcVar2);
                }
                arrayList3.clear();
                arrayList2.clear();
                itcVar.e = true;
                am.g3(new jnc(itcVar, (byte) 12), 700L);
                Runnable runnable = itcVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 13:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 14:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 15:
                hz9 hz9Var = (hz9) this.b;
                hz9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = hz9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    hz9Var.b.dispose();
                    hz9Var.b = null;
                }
                Surface surface = hz9Var.c;
                if (surface != null) {
                    surface.release();
                    hz9Var.c = null;
                    return;
                }
                return;
            case 16:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 17:
                TextView[] textViewArr = ((muc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 18:
                TextView[] textViewArr2 = ((muc) ((g22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 19:
                quc qucVar = (quc) this.b;
                if (qucVar.getVisibility() == 0) {
                    qucVar.a();
                    return;
                }
                return;
            case 20:
                zuc zucVar = (zuc) this.b;
                zucVar.e = Bitmap.createBitmap(zucVar.getMeasuredWidth(), zucVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(zucVar.e).drawText(zucVar.d, zucVar.getMeasuredWidth() / 2, (int) ((zucVar.getMeasuredHeight() / 2) - ((zucVar.a.ascent() + zucVar.a.descent()) / 2.0f)), zucVar.a);
                zucVar.postInvalidate();
                return;
            case 21:
                gwc gwcVar = (gwc) this.b;
                if (gwcVar.s0) {
                    return;
                }
                gwcVar.setVisibility(8);
                gwcVar.s();
                gwc gwcVar2 = gwcVar.a.h;
                if (gwcVar2 != null) {
                    am.E2(gwcVar2);
                    lf4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 22:
                ((pyc) this.b).a();
                return;
            case 23:
                dzc dzcVar = (dzc) this.b;
                ya yaVar = dzcVar.c;
                if (yaVar == null || yaVar.getScrollState() != 0) {
                    return;
                }
                whc s0 = dzcVar.j.s0();
                if ((s0 == null || s0.getScrollState() == 0) && (e = dzcVar.e(dzcVar.c.g3)) != null) {
                    pa6 pa6Var = dzcVar.c.g3;
                    pa6Var.getClass();
                    int i6 = new int[]{0, kf9.y(e) - pa6Var.E()}[1];
                    if (i6 != 0) {
                        dzcVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                cp4 cp4Var = (cp4) this.b;
                r69 r69Var = (r69) cp4Var.b;
                q69 q69Var = (q69) cp4Var.c;
                if (q69Var != null) {
                    r69Var.a(q69Var);
                    r69Var.D = 0.0f;
                    cp4Var.c = null;
                    cp4Var.invalidate();
                    return;
                }
                return;
            case 25:
                d0d d0dVar = (d0d) this.b;
                f0d[] f0dVarArr = d0dVar.f;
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
                if (f0dVarArr.length != 0) {
                    if (d0dVar.m == null) {
                        try {
                            d0dVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z2 = true;
                            z = false;
                            try {
                                lf4.g(e, z2);
                                for (f0d f0dVar : f0dVarArr) {
                                    f0dVar.a.post(new jnc(f0dVar, (byte) 26));
                                }
                                d0dVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = z;
                                d0dVar.g.set(false);
                                if (z3) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = f0dVarArr.length;
                    int i7 = 0;
                    boolean z6 = false;
                    boolean z7 = false;
                    while (i7 < length) {
                        f0d f0dVar2 = f0dVarArr[i7];
                        e0d e0dVar3 = f0dVar2.e;
                        if (f0dVar2.c && e0dVar3 != null) {
                            boolean z8 = e0dVar3.c;
                            z7 |= z8;
                            if (!z8) {
                                e0dVar2 = e0dVar3;
                            }
                        }
                        i7++;
                        z6 |= (!f0dVar2.c || f0dVar2.d || e0dVar3 == null) ? false : true;
                    }
                    if (!z6) {
                        break;
                    }
                    Trace.beginSection(z7 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = d0dVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                        d0dVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = d0dVar.i;
                        EGLSurface eGLSurface = d0dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, d0dVar.j);
                        if (e0dVar2 != null) {
                            try {
                                long j = d0dVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    zn3 zn3Var = d0dVar.m;
                                    int i8 = d0dVar.c;
                                    zn3Var.c(i8, i8, e0dVar2.a, e0dVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    d0dVar.q = uptimeMillis;
                                    d0dVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z2 = true;
                                z = true;
                                lf4.g(e, z2);
                                while (r2 < r0) {
                                }
                                d0dVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                d0dVar.g.set(false);
                                if (z3) {
                                }
                                throw th;
                            }
                        }
                        int length2 = f0dVarArr.length;
                        int i9 = 0;
                        boolean z9 = false;
                        boolean z10 = false;
                        while (i9 < length2) {
                            f0d f0dVar3 = f0dVarArr[i9];
                            if (f0dVar3.c && ((e0dVar = f0dVar3.e) != null || !f0dVar3.i)) {
                                EGLSurface eGLSurface2 = f0dVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(d0dVar.i, d0dVar.l, f0dVar3.b, new int[]{12344}, 0);
                                    f0dVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (f0dVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(d0dVar.i, eGLSurface2, eGLSurface2, d0dVar.j)) {
                                    EGL14.eglSwapInterval(d0dVar.i, 0);
                                    if (EGL14.eglQuerySurface(d0dVar.i, f0dVar3.h, 12375, d0dVar.h, 0) && EGL14.eglQuerySurface(d0dVar.i, f0dVar3.h, 12374, d0dVar.h, r4)) {
                                        int i10 = f0dVar3.f;
                                        int[] iArr = d0dVar.h;
                                        int i11 = iArr[0];
                                        boolean z11 = (i10 == i11 && f0dVar3.g == iArr[r4]) ? false : r4;
                                        f0dVar3.f = i11;
                                        f0dVar3.g = iArr[r4];
                                        if (e0dVar == null) {
                                            if (f0dVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(d0dVar.i, f0dVar3.h) && f0dVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                f0dVar3.i = r4;
                                            }
                                        } else if (z11 || e0dVar.c || f0dVar3.j || f0dVar3.i || f0dVar3.k != d0dVar.r || f0dVar3.l != 1.0f) {
                                            zn3 zn3Var2 = d0dVar.m;
                                            if (e0dVar.c) {
                                                if (e0dVar.d) {
                                                    zn3 zn3Var3 = d0dVar.n;
                                                    zn3Var3.c(378, 378, e0dVar.a, e0dVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    zn3Var2 = zn3Var3;
                                                    z9 = true;
                                                } else {
                                                    zn3 zn3Var4 = d0dVar.o;
                                                    if (zn3Var4 == null) {
                                                        zn3Var4 = new zn3(d0dVar.a, 2);
                                                        zn3Var4.C = d0dVar.d;
                                                        d0dVar.o = zn3Var4;
                                                    }
                                                    zn3 zn3Var5 = zn3Var4;
                                                    int i12 = d0dVar.c;
                                                    zn3Var5.c(i12, i12, e0dVar.a, e0dVar.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    zn3Var2 = zn3Var5;
                                                    z10 = true;
                                                }
                                            }
                                            zn3Var2.d(1.0f, 0.0f, f0dVar3.f, f0dVar3.g);
                                            if (!EGL14.eglSwapBuffers(d0dVar.i, f0dVar3.h) && f0dVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            f0dVar3.i = false;
                                            f0dVar3.k = d0dVar.r;
                                            f0dVar3.l = 1.0f;
                                            f0dVar3.j = e0dVar.c;
                                            f0dVar3.d = true;
                                        }
                                    } else if (f0dVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (f0dVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r4 = 1;
                        }
                        d0dVar.g.set(false);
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
                d0dVar.g.set(false);
                return;
            case 26:
                f0d f0dVar4 = (f0d) this.b;
                g0d g0dVar = f0dVar4.a;
                if (g0dVar.e == f0dVar4) {
                    g0dVar.n = false;
                    g0dVar.a();
                    return;
                }
                return;
            case 27:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 28:
                v1d v1dVar = (v1d) this.b;
                boolean z12 = v1dVar.h != -1;
                if (!z12 && !v1dVar.s) {
                    v1dVar.c = v1dVar.c();
                    v1dVar.d = 0.0f;
                }
                if (!z12 && !v1dVar.s && v1dVar.e <= 1.001f) {
                    z4 = false;
                }
                jxc jxcVar = v1dVar.b;
                float f = v1dVar.c;
                float f2 = v1dVar.d;
                jxcVar.r = f;
                jxcVar.s = f2;
                jxcVar.w = z4;
                jxcVar.x = z4;
                return;
            default:
                a2d a2dVar = (a2d) this.b;
                a2dVar.removeSelfFromStack();
                Runnable runnable2 = a2dVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
