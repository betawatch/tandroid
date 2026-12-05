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
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nnc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nnc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x012a, code lost:
    
        if ((r8 - r1.p) < (r12 ? 16 : 33)) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0349 A[Catch: all -> 0x0362, TRY_LEAVE, TryCatch #1 {all -> 0x0362, blocks: (B:101:0x0342, B:103:0x0349), top: B:100:0x0342 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x036c  */
    /* JADX WARN: Type inference failed for: r6v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v26 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        boolean z;
        boolean z2;
        nzc nzcVar;
        byte b = 8;
        nzc nzcVar2 = null;
        boolean z3 = true;
        r6 = true;
        r6 = true;
        boolean z4 = true;
        ?? r6 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                ((qnc) this.b).a();
                return;
            case 1:
                unc uncVar = (unc) this.b;
                uncVar.h = 0.0f;
                tm tmVar = uncVar.b;
                if (tmVar != null) {
                    tmVar.u();
                    uncVar.b = null;
                    return;
                }
                return;
            case 2:
                ((yqc) this.b).c();
                return;
            case 3:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 4:
                ((vrc) this.b).a.y();
                return;
            case 5:
                ((wrc) this.b).a.y();
                return;
            case 6:
                esc escVar = ((urc) this.b).b;
                escVar.L0.e();
                vsc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                escVar.Z.setCornerRadius(-1.0f);
                escVar.d0.d.e();
                escVar.e0.d.e();
                escVar.c0.e();
                escVar.b();
                escVar.u0.d();
                vsc.T = false;
                escVar.E0 = false;
                esc.m1 = null;
                wsc.c();
                return;
            case 7:
                csc cscVar = (csc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!cscVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 8:
                rsc rscVar = (rsc) this.b;
                rscVar.e = false;
                HashMap hashMap = rscVar.a;
                ArrayList arrayList = rscVar.c;
                ArrayList arrayList2 = rscVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (rscVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(rscVar, rscVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    qsc qscVar = (qsc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (qscVar.a.equals(((qsc) arrayList.get(i3)).a)) {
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
                    rscVar.addView((View) arrayList2.get(i4), j0f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    rscVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < rscVar.getChildCount()) {
                    qsc qscVar2 = (qsc) rscVar.getChildAt(i);
                    hashMap.put(qscVar2.a, qscVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                rscVar.e = true;
                pl.f3(new nnc(rscVar, b), 700L);
                Runnable runnable = rscVar.h;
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
                ky9 ky9Var = (ky9) this.b;
                ky9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = ky9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    ky9Var.b.dispose();
                    ky9Var.b = null;
                }
                Surface surface = ky9Var.c;
                if (surface != null) {
                    surface.release();
                    ky9Var.c = null;
                    return;
                }
                return;
            case 12:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 13:
                TextView[] textViewArr = ((wtc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 14:
                TextView[] textViewArr2 = ((wtc) ((b22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 15:
                auc aucVar = (auc) this.b;
                if (aucVar.getVisibility() == 0) {
                    aucVar.a();
                    return;
                }
                return;
            case 16:
                juc jucVar = (juc) this.b;
                jucVar.e = Bitmap.createBitmap(jucVar.getMeasuredWidth(), jucVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(jucVar.e).drawText(jucVar.d, jucVar.getMeasuredWidth() / 2, (int) ((jucVar.getMeasuredHeight() / 2) - ((jucVar.a.ascent() + jucVar.a.descent()) / 2.0f)), jucVar.a);
                jucVar.postInvalidate();
                return;
            case 17:
                ovc ovcVar = (ovc) this.b;
                if (ovcVar.s0) {
                    return;
                }
                ovcVar.setVisibility(8);
                ovcVar.s();
                ovc ovcVar2 = ovcVar.a.h;
                if (ovcVar2 != null) {
                    pl.D2(ovcVar2);
                    ef4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 18:
                ((xxc) this.b).a();
                return;
            case 19:
                lyc lycVar = (lyc) this.b;
                wa waVar = lycVar.c;
                if (waVar == null || waVar.getScrollState() != 0) {
                    return;
                }
                fhc r0 = lycVar.j.r0();
                if ((r0 == null || r0.getScrollState() == 0) && (e = lycVar.e(lycVar.c.f3)) != null) {
                    g96 g96Var = lycVar.c.f3;
                    g96Var.getClass();
                    int i6 = new int[]{0, fe9.y(e) - g96Var.E()}[1];
                    if (i6 != 0) {
                        lycVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                xo4 xo4Var = (xo4) this.b;
                l59 l59Var = (l59) xo4Var.b;
                k59 k59Var = (k59) xo4Var.c;
                if (k59Var != null) {
                    l59Var.a(k59Var);
                    l59Var.D = 0.0f;
                    xo4Var.c = null;
                    xo4Var.invalidate();
                    return;
                }
                return;
            case 21:
                mzc mzcVar = (mzc) this.b;
                ozc[] ozcVarArr = mzcVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        z = false;
                        z2 = true;
                    }
                    if (ozcVarArr.length != 0) {
                        if (mzcVar.m == null) {
                            try {
                                mzcVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z2 = true;
                                z = false;
                                try {
                                    ef4.g(e, z2);
                                    for (ozc ozcVar : ozcVarArr) {
                                        ozcVar.a.post(new nnc(ozcVar, (byte) 22));
                                    }
                                    mzcVar.g.set(false);
                                    if (!z) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    mzcVar.g.set(false);
                                    if (z3) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = ozcVarArr.length;
                        int i7 = 0;
                        boolean z5 = false;
                        boolean z6 = false;
                        while (i7 < length) {
                            ozc ozcVar2 = ozcVarArr[i7];
                            nzc nzcVar3 = ozcVar2.e;
                            if (ozcVar2.c && nzcVar3 != null) {
                                boolean z7 = nzcVar3.c;
                                z6 |= z7;
                                if (!z7) {
                                    nzcVar2 = nzcVar3;
                                }
                            }
                            i7++;
                            z5 |= (!ozcVar2.c || ozcVar2.d || nzcVar3 == null) ? false : true;
                        }
                        if (!z5) {
                            break;
                        }
                        Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = mzcVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                            mzcVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = mzcVar.i;
                            EGLSurface eGLSurface = mzcVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, mzcVar.j);
                            if (nzcVar2 != null) {
                                try {
                                    long j = mzcVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        rn3 rn3Var = mzcVar.m;
                                        int i8 = mzcVar.c;
                                        rn3Var.c(i8, i8, nzcVar2.a, nzcVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        mzcVar.q = uptimeMillis;
                                        mzcVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z2 = true;
                                    z = true;
                                    ef4.g(e, z2);
                                    while (r3 < r0) {
                                    }
                                    mzcVar.g.set(false);
                                    if (!z) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    mzcVar.g.set(false);
                                    if (z3) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = ozcVarArr.length;
                            int i9 = 0;
                            boolean z8 = false;
                            boolean z9 = false;
                            while (i9 < length2) {
                                ozc ozcVar3 = ozcVarArr[i9];
                                if (ozcVar3.c && ((nzcVar = ozcVar3.e) != null || !ozcVar3.i)) {
                                    EGLSurface eGLSurface2 = ozcVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(mzcVar.i, mzcVar.l, ozcVar3.b, new int[]{12344}, 0);
                                        ozcVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (ozcVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(mzcVar.i, eGLSurface2, eGLSurface2, mzcVar.j)) {
                                        EGL14.eglSwapInterval(mzcVar.i, 0);
                                        if (EGL14.eglQuerySurface(mzcVar.i, ozcVar3.h, 12375, mzcVar.h, 0) && EGL14.eglQuerySurface(mzcVar.i, ozcVar3.h, 12374, mzcVar.h, r6)) {
                                            int i10 = ozcVar3.f;
                                            int[] iArr = mzcVar.h;
                                            int i11 = iArr[0];
                                            boolean z10 = (i10 == i11 && ozcVar3.g == iArr[r6]) ? false : r6;
                                            ozcVar3.f = i11;
                                            ozcVar3.g = iArr[r6];
                                            if (nzcVar == null) {
                                                if (ozcVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(mzcVar.i, ozcVar3.h) && ozcVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    ozcVar3.i = r6;
                                                }
                                            } else if (z10 || nzcVar.c || ozcVar3.j || ozcVar3.i || ozcVar3.k != mzcVar.r || ozcVar3.l != 1.0f) {
                                                rn3 rn3Var2 = mzcVar.m;
                                                if (nzcVar.c) {
                                                    if (nzcVar.d) {
                                                        rn3 rn3Var3 = mzcVar.n;
                                                        rn3Var3.c(378, 378, nzcVar.a, nzcVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        rn3Var2 = rn3Var3;
                                                        z8 = true;
                                                    } else {
                                                        rn3 rn3Var4 = mzcVar.o;
                                                        if (rn3Var4 == null) {
                                                            rn3Var4 = new rn3(mzcVar.a, 2);
                                                            rn3Var4.C = mzcVar.d;
                                                            mzcVar.o = rn3Var4;
                                                        }
                                                        rn3 rn3Var5 = rn3Var4;
                                                        int i12 = mzcVar.c;
                                                        rn3Var5.c(i12, i12, nzcVar.a, nzcVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        rn3Var2 = rn3Var5;
                                                        z9 = true;
                                                    }
                                                }
                                                rn3Var2.d(1.0f, 0.0f, ozcVar3.f, ozcVar3.g);
                                                if (!EGL14.eglSwapBuffers(mzcVar.i, ozcVar3.h) && ozcVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                ozcVar3.i = false;
                                                ozcVar3.k = mzcVar.r;
                                                ozcVar3.l = 1.0f;
                                                ozcVar3.j = nzcVar.c;
                                                ozcVar3.d = true;
                                            }
                                        } else if (ozcVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (ozcVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r6 = 1;
                            }
                            mzcVar.g.set(false);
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
                    mzcVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    z3 = false;
                }
                break;
            case 22:
                ozc ozcVar4 = (ozc) this.b;
                pzc pzcVar = ozcVar4.a;
                if (pzcVar.e == ozcVar4) {
                    pzcVar.n = false;
                    pzcVar.a();
                    return;
                }
                return;
            case 23:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 24:
                e1d e1dVar = (e1d) this.b;
                boolean z11 = e1dVar.h != -1;
                if (!z11 && !e1dVar.s) {
                    e1dVar.c = e1dVar.c();
                    e1dVar.d = 0.0f;
                }
                if (!z11 && !e1dVar.s && e1dVar.e <= 1.001f) {
                    z4 = false;
                }
                swc swcVar = e1dVar.b;
                float f = e1dVar.c;
                float f2 = e1dVar.d;
                swcVar.r = f;
                swcVar.s = f2;
                swcVar.w = z4;
                swcVar.x = z4;
                return;
            case 25:
                j1d j1dVar = (j1d) this.b;
                j1dVar.removeSelfFromStack();
                Runnable runnable2 = j1dVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 26:
                ((aj) this.b).requestLayout();
                return;
            case 27:
                ((u2d) this.b).Z();
                return;
            case 28:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (i3d.a.matcher(str).matches()) {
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
                    ef4.g(th5, true);
                    return;
                }
            default:
                ((WallpapersListActivity) this.b).E0(false);
                return;
        }
    }
}
