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
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hqc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x01ee, code lost:
    
        if ((r10 - r1.p) < (r14 ? 16 : 33)) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x040b A[Catch: all -> 0x0424, TRY_LEAVE, TryCatch #2 {all -> 0x0424, blocks: (B:133:0x0404, B:135:0x040b), top: B:132:0x0404 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x042e  */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        ?? r16;
        boolean z;
        wxc wxcVar;
        wxc wxcVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z2 = true;
        ?? r7 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                ((iqc) this.b).a.y();
                return;
            case 1:
                qqc qqcVar = ((fqc) this.b).b;
                qqcVar.L0.e();
                hrc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                qqcVar.Z.setCornerRadius(-1.0f);
                qqcVar.d0.d.e();
                qqcVar.e0.d.e();
                qqcVar.c0.e();
                qqcVar.b();
                qqcVar.u0.d();
                hrc.T = false;
                qqcVar.E0 = false;
                qqc.m1 = null;
                irc.c();
                return;
            case 2:
                oqc oqcVar = (oqc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!oqcVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 3:
                drc drcVar = (drc) this.b;
                drcVar.e = false;
                HashMap hashMap = drcVar.a;
                ArrayList arrayList = drcVar.c;
                ArrayList arrayList2 = drcVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (drcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(drcVar, drcVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    crc crcVar = (crc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (crcVar.a.equals(((crc) arrayList.get(i3)).a)) {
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
                    drcVar.addView((View) arrayList2.get(i4), sye.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    drcVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < drcVar.getChildCount()) {
                    crc crcVar2 = (crc) drcVar.getChildAt(i);
                    hashMap.put(crcVar2.a, crcVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                drcVar.e = true;
                pl.f3(new hqc(drcVar, (byte) 3), 700L);
                Runnable runnable = drcVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 5:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 6:
                cx9 cx9Var = (cx9) this.b;
                cx9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = cx9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    cx9Var.b.dispose();
                    cx9Var.b = null;
                }
                Surface surface = cx9Var.c;
                if (surface != null) {
                    surface.release();
                    cx9Var.c = null;
                    return;
                }
                return;
            case 7:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 8:
                TextView[] textViewArr = ((hsc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 9:
                TextView[] textViewArr2 = ((hsc) ((c22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 10:
                lsc lscVar = (lsc) this.b;
                if (lscVar.getVisibility() == 0) {
                    lscVar.a();
                    return;
                }
                return;
            case 11:
                usc uscVar = (usc) this.b;
                uscVar.e = Bitmap.createBitmap(uscVar.getMeasuredWidth(), uscVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(uscVar.e).drawText(uscVar.d, uscVar.getMeasuredWidth() / 2, (int) ((uscVar.getMeasuredHeight() / 2) - ((uscVar.a.ascent() + uscVar.a.descent()) / 2.0f)), uscVar.a);
                uscVar.postInvalidate();
                return;
            case 12:
                ztc ztcVar = (ztc) this.b;
                if (ztcVar.s0) {
                    return;
                }
                ztcVar.setVisibility(8);
                ztcVar.s();
                ztc ztcVar2 = ztcVar.a.h;
                if (ztcVar2 != null) {
                    pl.D2(ztcVar2);
                    ve4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 13:
                ((gwc) this.b).a();
                return;
            case 14:
                uwc uwcVar = (uwc) this.b;
                wa waVar = uwcVar.c;
                if (waVar == null || waVar.getScrollState() != 0) {
                    return;
                }
                qfc r0 = uwcVar.j.r0();
                if ((r0 == null || r0.getScrollState() == 0) && (e = uwcVar.e(uwcVar.c.f3)) != null) {
                    w86 w86Var = uwcVar.c.f3;
                    w86Var.getClass();
                    int i6 = new int[]{0, ad9.y(e) - w86Var.E()}[1];
                    if (i6 != 0) {
                        uwcVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                po4 po4Var = (po4) this.b;
                b49 b49Var = (b49) po4Var.b;
                a49 a49Var = (a49) po4Var.c;
                if (a49Var != null) {
                    b49Var.a(a49Var);
                    b49Var.D = 0.0f;
                    po4Var.c = null;
                    po4Var.invalidate();
                    return;
                }
                return;
            case 16:
                vxc vxcVar = (vxc) this.b;
                xxc[] xxcVarArr = vxcVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        r16 = false;
                        z = true;
                    }
                    if (xxcVarArr.length != 0) {
                        if (vxcVar.m == null) {
                            try {
                                vxcVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z = true;
                                r16 = false;
                                try {
                                    ve4.g(e, z);
                                    for (xxc xxcVar : xxcVarArr) {
                                        xxcVar.a.post(new hqc(xxcVar, (byte) 17));
                                    }
                                    vxcVar.g.set(false);
                                    if (r16 == false) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    b = r16;
                                    vxcVar.g.set(false);
                                    if (b != 0) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = xxcVarArr.length;
                        int i7 = 0;
                        boolean z3 = false;
                        boolean z4 = false;
                        while (i7 < length) {
                            xxc xxcVar2 = xxcVarArr[i7];
                            wxc wxcVar3 = xxcVar2.e;
                            if (xxcVar2.c && wxcVar3 != null) {
                                boolean z5 = wxcVar3.c;
                                z4 |= z5;
                                if (!z5) {
                                    wxcVar2 = wxcVar3;
                                }
                            }
                            i7++;
                            z3 |= (!xxcVar2.c || xxcVar2.d || wxcVar3 == null) ? false : true;
                        }
                        if (!z3) {
                            break;
                        }
                        Trace.beginSection(z4 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = vxcVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r3) / 1000.0f);
                            vxcVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = vxcVar.i;
                            EGLSurface eGLSurface = vxcVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, vxcVar.j);
                            if (wxcVar2 != null) {
                                try {
                                    long j = vxcVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        sn3 sn3Var = vxcVar.m;
                                        int i8 = vxcVar.c;
                                        sn3Var.c(i8, i8, wxcVar2.a, wxcVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        vxcVar.q = uptimeMillis;
                                        vxcVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z = true;
                                    r16 = true;
                                    ve4.g(e, z);
                                    while (r2 < r0) {
                                    }
                                    vxcVar.g.set(false);
                                    if (r16 == false) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    vxcVar.g.set(false);
                                    if (b != 0) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = xxcVarArr.length;
                            int i9 = 0;
                            boolean z6 = false;
                            boolean z7 = false;
                            while (i9 < length2) {
                                xxc xxcVar3 = xxcVarArr[i9];
                                if (xxcVar3.c && ((wxcVar = xxcVar3.e) != null || !xxcVar3.i)) {
                                    EGLSurface eGLSurface2 = xxcVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(vxcVar.i, vxcVar.l, xxcVar3.b, new int[]{12344}, 0);
                                        xxcVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (xxcVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(vxcVar.i, eGLSurface2, eGLSurface2, vxcVar.j)) {
                                        EGL14.eglSwapInterval(vxcVar.i, 0);
                                        if (EGL14.eglQuerySurface(vxcVar.i, xxcVar3.h, 12375, vxcVar.h, 0) && EGL14.eglQuerySurface(vxcVar.i, xxcVar3.h, 12374, vxcVar.h, r7)) {
                                            int i10 = xxcVar3.f;
                                            int[] iArr = vxcVar.h;
                                            int i11 = iArr[0];
                                            boolean z8 = (i10 == i11 && xxcVar3.g == iArr[r7]) ? false : r7;
                                            xxcVar3.f = i11;
                                            xxcVar3.g = iArr[r7];
                                            if (wxcVar == null) {
                                                if (xxcVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(vxcVar.i, xxcVar3.h) && xxcVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    xxcVar3.i = r7;
                                                }
                                            } else if (z8 || wxcVar.c || xxcVar3.j || xxcVar3.i || xxcVar3.k != vxcVar.r || xxcVar3.l != 1.0f) {
                                                sn3 sn3Var2 = vxcVar.m;
                                                if (wxcVar.c) {
                                                    if (wxcVar.d) {
                                                        sn3 sn3Var3 = vxcVar.n;
                                                        sn3Var3.c(378, 378, wxcVar.a, wxcVar.b, 0.0f, z6 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        sn3Var2 = sn3Var3;
                                                        z6 = true;
                                                    } else {
                                                        sn3 sn3Var4 = vxcVar.o;
                                                        if (sn3Var4 == null) {
                                                            sn3Var4 = new sn3(vxcVar.a, 2);
                                                            sn3Var4.C = vxcVar.d;
                                                            vxcVar.o = sn3Var4;
                                                        }
                                                        sn3 sn3Var5 = sn3Var4;
                                                        int i12 = vxcVar.c;
                                                        sn3Var5.c(i12, i12, wxcVar.a, wxcVar.b, 0.0f, z7 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        sn3Var2 = sn3Var5;
                                                        z7 = true;
                                                    }
                                                }
                                                sn3Var2.d(1.0f, 0.0f, xxcVar3.f, xxcVar3.g);
                                                if (!EGL14.eglSwapBuffers(vxcVar.i, xxcVar3.h) && xxcVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                xxcVar3.i = false;
                                                xxcVar3.k = vxcVar.r;
                                                xxcVar3.l = 1.0f;
                                                xxcVar3.j = wxcVar.c;
                                                xxcVar3.d = true;
                                            }
                                        } else if (xxcVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (xxcVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r7 = 1;
                            }
                            vxcVar.g.set(false);
                        } catch (RuntimeException e5) {
                            e = e5;
                            z = true;
                            r16 = true;
                        } catch (Throwable th3) {
                            th = th3;
                            b = 1;
                        }
                        Trace.endSection();
                        return;
                    }
                    vxcVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    b = 0;
                }
                break;
            case 17:
                xxc xxcVar4 = (xxc) this.b;
                yxc yxcVar = xxcVar4.a;
                if (yxcVar.e == xxcVar4) {
                    yxcVar.n = false;
                    yxcVar.a();
                    return;
                }
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 19:
                pzc pzcVar = (pzc) this.b;
                boolean z9 = pzcVar.h != -1;
                if (!z9 && !pzcVar.s) {
                    pzcVar.c = pzcVar.c();
                    pzcVar.d = 0.0f;
                }
                if (!z9 && !pzcVar.s && pzcVar.e <= 1.001f) {
                    z2 = false;
                }
                cvc cvcVar = pzcVar.b;
                float f = pzcVar.c;
                float f2 = pzcVar.d;
                cvcVar.r = f;
                cvcVar.s = f2;
                cvcVar.w = z2;
                cvcVar.x = z2;
                return;
            case 20:
                vzc vzcVar = (vzc) this.b;
                vzcVar.removeSelfFromStack();
                Runnable runnable2 = vzcVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 21:
                ((aj) this.b).requestLayout();
                return;
            case 22:
                ((f1d) this.b).Z();
                return;
            case 23:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (s1d.a.matcher(str).matches()) {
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
                    ve4.g(th5, true);
                    return;
                }
            case 24:
                ((WallpapersListActivity) this.b).E0(false);
                return;
            case 25:
                ((t3d) this.b).invalidateSelf();
                return;
            case 26:
                a4d a4dVar = (a4d) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length4 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length4 += databasePath2.length();
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file2.exists()) {
                    length4 += a4d.e0(file2, Boolean.FALSE);
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file3.exists()) {
                    length4 += a4d.e0(file3, null);
                }
                long j2 = length4;
                File file4 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                pl.e3(new u30(a4dVar, j2, file4.exists() ? a4d.e0(file4, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 27:
                ((z4d) ((sv5) ((gb) this.b).b).b).w.c();
                return;
            case 28:
                ((v4d) this.b).d(false, true);
                return;
            default:
                b5d b5dVar = (b5d) this.b;
                pl.f3(new a5d(b5dVar.a, b5dVar.b, b), 500L);
                return;
        }
    }
}
