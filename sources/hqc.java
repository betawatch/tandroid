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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hqc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01f6, code lost:
    
        if ((r11 - r1.p) < (r15 ? 16 : 33)) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0413 A[Catch: all -> 0x042c, TRY_LEAVE, TryCatch #8 {all -> 0x042c, blocks: (B:135:0x040c, B:137:0x0413), top: B:134:0x040c }] */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0436  */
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
        vxc vxcVar;
        vxc vxcVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z2 = true;
        ?? r7 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                pqc pqcVar = ((eqc) this.b).b;
                pqcVar.L0.e();
                grc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                pqcVar.Z.setCornerRadius(-1.0f);
                pqcVar.d0.d.e();
                pqcVar.e0.d.e();
                pqcVar.c0.e();
                pqcVar.b();
                pqcVar.u0.d();
                grc.T = false;
                pqcVar.E0 = false;
                pqc.m1 = null;
                hrc.c();
                return;
            case 1:
                nqc nqcVar = (nqc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!nqcVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 2:
                crc crcVar = (crc) this.b;
                crcVar.e = false;
                HashMap hashMap = crcVar.a;
                ArrayList arrayList = crcVar.c;
                ArrayList arrayList2 = crcVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (crcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(crcVar, crcVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    brc brcVar = (brc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (brcVar.a.equals(((brc) arrayList.get(i3)).a)) {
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
                    crcVar.addView((View) arrayList2.get(i4), sye.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    crcVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < crcVar.getChildCount()) {
                    brc brcVar2 = (brc) crcVar.getChildAt(i);
                    hashMap.put(brcVar2.a, brcVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                crcVar.e = true;
                ol.e3(new hqc(crcVar, (byte) 2), 700L);
                Runnable runnable = crcVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 4:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 5:
                bx9 bx9Var = (bx9) this.b;
                bx9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = bx9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    bx9Var.b.dispose();
                    bx9Var.b = null;
                }
                Surface surface = bx9Var.c;
                if (surface != null) {
                    surface.release();
                    bx9Var.c = null;
                    return;
                }
                return;
            case 6:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 7:
                TextView[] textViewArr = ((gsc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 8:
                TextView[] textViewArr2 = ((gsc) ((b22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 9:
                ksc kscVar = (ksc) this.b;
                if (kscVar.getVisibility() == 0) {
                    kscVar.a();
                    return;
                }
                return;
            case 10:
                tsc tscVar = (tsc) this.b;
                tscVar.e = Bitmap.createBitmap(tscVar.getMeasuredWidth(), tscVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(tscVar.e).drawText(tscVar.d, tscVar.getMeasuredWidth() / 2, (int) ((tscVar.getMeasuredHeight() / 2) - ((tscVar.a.ascent() + tscVar.a.descent()) / 2.0f)), tscVar.a);
                tscVar.postInvalidate();
                return;
            case 11:
                ytc ytcVar = (ytc) this.b;
                if (ytcVar.s0) {
                    return;
                }
                ytcVar.setVisibility(8);
                ytcVar.s();
                ytc ytcVar2 = ytcVar.a.h;
                if (ytcVar2 != null) {
                    ol.C2(ytcVar2);
                    ue4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 12:
                ((fwc) this.b).a();
                return;
            case 13:
                twc twcVar = (twc) this.b;
                wa waVar = twcVar.c;
                if (waVar == null || waVar.getScrollState() != 0) {
                    return;
                }
                pfc r0 = twcVar.j.r0();
                if ((r0 == null || r0.getScrollState() == 0) && (e = twcVar.e(twcVar.c.f3)) != null) {
                    u86 u86Var = twcVar.c.f3;
                    u86Var.getClass();
                    int i6 = new int[]{0, zc9.y(e) - u86Var.E()}[1];
                    if (i6 != 0) {
                        twcVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                no4 no4Var = (no4) this.b;
                a49 a49Var = (a49) no4Var.b;
                z39 z39Var = (z39) no4Var.c;
                if (z39Var != null) {
                    a49Var.a(z39Var);
                    a49Var.D = 0.0f;
                    no4Var.c = null;
                    no4Var.invalidate();
                    return;
                }
                return;
            case 15:
                uxc uxcVar = (uxc) this.b;
                wxc[] wxcVarArr = uxcVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        r16 = false;
                        z = true;
                    }
                    if (wxcVarArr.length != 0) {
                        if (uxcVar.m == null) {
                            try {
                                uxcVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z = true;
                                r16 = false;
                                try {
                                    ue4.g(e, z);
                                    for (wxc wxcVar : wxcVarArr) {
                                        wxcVar.a.post(new hqc(wxcVar, (byte) 16));
                                    }
                                    uxcVar.g.set(false);
                                    if (r16 == false) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    b = r16;
                                    uxcVar.g.set(false);
                                    if (b != 0) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = wxcVarArr.length;
                        int i7 = 0;
                        boolean z3 = false;
                        boolean z4 = false;
                        while (i7 < length) {
                            wxc wxcVar2 = wxcVarArr[i7];
                            vxc vxcVar3 = wxcVar2.e;
                            if (wxcVar2.c && vxcVar3 != null) {
                                boolean z5 = vxcVar3.c;
                                z4 |= z5;
                                if (!z5) {
                                    vxcVar2 = vxcVar3;
                                }
                            }
                            i7++;
                            z3 |= (!wxcVar2.c || wxcVar2.d || vxcVar3 == null) ? false : true;
                        }
                        if (!z3) {
                            break;
                        }
                        Trace.beginSection(z4 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = uxcVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
                            uxcVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = uxcVar.i;
                            EGLSurface eGLSurface = uxcVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, uxcVar.j);
                            if (vxcVar2 != null) {
                                try {
                                    long j = uxcVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        rn3 rn3Var = uxcVar.m;
                                        int i8 = uxcVar.c;
                                        rn3Var.c(i8, i8, vxcVar2.a, vxcVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        uxcVar.q = uptimeMillis;
                                        uxcVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z = true;
                                    r16 = true;
                                    ue4.g(e, z);
                                    while (r2 < r0) {
                                    }
                                    uxcVar.g.set(false);
                                    if (r16 == false) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    uxcVar.g.set(false);
                                    if (b != 0) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = wxcVarArr.length;
                            int i9 = 0;
                            boolean z6 = false;
                            boolean z7 = false;
                            while (i9 < length2) {
                                wxc wxcVar3 = wxcVarArr[i9];
                                if (wxcVar3.c && ((vxcVar = wxcVar3.e) != null || !wxcVar3.i)) {
                                    EGLSurface eGLSurface2 = wxcVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(uxcVar.i, uxcVar.l, wxcVar3.b, new int[]{12344}, 0);
                                        wxcVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (wxcVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(uxcVar.i, eGLSurface2, eGLSurface2, uxcVar.j)) {
                                        EGL14.eglSwapInterval(uxcVar.i, 0);
                                        if (EGL14.eglQuerySurface(uxcVar.i, wxcVar3.h, 12375, uxcVar.h, 0) && EGL14.eglQuerySurface(uxcVar.i, wxcVar3.h, 12374, uxcVar.h, r7)) {
                                            int i10 = wxcVar3.f;
                                            int[] iArr = uxcVar.h;
                                            int i11 = iArr[0];
                                            boolean z8 = (i10 == i11 && wxcVar3.g == iArr[r7]) ? false : r7;
                                            wxcVar3.f = i11;
                                            wxcVar3.g = iArr[r7];
                                            if (vxcVar == null) {
                                                if (wxcVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(uxcVar.i, wxcVar3.h) && wxcVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    wxcVar3.i = r7;
                                                }
                                            } else if (z8 || vxcVar.c || wxcVar3.j || wxcVar3.i || wxcVar3.k != uxcVar.r || wxcVar3.l != 1.0f) {
                                                rn3 rn3Var2 = uxcVar.m;
                                                if (vxcVar.c) {
                                                    if (vxcVar.d) {
                                                        rn3 rn3Var3 = uxcVar.n;
                                                        rn3Var3.c(378, 378, vxcVar.a, vxcVar.b, 0.0f, z6 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        rn3Var2 = rn3Var3;
                                                        z6 = true;
                                                    } else {
                                                        rn3 rn3Var4 = uxcVar.o;
                                                        if (rn3Var4 == null) {
                                                            rn3Var4 = new rn3(uxcVar.a, 2);
                                                            rn3Var4.C = uxcVar.d;
                                                            uxcVar.o = rn3Var4;
                                                        }
                                                        rn3 rn3Var5 = rn3Var4;
                                                        int i12 = uxcVar.c;
                                                        rn3Var5.c(i12, i12, vxcVar.a, vxcVar.b, 0.0f, z7 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        rn3Var2 = rn3Var5;
                                                        z7 = true;
                                                    }
                                                }
                                                rn3Var2.d(1.0f, 0.0f, wxcVar3.f, wxcVar3.g);
                                                if (!EGL14.eglSwapBuffers(uxcVar.i, wxcVar3.h) && wxcVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                wxcVar3.i = false;
                                                wxcVar3.k = uxcVar.r;
                                                wxcVar3.l = 1.0f;
                                                wxcVar3.j = vxcVar.c;
                                                wxcVar3.d = true;
                                            }
                                        } else if (wxcVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (wxcVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r7 = 1;
                            }
                            uxcVar.g.set(false);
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
                    uxcVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    b = 0;
                }
                break;
            case 16:
                wxc wxcVar4 = (wxc) this.b;
                xxc xxcVar = wxcVar4.a;
                if (xxcVar.e == wxcVar4) {
                    xxcVar.n = false;
                    xxcVar.a();
                    return;
                }
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 18:
                ozc ozcVar = (ozc) this.b;
                boolean z9 = ozcVar.h != -1;
                if (!z9 && !ozcVar.s) {
                    ozcVar.c = ozcVar.c();
                    ozcVar.d = 0.0f;
                }
                if (!z9 && !ozcVar.s && ozcVar.e <= 1.001f) {
                    z2 = false;
                }
                bvc bvcVar = ozcVar.b;
                float f = ozcVar.c;
                float f2 = ozcVar.d;
                bvcVar.r = f;
                bvcVar.s = f2;
                bvcVar.w = z2;
                bvcVar.x = z2;
                return;
            case 19:
                uzc uzcVar = (uzc) this.b;
                uzcVar.removeSelfFromStack();
                Runnable runnable2 = uzcVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 20:
                ((zi) this.b).requestLayout();
                return;
            case 21:
                ((e1d) this.b).Z();
                return;
            case 22:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (r1d.a.matcher(str).matches()) {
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
                    ue4.g(th5, true);
                    return;
                }
            case 23:
                ((WallpapersListActivity) this.b).E0(false);
                return;
            case 24:
                ((s3d) this.b).invalidateSelf();
                return;
            case 25:
                z3d z3dVar = (z3d) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length4 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length4 += databasePath2.length();
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file2.exists()) {
                    length4 += z3d.e0(file2, Boolean.FALSE);
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file3.exists()) {
                    length4 += z3d.e0(file3, null);
                }
                long j2 = length4;
                File file4 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                ol.d3(new t30(z3dVar, j2, file4.exists() ? z3d.e0(file4, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 26:
                ((y4d) ((qv5) ((gb) this.b).b).b).w.c();
                return;
            case 27:
                ((u4d) this.b).d(false, true);
                return;
            case 28:
                a5d a5dVar = (a5d) this.b;
                ol.e3(new z4d(a5dVar.a, a5dVar.b, b), 500L);
                return;
            default:
                b7d.s((x6d) this.b);
                return;
        }
    }
}
