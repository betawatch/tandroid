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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class unc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ unc(Object obj, byte b) {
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
        uzc uzcVar;
        byte b = 8;
        uzc uzcVar2 = null;
        boolean z3 = true;
        r6 = true;
        r6 = true;
        boolean z4 = true;
        ?? r6 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                ((xnc) this.b).a();
                return;
            case 1:
                boc bocVar = (boc) this.b;
                bocVar.h = 0.0f;
                ym ymVar = bocVar.b;
                if (ymVar != null) {
                    ymVar.u();
                    bocVar.b = null;
                    return;
                }
                return;
            case 2:
                ((frc) this.b).c();
                return;
            case 3:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 4:
                ((dsc) this.b).a.y();
                return;
            case 5:
                ((esc) this.b).a.y();
                return;
            case 6:
                msc mscVar = ((csc) this.b).b;
                mscVar.L0.e();
                dtc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                mscVar.Z.setCornerRadius(-1.0f);
                mscVar.d0.d.e();
                mscVar.e0.d.e();
                mscVar.c0.e();
                mscVar.b();
                mscVar.u0.d();
                dtc.T = false;
                mscVar.E0 = false;
                msc.m1 = null;
                etc.c();
                return;
            case 7:
                ksc kscVar = (ksc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!kscVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 8:
                zsc zscVar = (zsc) this.b;
                zscVar.e = false;
                HashMap hashMap = zscVar.a;
                ArrayList arrayList = zscVar.c;
                ArrayList arrayList2 = zscVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (zscVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(zscVar, zscVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    ysc yscVar = (ysc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (yscVar.a.equals(((ysc) arrayList.get(i3)).a)) {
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
                    zscVar.addView((View) arrayList2.get(i4), n0f.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    zscVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < zscVar.getChildCount()) {
                    ysc yscVar2 = (ysc) zscVar.getChildAt(i);
                    hashMap.put(yscVar2.a, yscVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                zscVar.e = true;
                ul.f3(new unc(zscVar, b), 700L);
                Runnable runnable = zscVar.h;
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
                vy9 vy9Var = (vy9) this.b;
                vy9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = vy9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    vy9Var.b.dispose();
                    vy9Var.b = null;
                }
                Surface surface = vy9Var.c;
                if (surface != null) {
                    surface.release();
                    vy9Var.c = null;
                    return;
                }
                return;
            case 12:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 13:
                TextView[] textViewArr = ((duc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 14:
                TextView[] textViewArr2 = ((duc) ((g22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 15:
                huc hucVar = (huc) this.b;
                if (hucVar.getVisibility() == 0) {
                    hucVar.a();
                    return;
                }
                return;
            case 16:
                quc qucVar = (quc) this.b;
                qucVar.e = Bitmap.createBitmap(qucVar.getMeasuredWidth(), qucVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(qucVar.e).drawText(qucVar.d, qucVar.getMeasuredWidth() / 2, (int) ((qucVar.getMeasuredHeight() / 2) - ((qucVar.a.ascent() + qucVar.a.descent()) / 2.0f)), qucVar.a);
                qucVar.postInvalidate();
                return;
            case 17:
                vvc vvcVar = (vvc) this.b;
                if (vvcVar.s0) {
                    return;
                }
                vvcVar.setVisibility(8);
                vvcVar.s();
                vvc vvcVar2 = vvcVar.a.h;
                if (vvcVar2 != null) {
                    ul.D2(vvcVar2);
                    if4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 18:
                ((eyc) this.b).a();
                return;
            case 19:
                syc sycVar = (syc) this.b;
                ya yaVar = sycVar.c;
                if (yaVar == null || yaVar.getScrollState() != 0) {
                    return;
                }
                mhc r0 = sycVar.j.r0();
                if ((r0 == null || r0.getScrollState() == 0) && (e = sycVar.e(sycVar.c.g3)) != null) {
                    l96 l96Var = sycVar.c.g3;
                    l96Var.getClass();
                    int i6 = new int[]{0, pe9.y(e) - l96Var.E()}[1];
                    if (i6 != 0) {
                        sycVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                yo4 yo4Var = (yo4) this.b;
                u59 u59Var = (u59) yo4Var.b;
                t59 t59Var = (t59) yo4Var.c;
                if (t59Var != null) {
                    u59Var.a(t59Var);
                    u59Var.D = 0.0f;
                    yo4Var.c = null;
                    yo4Var.invalidate();
                    return;
                }
                return;
            case 21:
                tzc tzcVar = (tzc) this.b;
                vzc[] vzcVarArr = tzcVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        z = false;
                        z2 = true;
                    }
                    if (vzcVarArr.length != 0) {
                        if (tzcVar.m == null) {
                            try {
                                tzcVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z2 = true;
                                z = false;
                                try {
                                    if4.g(e, z2);
                                    for (vzc vzcVar : vzcVarArr) {
                                        vzcVar.a.post(new unc(vzcVar, (byte) 22));
                                    }
                                    tzcVar.g.set(false);
                                    if (!z) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    tzcVar.g.set(false);
                                    if (z3) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = vzcVarArr.length;
                        int i7 = 0;
                        boolean z5 = false;
                        boolean z6 = false;
                        while (i7 < length) {
                            vzc vzcVar2 = vzcVarArr[i7];
                            uzc uzcVar3 = vzcVar2.e;
                            if (vzcVar2.c && uzcVar3 != null) {
                                boolean z7 = uzcVar3.c;
                                z6 |= z7;
                                if (!z7) {
                                    uzcVar2 = uzcVar3;
                                }
                            }
                            i7++;
                            z5 |= (!vzcVar2.c || vzcVar2.d || uzcVar3 == null) ? false : true;
                        }
                        if (!z5) {
                            break;
                        }
                        Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = tzcVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r10) / 1000.0f);
                            tzcVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = tzcVar.i;
                            EGLSurface eGLSurface = tzcVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, tzcVar.j);
                            if (uzcVar2 != null) {
                                try {
                                    long j = tzcVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        xn3 xn3Var = tzcVar.m;
                                        int i8 = tzcVar.c;
                                        xn3Var.c(i8, i8, uzcVar2.a, uzcVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        tzcVar.q = uptimeMillis;
                                        tzcVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z2 = true;
                                    z = true;
                                    if4.g(e, z2);
                                    while (r3 < r0) {
                                    }
                                    tzcVar.g.set(false);
                                    if (!z) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    tzcVar.g.set(false);
                                    if (z3) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = vzcVarArr.length;
                            int i9 = 0;
                            boolean z8 = false;
                            boolean z9 = false;
                            while (i9 < length2) {
                                vzc vzcVar3 = vzcVarArr[i9];
                                if (vzcVar3.c && ((uzcVar = vzcVar3.e) != null || !vzcVar3.i)) {
                                    EGLSurface eGLSurface2 = vzcVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(tzcVar.i, tzcVar.l, vzcVar3.b, new int[]{12344}, 0);
                                        vzcVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (vzcVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(tzcVar.i, eGLSurface2, eGLSurface2, tzcVar.j)) {
                                        EGL14.eglSwapInterval(tzcVar.i, 0);
                                        if (EGL14.eglQuerySurface(tzcVar.i, vzcVar3.h, 12375, tzcVar.h, 0) && EGL14.eglQuerySurface(tzcVar.i, vzcVar3.h, 12374, tzcVar.h, r6)) {
                                            int i10 = vzcVar3.f;
                                            int[] iArr = tzcVar.h;
                                            int i11 = iArr[0];
                                            boolean z10 = (i10 == i11 && vzcVar3.g == iArr[r6]) ? false : r6;
                                            vzcVar3.f = i11;
                                            vzcVar3.g = iArr[r6];
                                            if (uzcVar == null) {
                                                if (vzcVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(tzcVar.i, vzcVar3.h) && vzcVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    vzcVar3.i = r6;
                                                }
                                            } else if (z10 || uzcVar.c || vzcVar3.j || vzcVar3.i || vzcVar3.k != tzcVar.r || vzcVar3.l != 1.0f) {
                                                xn3 xn3Var2 = tzcVar.m;
                                                if (uzcVar.c) {
                                                    if (uzcVar.d) {
                                                        xn3 xn3Var3 = tzcVar.n;
                                                        xn3Var3.c(378, 378, uzcVar.a, uzcVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        xn3Var2 = xn3Var3;
                                                        z8 = true;
                                                    } else {
                                                        xn3 xn3Var4 = tzcVar.o;
                                                        if (xn3Var4 == null) {
                                                            xn3Var4 = new xn3(tzcVar.a, 2);
                                                            xn3Var4.C = tzcVar.d;
                                                            tzcVar.o = xn3Var4;
                                                        }
                                                        xn3 xn3Var5 = xn3Var4;
                                                        int i12 = tzcVar.c;
                                                        xn3Var5.c(i12, i12, uzcVar.a, uzcVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        xn3Var2 = xn3Var5;
                                                        z9 = true;
                                                    }
                                                }
                                                xn3Var2.d(1.0f, 0.0f, vzcVar3.f, vzcVar3.g);
                                                if (!EGL14.eglSwapBuffers(tzcVar.i, vzcVar3.h) && vzcVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                vzcVar3.i = false;
                                                vzcVar3.k = tzcVar.r;
                                                vzcVar3.l = 1.0f;
                                                vzcVar3.j = uzcVar.c;
                                                vzcVar3.d = true;
                                            }
                                        } else if (vzcVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (vzcVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r6 = 1;
                            }
                            tzcVar.g.set(false);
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
                    tzcVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    z3 = false;
                }
                break;
            case 22:
                vzc vzcVar4 = (vzc) this.b;
                wzc wzcVar = vzcVar4.a;
                if (wzcVar.e == vzcVar4) {
                    wzcVar.n = false;
                    wzcVar.a();
                    return;
                }
                return;
            case 23:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 24:
                l1d l1dVar = (l1d) this.b;
                boolean z11 = l1dVar.h != -1;
                if (!z11 && !l1dVar.s) {
                    l1dVar.c = l1dVar.c();
                    l1dVar.d = 0.0f;
                }
                if (!z11 && !l1dVar.s && l1dVar.e <= 1.001f) {
                    z4 = false;
                }
                zwc zwcVar = l1dVar.b;
                float f = l1dVar.c;
                float f2 = l1dVar.d;
                zwcVar.r = f;
                zwcVar.s = f2;
                zwcVar.w = z4;
                zwcVar.x = z4;
                return;
            case 25:
                q1d q1dVar = (q1d) this.b;
                q1dVar.removeSelfFromStack();
                Runnable runnable2 = q1dVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 26:
                ((gj) this.b).requestLayout();
                return;
            case 27:
                ((b3d) this.b).Z();
                return;
            case 28:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (p3d.a.matcher(str).matches()) {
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
                    if4.g(th5, true);
                    return;
                }
            default:
                ((WallpapersListActivity) this.b).E0(false);
                return;
        }
    }
}
