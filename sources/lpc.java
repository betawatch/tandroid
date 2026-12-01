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
import android.util.Log;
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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lpc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01db, code lost:
    
        if ((r10 - r1.p) < (r14 ? 16 : 33)) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03f8 A[Catch: all -> 0x0411, TRY_LEAVE, TryCatch #0 {all -> 0x0411, blocks: (B:131:0x03f1, B:133:0x03f8), top: B:130:0x03f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x041b  */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        boolean z;
        boolean z2;
        axc axcVar;
        axc axcVar2 = null;
        boolean z3 = true;
        r7 = true;
        r7 = true;
        boolean z4 = true;
        ?? r7 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                ((mpc) this.b).a.y();
                return;
            case 1:
                ((npc) this.b).a.y();
                return;
            case 2:
                vpc vpcVar = ((kpc) this.b).b;
                vpcVar.L0.e();
                mqc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                vpcVar.Z.setCornerRadius(-1.0f);
                vpcVar.d0.d.e();
                vpcVar.e0.d.e();
                vpcVar.c0.e();
                vpcVar.b();
                vpcVar.u0.d();
                mqc.T = false;
                vpcVar.E0 = false;
                vpc.m1 = null;
                nqc.c();
                return;
            case 3:
                tpc tpcVar = (tpc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!tpcVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 4:
                iqc iqcVar = (iqc) this.b;
                iqcVar.e = false;
                HashMap hashMap = iqcVar.a;
                ArrayList arrayList = iqcVar.c;
                ArrayList arrayList2 = iqcVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (iqcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(iqcVar, iqcVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    hqc hqcVar = (hqc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (hqcVar.a.equals(((hqc) arrayList.get(i3)).a)) {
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
                    iqcVar.addView((View) arrayList2.get(i4), vxe.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    iqcVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < iqcVar.getChildCount()) {
                    hqc hqcVar2 = (hqc) iqcVar.getChildAt(i);
                    hashMap.put(hqcVar2.a, hqcVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                iqcVar.e = true;
                gl.e3(new lpc(iqcVar, (byte) 4), 700L);
                Runnable runnable = iqcVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 6:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 7:
                nw9 nw9Var = (nw9) this.b;
                nw9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = nw9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    nw9Var.b.dispose();
                    nw9Var.b = null;
                }
                Surface surface = nw9Var.c;
                if (surface != null) {
                    surface.release();
                    nw9Var.c = null;
                    return;
                }
                return;
            case 8:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 9:
                TextView[] textViewArr = ((mrc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 10:
                TextView[] textViewArr2 = ((mrc) ((o12) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 11:
                qrc qrcVar = (qrc) this.b;
                if (qrcVar.getVisibility() == 0) {
                    qrcVar.a();
                    return;
                }
                return;
            case 12:
                zrc zrcVar = (zrc) this.b;
                zrcVar.e = Bitmap.createBitmap(zrcVar.getMeasuredWidth(), zrcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(zrcVar.e).drawText(zrcVar.d, zrcVar.getMeasuredWidth() / 2, (int) ((zrcVar.getMeasuredHeight() / 2) - ((zrcVar.a.ascent() + zrcVar.a.descent()) / 2.0f)), zrcVar.a);
                zrcVar.postInvalidate();
                return;
            case 13:
                etc etcVar = (etc) this.b;
                if (etcVar.q0) {
                    return;
                }
                etcVar.setVisibility(8);
                etcVar.s();
                etc etcVar2 = etcVar.a.h;
                if (etcVar2 != null) {
                    gl.C2(etcVar2);
                    Log.d("VoiceLive", "overlay removed");
                    return;
                }
                return;
            case 14:
                ((lvc) this.b).a();
                return;
            case 15:
                zvc zvcVar = (zvc) this.b;
                va vaVar = zvcVar.c;
                if (vaVar == null || vaVar.getScrollState() != 0) {
                    return;
                }
                vec r0 = zvcVar.j.r0();
                if ((r0 == null || r0.getScrollState() == 0) && (e = zvcVar.e(zvcVar.c.f3)) != null) {
                    a86 a86Var = zvcVar.c.f3;
                    a86Var.getClass();
                    int i6 = new int[]{0, kc9.y(e) - a86Var.E()}[1];
                    if (i6 != 0) {
                        zvcVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                un4 un4Var = (un4) this.b;
                k39 k39Var = (k39) un4Var.b;
                j39 j39Var = (j39) un4Var.c;
                if (j39Var != null) {
                    k39Var.a(j39Var);
                    k39Var.D = 0.0f;
                    un4Var.c = null;
                    un4Var.invalidate();
                    return;
                }
                return;
            case 17:
                zwc zwcVar = (zwc) this.b;
                bxc[] bxcVarArr = zwcVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        z = false;
                        z2 = true;
                    }
                    if (bxcVarArr.length != 0) {
                        if (zwcVar.m == null) {
                            try {
                                zwcVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z2 = true;
                                z = false;
                                try {
                                    zd4.g(e, z2);
                                    for (bxc bxcVar : bxcVarArr) {
                                        bxcVar.a.post(new lpc(bxcVar, (byte) 18));
                                    }
                                    zwcVar.g.set(false);
                                    if (!z) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z;
                                    zwcVar.g.set(false);
                                    if (z3) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = bxcVarArr.length;
                        int i7 = 0;
                        boolean z5 = false;
                        boolean z6 = false;
                        while (i7 < length) {
                            bxc bxcVar2 = bxcVarArr[i7];
                            axc axcVar3 = bxcVar2.e;
                            if (bxcVar2.c && axcVar3 != null) {
                                boolean z7 = axcVar3.c;
                                z6 |= z7;
                                if (!z7) {
                                    axcVar2 = axcVar3;
                                }
                            }
                            i7++;
                            z5 |= (!bxcVar2.c || bxcVar2.d || axcVar3 == null) ? false : true;
                        }
                        if (!z5) {
                            break;
                        }
                        Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = zwcVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r3) / 1000.0f);
                            zwcVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = zwcVar.i;
                            EGLSurface eGLSurface = zwcVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, zwcVar.j);
                            if (axcVar2 != null) {
                                try {
                                    long j = zwcVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        ym3 ym3Var = zwcVar.m;
                                        int i8 = zwcVar.c;
                                        ym3Var.c(i8, i8, axcVar2.a, axcVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        zwcVar.q = uptimeMillis;
                                        zwcVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z2 = true;
                                    z = true;
                                    zd4.g(e, z2);
                                    while (r2 < r0) {
                                    }
                                    zwcVar.g.set(false);
                                    if (!z) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    zwcVar.g.set(false);
                                    if (z3) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = bxcVarArr.length;
                            int i9 = 0;
                            boolean z8 = false;
                            boolean z9 = false;
                            while (i9 < length2) {
                                bxc bxcVar3 = bxcVarArr[i9];
                                if (bxcVar3.c && ((axcVar = bxcVar3.e) != null || !bxcVar3.i)) {
                                    EGLSurface eGLSurface2 = bxcVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(zwcVar.i, zwcVar.l, bxcVar3.b, new int[]{12344}, 0);
                                        bxcVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (bxcVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(zwcVar.i, eGLSurface2, eGLSurface2, zwcVar.j)) {
                                        EGL14.eglSwapInterval(zwcVar.i, 0);
                                        if (EGL14.eglQuerySurface(zwcVar.i, bxcVar3.h, 12375, zwcVar.h, 0) && EGL14.eglQuerySurface(zwcVar.i, bxcVar3.h, 12374, zwcVar.h, r7)) {
                                            int i10 = bxcVar3.f;
                                            int[] iArr = zwcVar.h;
                                            int i11 = iArr[0];
                                            boolean z10 = (i10 == i11 && bxcVar3.g == iArr[r7]) ? false : r7;
                                            bxcVar3.f = i11;
                                            bxcVar3.g = iArr[r7];
                                            if (axcVar == null) {
                                                if (bxcVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(zwcVar.i, bxcVar3.h) && bxcVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    bxcVar3.i = r7;
                                                }
                                            } else if (z10 || axcVar.c || bxcVar3.j || bxcVar3.i || bxcVar3.k != zwcVar.r || bxcVar3.l != 1.0f) {
                                                ym3 ym3Var2 = zwcVar.m;
                                                if (axcVar.c) {
                                                    if (axcVar.d) {
                                                        ym3 ym3Var3 = zwcVar.n;
                                                        ym3Var3.c(378, 378, axcVar.a, axcVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        ym3Var2 = ym3Var3;
                                                        z8 = true;
                                                    } else {
                                                        ym3 ym3Var4 = zwcVar.o;
                                                        if (ym3Var4 == null) {
                                                            ym3Var4 = new ym3(zwcVar.a, 2);
                                                            ym3Var4.C = zwcVar.d;
                                                            zwcVar.o = ym3Var4;
                                                        }
                                                        ym3 ym3Var5 = ym3Var4;
                                                        int i12 = zwcVar.c;
                                                        ym3Var5.c(i12, i12, axcVar.a, axcVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        ym3Var2 = ym3Var5;
                                                        z9 = true;
                                                    }
                                                }
                                                ym3Var2.d(1.0f, 0.0f, bxcVar3.f, bxcVar3.g);
                                                if (!EGL14.eglSwapBuffers(zwcVar.i, bxcVar3.h) && bxcVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                bxcVar3.i = false;
                                                bxcVar3.k = zwcVar.r;
                                                bxcVar3.l = 1.0f;
                                                bxcVar3.j = axcVar.c;
                                                bxcVar3.d = true;
                                            }
                                        } else if (bxcVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (bxcVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r7 = 1;
                            }
                            zwcVar.g.set(false);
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
                    zwcVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    z3 = false;
                }
                break;
            case 18:
                bxc bxcVar4 = (bxc) this.b;
                cxc cxcVar = bxcVar4.a;
                if (cxcVar.e == bxcVar4) {
                    cxcVar.n = false;
                    cxcVar.a();
                    return;
                }
                return;
            case 19:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 20:
                uyc uycVar = (uyc) this.b;
                boolean z11 = uycVar.h != -1;
                if (!z11 && !uycVar.s) {
                    uycVar.c = uycVar.c();
                    uycVar.d = 0.0f;
                }
                if (!z11 && !uycVar.s && uycVar.e <= 1.001f) {
                    z4 = false;
                }
                huc hucVar = uycVar.b;
                float f = uycVar.c;
                float f2 = uycVar.d;
                hucVar.r = f;
                hucVar.s = f2;
                hucVar.w = z4;
                hucVar.x = z4;
                return;
            case 21:
                azc azcVar = (azc) this.b;
                azcVar.removeSelfFromStack();
                Runnable runnable2 = azcVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 22:
                ((ri) this.b).requestLayout();
                return;
            case 23:
                ((k0d) this.b).Z();
                return;
            case 24:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (x0d.a.matcher(str).matches()) {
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
                    zd4.g(th5, true);
                    return;
                }
            case 25:
                ((WallpapersListActivity) this.b).E0(false);
                return;
            case 26:
                ((u2d) this.b).invalidateSelf();
                return;
            case 27:
                b3d b3dVar = (b3d) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length4 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length4 += databasePath2.length();
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file2.exists()) {
                    length4 += b3d.e0(file2, Boolean.FALSE);
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file3.exists()) {
                    length4 += b3d.e0(file3, null);
                }
                long j2 = length4;
                File file4 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                gl.d3(new g30(b3dVar, j2, file4.exists() ? b3d.e0(file4, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 28:
                ((a4d) ((wu5) ((fb) this.b).b).b).w.c();
                return;
            default:
                ((w3d) this.b).d(false, true);
                return;
        }
    }
}
