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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kpc(Object obj, byte b) {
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
        zwc zwcVar;
        zwc zwcVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z2 = true;
        ?? r7 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                spc spcVar = ((hpc) this.b).b;
                spcVar.L0.e();
                jqc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                spcVar.Z.setCornerRadius(-1.0f);
                spcVar.d0.d.e();
                spcVar.e0.d.e();
                spcVar.c0.e();
                spcVar.b();
                spcVar.u0.d();
                jqc.T = false;
                spcVar.E0 = false;
                spc.m1 = null;
                kqc.c();
                return;
            case 1:
                qpc qpcVar = (qpc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!qpcVar.a.n0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 2:
                fqc fqcVar = (fqc) this.b;
                fqcVar.e = false;
                HashMap hashMap = fqcVar.a;
                ArrayList arrayList = fqcVar.c;
                ArrayList arrayList2 = fqcVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (fqcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(fqcVar, fqcVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    eqc eqcVar = (eqc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (eqcVar.a.equals(((eqc) arrayList.get(i3)).a)) {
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
                    fqcVar.addView((View) arrayList2.get(i4), uxe.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    fqcVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < fqcVar.getChildCount()) {
                    eqc eqcVar2 = (eqc) fqcVar.getChildAt(i);
                    hashMap.put(eqcVar2.a, eqcVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                fqcVar.e = true;
                gl.e3(new kpc(fqcVar, (byte) 2), 700L);
                Runnable runnable = fqcVar.h;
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
                mw9 mw9Var = (mw9) this.b;
                mw9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = mw9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    mw9Var.b.dispose();
                    mw9Var.b = null;
                }
                Surface surface = mw9Var.c;
                if (surface != null) {
                    surface.release();
                    mw9Var.c = null;
                    return;
                }
                return;
            case 6:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 7:
                TextView[] textViewArr = ((krc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 8:
                TextView[] textViewArr2 = ((krc) ((o12) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 9:
                orc orcVar = (orc) this.b;
                if (orcVar.getVisibility() == 0) {
                    orcVar.a();
                    return;
                }
                return;
            case 10:
                xrc xrcVar = (xrc) this.b;
                xrcVar.e = Bitmap.createBitmap(xrcVar.getMeasuredWidth(), xrcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(xrcVar.e).drawText(xrcVar.d, xrcVar.getMeasuredWidth() / 2, (int) ((xrcVar.getMeasuredHeight() / 2) - ((xrcVar.a.ascent() + xrcVar.a.descent()) / 2.0f)), xrcVar.a);
                xrcVar.postInvalidate();
                return;
            case 11:
                ctc ctcVar = (ctc) this.b;
                if (ctcVar.q0) {
                    return;
                }
                ctcVar.setVisibility(8);
                ctcVar.s();
                ctc ctcVar2 = ctcVar.a.h;
                if (ctcVar2 != null) {
                    gl.C2(ctcVar2);
                    Log.d("VoiceLive", "overlay removed");
                    return;
                }
                return;
            case 12:
                ((kvc) this.b).a();
                return;
            case 13:
                yvc yvcVar = (yvc) this.b;
                va vaVar = yvcVar.c;
                if (vaVar == null || vaVar.getScrollState() != 0) {
                    return;
                }
                tec q0 = yvcVar.j.q0();
                if ((q0 == null || q0.getScrollState() == 0) && (e = yvcVar.e(yvcVar.c.f3)) != null) {
                    b86 b86Var = yvcVar.c.f3;
                    b86Var.getClass();
                    int i6 = new int[]{0, jc9.y(e) - b86Var.E()}[1];
                    if (i6 != 0) {
                        yvcVar.c.A0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                vn4 vn4Var = (vn4) this.b;
                j39 j39Var = (j39) vn4Var.b;
                i39 i39Var = (i39) vn4Var.c;
                if (i39Var != null) {
                    j39Var.a(i39Var);
                    j39Var.D = 0.0f;
                    vn4Var.c = null;
                    vn4Var.invalidate();
                    return;
                }
                return;
            case 15:
                ywc ywcVar = (ywc) this.b;
                axc[] axcVarArr = ywcVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        r16 = false;
                        z = true;
                    }
                    if (axcVarArr.length != 0) {
                        if (ywcVar.m == null) {
                            try {
                                ywcVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z = true;
                                r16 = false;
                                try {
                                    ae4.g(e, z);
                                    for (axc axcVar : axcVarArr) {
                                        axcVar.a.post(new kpc(axcVar, (byte) 16));
                                    }
                                    ywcVar.g.set(false);
                                    if (r16 == false) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    b = r16;
                                    ywcVar.g.set(false);
                                    if (b != 0) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = axcVarArr.length;
                        int i7 = 0;
                        boolean z3 = false;
                        boolean z4 = false;
                        while (i7 < length) {
                            axc axcVar2 = axcVarArr[i7];
                            zwc zwcVar3 = axcVar2.e;
                            if (axcVar2.c && zwcVar3 != null) {
                                boolean z5 = zwcVar3.c;
                                z4 |= z5;
                                if (!z5) {
                                    zwcVar2 = zwcVar3;
                                }
                            }
                            i7++;
                            z3 |= (!axcVar2.c || axcVar2.d || zwcVar3 == null) ? false : true;
                        }
                        if (!z3) {
                            break;
                        }
                        Trace.beginSection(z4 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = ywcVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
                            ywcVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = ywcVar.i;
                            EGLSurface eGLSurface = ywcVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ywcVar.j);
                            if (zwcVar2 != null) {
                                try {
                                    long j = ywcVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        zm3 zm3Var = ywcVar.m;
                                        int i8 = ywcVar.c;
                                        zm3Var.c(i8, i8, zwcVar2.a, zwcVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        ywcVar.q = uptimeMillis;
                                        ywcVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z = true;
                                    r16 = true;
                                    ae4.g(e, z);
                                    while (r2 < r0) {
                                    }
                                    ywcVar.g.set(false);
                                    if (r16 == false) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ywcVar.g.set(false);
                                    if (b != 0) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = axcVarArr.length;
                            int i9 = 0;
                            boolean z6 = false;
                            boolean z7 = false;
                            while (i9 < length2) {
                                axc axcVar3 = axcVarArr[i9];
                                if (axcVar3.c && ((zwcVar = axcVar3.e) != null || !axcVar3.i)) {
                                    EGLSurface eGLSurface2 = axcVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(ywcVar.i, ywcVar.l, axcVar3.b, new int[]{12344}, 0);
                                        axcVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (axcVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(ywcVar.i, eGLSurface2, eGLSurface2, ywcVar.j)) {
                                        EGL14.eglSwapInterval(ywcVar.i, 0);
                                        if (EGL14.eglQuerySurface(ywcVar.i, axcVar3.h, 12375, ywcVar.h, 0) && EGL14.eglQuerySurface(ywcVar.i, axcVar3.h, 12374, ywcVar.h, r7)) {
                                            int i10 = axcVar3.f;
                                            int[] iArr = ywcVar.h;
                                            int i11 = iArr[0];
                                            boolean z8 = (i10 == i11 && axcVar3.g == iArr[r7]) ? false : r7;
                                            axcVar3.f = i11;
                                            axcVar3.g = iArr[r7];
                                            if (zwcVar == null) {
                                                if (axcVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(ywcVar.i, axcVar3.h) && axcVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    axcVar3.i = r7;
                                                }
                                            } else if (z8 || zwcVar.c || axcVar3.j || axcVar3.i || axcVar3.k != ywcVar.r || axcVar3.l != 1.0f) {
                                                zm3 zm3Var2 = ywcVar.m;
                                                if (zwcVar.c) {
                                                    if (zwcVar.d) {
                                                        zm3 zm3Var3 = ywcVar.n;
                                                        zm3Var3.c(378, 378, zwcVar.a, zwcVar.b, 0.0f, z6 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        zm3Var2 = zm3Var3;
                                                        z6 = true;
                                                    } else {
                                                        zm3 zm3Var4 = ywcVar.o;
                                                        if (zm3Var4 == null) {
                                                            zm3Var4 = new zm3(ywcVar.a, 2);
                                                            zm3Var4.C = ywcVar.d;
                                                            ywcVar.o = zm3Var4;
                                                        }
                                                        zm3 zm3Var5 = zm3Var4;
                                                        int i12 = ywcVar.c;
                                                        zm3Var5.c(i12, i12, zwcVar.a, zwcVar.b, 0.0f, z7 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        zm3Var2 = zm3Var5;
                                                        z7 = true;
                                                    }
                                                }
                                                zm3Var2.d(1.0f, 0.0f, axcVar3.f, axcVar3.g);
                                                if (!EGL14.eglSwapBuffers(ywcVar.i, axcVar3.h) && axcVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                axcVar3.i = false;
                                                axcVar3.k = ywcVar.r;
                                                axcVar3.l = 1.0f;
                                                axcVar3.j = zwcVar.c;
                                                axcVar3.d = true;
                                            }
                                        } else if (axcVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (axcVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r7 = 1;
                            }
                            ywcVar.g.set(false);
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
                    ywcVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    b = 0;
                }
                break;
            case 16:
                axc axcVar4 = (axc) this.b;
                bxc bxcVar = axcVar4.a;
                if (bxcVar.e == axcVar4) {
                    bxcVar.n = false;
                    bxcVar.a();
                    return;
                }
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 18:
                tyc tycVar = (tyc) this.b;
                boolean z9 = tycVar.h != -1;
                if (!z9 && !tycVar.s) {
                    tycVar.c = tycVar.c();
                    tycVar.d = 0.0f;
                }
                if (!z9 && !tycVar.s && tycVar.e <= 1.001f) {
                    z2 = false;
                }
                fuc fucVar = tycVar.b;
                float f = tycVar.c;
                float f2 = tycVar.d;
                fucVar.r = f;
                fucVar.s = f2;
                fucVar.w = z2;
                fucVar.x = z2;
                return;
            case 19:
                yyc yycVar = (yyc) this.b;
                yycVar.removeSelfFromStack();
                Runnable runnable2 = yycVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 20:
                ((ri) this.b).requestLayout();
                return;
            case 21:
                ((j0d) this.b).Y();
                return;
            case 22:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (w0d.a.matcher(str).matches()) {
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
                    ae4.g(th5, true);
                    return;
                }
            case 23:
                ((WallpapersListActivity) this.b).D0(false);
                return;
            case 24:
                ((t2d) this.b).invalidateSelf();
                return;
            case 25:
                a3d a3dVar = (a3d) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length4 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length4 += databasePath2.length();
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file2.exists()) {
                    length4 += a3d.d0(file2, Boolean.FALSE);
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file3.exists()) {
                    length4 += a3d.d0(file3, null);
                }
                long j2 = length4;
                File file4 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                gl.d3(new g30(a3dVar, j2, file4.exists() ? a3d.d0(file4, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 26:
                ((z3d) ((xu5) ((fb) this.b).b).b).w.c();
                return;
            case 27:
                ((v3d) this.b).d(false, true);
                return;
            case 28:
                b4d b4dVar = (b4d) this.b;
                gl.e3(new a4d(b4dVar.a, b4dVar.b, b), 500L);
                return;
            default:
                d6d.s((z5d) this.b);
                return;
        }
    }
}
