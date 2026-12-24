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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hsc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0069, code lost:
    
        if ((r8 - r1.p) < (r12 ? 16 : 33)) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0288 A[Catch: all -> 0x02a1, TRY_LEAVE, TryCatch #0 {all -> 0x02a1, blocks: (B:47:0x0281, B:49:0x0288), top: B:46:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02ab  */
    /* JADX WARN: Type inference failed for: r5v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v30 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        View e;
        boolean z;
        boolean z2;
        q5d q5dVar;
        boolean z3 = true;
        ?? r5 = 1;
        q5d q5dVar2 = null;
        switch (this.a) {
            case 0:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 1:
                ((qsc) this.b).c();
                return;
            case 2:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 3:
                ctc ctcVar = (ctc) this.b;
                o94 o94Var = ctcVar.d;
                if (o94Var != null) {
                    TextureView textureView = ctcVar.n;
                    o94Var.y1();
                    if (textureView != null && textureView == o94Var.X) {
                        o94Var.y1();
                        o94Var.i1();
                        o94Var.q1(null);
                        o94Var.f1(0, 0);
                    }
                    ctcVar.d.s1(ctcVar.n);
                    ArrayList arrayList = ctcVar.P;
                    if (arrayList != null) {
                        ctcVar.j0(arrayList, ctcVar.Q);
                    } else {
                        boolean z4 = ctcVar.X;
                        Uri uri = ctcVar.T;
                        String str = ctcVar.V;
                        if (z4) {
                            ctcVar.k0(uri, str, ctcVar.U, ctcVar.W);
                        } else {
                            ctcVar.i0(uri, str);
                        }
                    }
                    ctcVar.g0();
                    return;
                }
                return;
            case 4:
                ctc ctcVar2 = (ctc) ((ex9) this.b).f;
                ctcVar2.d0.removeCallbacksAndMessages(null);
                ctcVar2.L.D(false, null);
                return;
            case 5:
                ((mtc) this.b).g = false;
                return;
            case 6:
                ((ttc) this.b).b();
                return;
            case 7:
                xtc xtcVar = (xtc) this.b;
                xtcVar.h = 0.0f;
                fn fnVar = xtcVar.b;
                if (fnVar != null) {
                    fnVar.u();
                    xtcVar.b = null;
                    return;
                }
                return;
            case 8:
                huc hucVar = (huc) this.b;
                b5c b5cVar = hucVar.L;
                if (hucVar.r) {
                    int l = hucVar.l(hucVar.x);
                    if (l == -1) {
                        return;
                    }
                    float f2 = hucVar.s;
                    float f3 = hucVar.E;
                    if (f2 != f3) {
                        hucVar.s = f3;
                        guc gucVar = hucVar.R;
                        if (gucVar != null) {
                            ((a01) gucVar).e(f3);
                        }
                    }
                    hucVar.r = false;
                    guc gucVar2 = hucVar.R;
                    if (gucVar2 != null) {
                        ((a01) gucVar2).b(l);
                    }
                    if (l == 0) {
                        hucVar.h = true;
                        hucVar.w = hucVar.y - hucVar.h(hucVar.d);
                    } else {
                        hucVar.n = true;
                        hucVar.w = hucVar.y - hucVar.h(hucVar.e);
                    }
                }
                if (hucVar.h) {
                    f = hucVar.d;
                } else if (!hucVar.n) {
                    return;
                } else {
                    f = hucVar.e;
                }
                hucVar.M.c();
                b5cVar.g(f, Math.round(Utilities.i(hucVar.a / 2500.0f, 12.0f, 2.0f)));
                b5cVar.f(hucVar.y, huc.j(), hucVar.k());
                b5cVar.d(hucVar.e(), false);
                hucVar.m();
                return;
            case 9:
                ((axc) this.b).c();
                return;
            case 10:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 11:
                ((yxc) this.b).a.y();
                return;
            case 12:
                ((zxc) this.b).a.y();
                return;
            case 13:
                hyc hycVar = ((xxc) this.b).b;
                hycVar.L0.e();
                yyc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                hycVar.Z.setCornerRadius(-1.0f);
                hycVar.d0.d.e();
                hycVar.e0.d.e();
                hycVar.c0.e();
                hycVar.b();
                hycVar.u0.d();
                yyc.T = false;
                hycVar.E0 = false;
                hyc.m1 = null;
                zyc.b();
                return;
            case 14:
                fyc fycVar = (fyc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!fycVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 15:
                uyc uycVar = (uyc) this.b;
                uycVar.e = false;
                HashMap hashMap = uycVar.a;
                ArrayList arrayList2 = uycVar.c;
                ArrayList arrayList3 = uycVar.b;
                if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                if (uycVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(uycVar, uycVar.d);
                }
                int i = 0;
                while (i < arrayList3.size()) {
                    tyc tycVar = (tyc) arrayList3.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            if (tycVar.a.equals(((tyc) arrayList2.get(i2)).a)) {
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
                    uycVar.addView((View) arrayList3.get(i3), o6f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    uycVar.removeView((View) arrayList2.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < uycVar.getChildCount(); i5++) {
                    tyc tycVar2 = (tyc) uycVar.getChildAt(i5);
                    hashMap.put(tycVar2.a, tycVar2);
                }
                arrayList3.clear();
                arrayList2.clear();
                uycVar.e = true;
                bm.h3(new hsc(uycVar, (byte) 15), 700L);
                Runnable runnable = uycVar.h;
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
                l2a l2aVar = (l2a) this.b;
                l2aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = l2aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    l2aVar.b.dispose();
                    l2aVar.b = null;
                }
                Surface surface = l2aVar.c;
                if (surface != null) {
                    surface.release();
                    l2aVar.c = null;
                    return;
                }
                return;
            case 19:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 20:
                TextView[] textViewArr = ((zzc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 21:
                TextView[] textViewArr2 = ((zzc) ((z12) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 22:
                d0d d0dVar = (d0d) this.b;
                if (d0dVar.getVisibility() == 0) {
                    d0dVar.a();
                    return;
                }
                return;
            case 23:
                n0d n0dVar = (n0d) this.b;
                n0dVar.e = Bitmap.createBitmap(n0dVar.getMeasuredWidth(), n0dVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(n0dVar.e).drawText(n0dVar.d, n0dVar.getMeasuredWidth() / 2, (int) ((n0dVar.getMeasuredHeight() / 2) - ((n0dVar.a.ascent() + n0dVar.a.descent()) / 2.0f)), n0dVar.a);
                n0dVar.postInvalidate();
                return;
            case 24:
                t1d t1dVar = (t1d) this.b;
                if (t1dVar.s0) {
                    return;
                }
                t1dVar.setVisibility(8);
                t1dVar.s();
                t1d t1dVar2 = t1dVar.a.h;
                if (t1dVar2 != null) {
                    bm.F2(t1dVar2);
                    zf4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 25:
                ((a4d) this.b).a();
                return;
            case 26:
                o4d o4dVar = (o4d) this.b;
                za zaVar = o4dVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                pmc s0 = o4dVar.j.s0();
                if ((s0 == null || s0.getScrollState() == 0) && (e = o4dVar.e(o4dVar.c.f3)) != null) {
                    cc6 cc6Var = o4dVar.c.f3;
                    cc6Var.getClass();
                    int i6 = new int[]{0, ni9.y(e) - cc6Var.E()}[1];
                    if (i6 != 0) {
                        o4dVar.c.C0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                es1 es1Var = (es1) this.b;
                t99 t99Var = (t99) es1Var.b;
                s99 s99Var = (s99) es1Var.c;
                if (s99Var != null) {
                    t99Var.a(s99Var);
                    t99Var.D = 0.0f;
                    es1Var.c = null;
                    es1Var.invalidate();
                    return;
                }
                return;
            case 28:
                p5d p5dVar = (p5d) this.b;
                r5d[] r5dVarArr = p5dVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        z = false;
                        z2 = true;
                    }
                    if (r5dVarArr.length != 0) {
                        if (p5dVar.m == null) {
                            try {
                                p5dVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z2 = true;
                                z = false;
                                try {
                                    zf4.g(e, z2);
                                    for (r5d r5dVar : r5dVarArr) {
                                        r5dVar.a.post(new hsc(r5dVar, (byte) 29));
                                    }
                                    p5dVar.g.set(false);
                                    if (!z) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    p5dVar.g.set(false);
                                    if (z3) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = r5dVarArr.length;
                        int i7 = 0;
                        boolean z5 = false;
                        boolean z6 = false;
                        while (i7 < length) {
                            r5d r5dVar2 = r5dVarArr[i7];
                            q5d q5dVar3 = r5dVar2.e;
                            if (r5dVar2.c && q5dVar3 != null) {
                                boolean z7 = q5dVar3.c;
                                z6 |= z7;
                                if (!z7) {
                                    q5dVar2 = q5dVar3;
                                }
                            }
                            i7++;
                            z5 |= (!r5dVar2.c || r5dVar2.d || q5dVar3 == null) ? false : true;
                        }
                        if (!z5) {
                            break;
                        }
                        Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = p5dVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                            p5dVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = p5dVar.i;
                            EGLSurface eGLSurface = p5dVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, p5dVar.j);
                            if (q5dVar2 != null) {
                                try {
                                    long j = p5dVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        no3 no3Var = p5dVar.m;
                                        int i8 = p5dVar.c;
                                        no3Var.c(i8, i8, q5dVar2.a, q5dVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        p5dVar.q = uptimeMillis;
                                        p5dVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z2 = true;
                                    z = true;
                                    zf4.g(e, z2);
                                    while (r3 < r0) {
                                    }
                                    p5dVar.g.set(false);
                                    if (!z) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    p5dVar.g.set(false);
                                    if (z3) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = r5dVarArr.length;
                            int i9 = 0;
                            boolean z8 = false;
                            boolean z9 = false;
                            while (i9 < length2) {
                                r5d r5dVar3 = r5dVarArr[i9];
                                if (r5dVar3.c && ((q5dVar = r5dVar3.e) != null || !r5dVar3.i)) {
                                    EGLSurface eGLSurface2 = r5dVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(p5dVar.i, p5dVar.l, r5dVar3.b, new int[]{12344}, 0);
                                        r5dVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (r5dVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(p5dVar.i, eGLSurface2, eGLSurface2, p5dVar.j)) {
                                        EGL14.eglSwapInterval(p5dVar.i, 0);
                                        if (EGL14.eglQuerySurface(p5dVar.i, r5dVar3.h, 12375, p5dVar.h, 0) && EGL14.eglQuerySurface(p5dVar.i, r5dVar3.h, 12374, p5dVar.h, r5)) {
                                            int i10 = r5dVar3.f;
                                            int[] iArr = p5dVar.h;
                                            int i11 = iArr[0];
                                            boolean z10 = (i10 == i11 && r5dVar3.g == iArr[r5]) ? false : r5;
                                            r5dVar3.f = i11;
                                            r5dVar3.g = iArr[r5];
                                            if (q5dVar == null) {
                                                if (r5dVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(p5dVar.i, r5dVar3.h) && r5dVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    r5dVar3.i = r5;
                                                }
                                            } else if (z10 || q5dVar.c || r5dVar3.j || r5dVar3.i || r5dVar3.k != p5dVar.r || r5dVar3.l != 1.0f) {
                                                no3 no3Var2 = p5dVar.m;
                                                if (q5dVar.c) {
                                                    if (q5dVar.d) {
                                                        no3 no3Var3 = p5dVar.n;
                                                        no3Var3.c(378, 378, q5dVar.a, q5dVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        no3Var2 = no3Var3;
                                                        z8 = true;
                                                    } else {
                                                        no3 no3Var4 = p5dVar.o;
                                                        if (no3Var4 == null) {
                                                            no3Var4 = new no3(p5dVar.a, 2);
                                                            no3Var4.C = p5dVar.d;
                                                            p5dVar.o = no3Var4;
                                                        }
                                                        no3 no3Var5 = no3Var4;
                                                        int i12 = p5dVar.c;
                                                        no3Var5.c(i12, i12, q5dVar.a, q5dVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        no3Var2 = no3Var5;
                                                        z9 = true;
                                                    }
                                                }
                                                no3Var2.d(1.0f, 0.0f, r5dVar3.f, r5dVar3.g);
                                                if (!EGL14.eglSwapBuffers(p5dVar.i, r5dVar3.h) && r5dVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                r5dVar3.i = false;
                                                r5dVar3.k = p5dVar.r;
                                                r5dVar3.l = 1.0f;
                                                r5dVar3.j = q5dVar.c;
                                                r5dVar3.d = true;
                                            }
                                        } else if (r5dVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (r5dVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r5 = 1;
                            }
                            p5dVar.g.set(false);
                        } catch (RuntimeException e5) {
                            e = e5;
                            z2 = true;
                            z = true;
                        } catch (Throwable th3) {
                            th = th3;
                            z3 = true;
                        }
                        Trace.endSection();
                        return;
                    }
                    p5dVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    z3 = false;
                }
                break;
            default:
                r5d r5dVar4 = (r5d) this.b;
                s5d s5dVar = r5dVar4.a;
                if (s5dVar.e == r5dVar4) {
                    s5dVar.n = false;
                    s5dVar.a();
                    return;
                }
                return;
        }
    }
}
