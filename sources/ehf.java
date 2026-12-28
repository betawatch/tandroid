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
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ehf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ehf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        yuf yufVar = (yuf) this.b;
        File databasePath = a.b.getDatabasePath("webview.db");
        long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
        File databasePath2 = a.b.getDatabasePath("webviewCache.db");
        if (databasePath2 != null && databasePath2.exists()) {
            length += databasePath2.length();
        }
        File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
        if (file.exists()) {
            length += yuf.m0(file, Boolean.FALSE);
        }
        File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
        if (file2.exists()) {
            length += yuf.m0(file2, null);
        }
        File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
        nm.h3(new x40(yufVar, length, file3.exists() ? yuf.m0(file3, Boolean.TRUE) : 0L, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x01b7, code lost:
    
        if ((r9 - r7.p) < (r13 ? 16 : 33)) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03d6 A[Catch: all -> 0x03ef, TRY_LEAVE, TryCatch #7 {all -> 0x03ef, blocks: (B:133:0x03cf, B:135:0x03d6), top: B:132:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03f9  */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        boolean z;
        boolean z2;
        zof zofVar;
        yo3 yo3Var;
        boolean z3;
        boolean z4;
        EditTextBoldCursor editTextBoldCursor;
        zof zofVar2 = null;
        boolean z5 = true;
        r5 = true;
        r5 = true;
        boolean z6 = true;
        ?? r5 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                ((fhf) this.b).a.y();
                return;
            case 1:
                lhf lhfVar = ((chf) this.b).b;
                lhfVar.O0.e();
                eif.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                lhfVar.c0.setCornerRadius(-1.0f);
                lhfVar.g0.d.e();
                lhfVar.h0.d.e();
                lhfVar.f0.e();
                lhfVar.b();
                lhfVar.x0.d();
                eif.W = false;
                lhfVar.H0 = false;
                lhf.p1 = null;
                fif.c();
                return;
            case 2:
                afe afeVar = (afe) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!((lhf) afeVar.b).q0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 3:
                aif aifVar = (aif) this.b;
                aifVar.e = false;
                HashMap hashMap = aifVar.a;
                ArrayList arrayList = aifVar.c;
                ArrayList arrayList2 = aifVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (aifVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(aifVar, aifVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    zhf zhfVar = (zhf) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (zhfVar.a.equals(((zhf) arrayList.get(i3)).a)) {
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
                    aifVar.addView((View) arrayList2.get(i4), nqh.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    aifVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < aifVar.getChildCount()) {
                    zhf zhfVar2 = (zhf) aifVar.getChildAt(i);
                    hashMap.put(zhfVar2.a, zhfVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                aifVar.e = true;
                nm.i3(new ehf(aifVar, (byte) 3), 700L);
                Runnable runnable = aifVar.h;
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
                xz9 xz9Var = (xz9) this.b;
                xz9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = xz9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    xz9Var.b.dispose();
                    xz9Var.b = null;
                }
                Surface surface = xz9Var.c;
                if (surface != null) {
                    surface.release();
                    xz9Var.c = null;
                    return;
                }
                return;
            case 7:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 8:
                TextView[] textViewArr = ((gjf) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 9:
                TextView[] textViewArr2 = ((gjf) ((c22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 10:
                kjf kjfVar = (kjf) this.b;
                if (kjfVar.getVisibility() == 0) {
                    kjfVar.a();
                    return;
                }
                return;
            case 11:
                tjf tjfVar = (tjf) this.b;
                tjfVar.e = Bitmap.createBitmap(tjfVar.getMeasuredWidth(), tjfVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(tjfVar.e).drawText(tjfVar.d, tjfVar.getMeasuredWidth() / 2, (int) ((tjfVar.getMeasuredHeight() / 2) - ((tjfVar.a.ascent() + tjfVar.a.descent()) / 2.0f)), tjfVar.a);
                tjfVar.postInvalidate();
                return;
            case 12:
                blf blfVar = (blf) this.b;
                if (blfVar.v0) {
                    return;
                }
                blfVar.setVisibility(8);
                blfVar.s();
                blf blfVar2 = blfVar.a.h;
                if (blfVar2 != null) {
                    nm.F2(blfVar2);
                    tg4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 13:
                ((jnf) this.b).a();
                return;
            case 14:
                xnf xnfVar = (xnf) this.b;
                xa xaVar = xnfVar.c;
                if (xaVar == null || xaVar.getScrollState() != 0) {
                    return;
                }
                t4f z0 = xnfVar.j.z0();
                if ((z0 == null || z0.getScrollState() == 0) && (e = xnfVar.e(xnfVar.c.i3)) != null) {
                    tb6 tb6Var = xnfVar.c.i3;
                    tb6Var.getClass();
                    int i6 = new int[]{0, vf9.y(e) - tb6Var.E()}[1];
                    if (i6 != 0) {
                        xnfVar.c.C0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                zc zcVar = (zc) this.b;
                g79 g79Var = (g79) zcVar.c;
                f79 f79Var = (f79) zcVar.b;
                if (f79Var != null) {
                    g79Var.a(f79Var);
                    g79Var.D = 0.0f;
                    zcVar.b = null;
                    zcVar.invalidate();
                    return;
                }
                return;
            case 16:
                yof yofVar = (yof) this.b;
                apf[] apfVarArr = yofVar.f;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        z5 = false;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    z = false;
                    z2 = true;
                }
                if (apfVarArr.length != 0) {
                    if (yofVar.m == null) {
                        try {
                            yofVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z2 = true;
                            z = false;
                            try {
                                tg4.g(e, z2);
                                for (apf apfVar : apfVarArr) {
                                    apfVar.a.post(new ehf(apfVar, (byte) 17));
                                }
                                yofVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z5 = z;
                                yofVar.g.set(false);
                                if (z5) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = apfVarArr.length;
                    int i7 = 0;
                    boolean z7 = false;
                    boolean z8 = false;
                    while (i7 < length) {
                        apf apfVar2 = apfVarArr[i7];
                        zof zofVar3 = apfVar2.e;
                        if (apfVar2.c && zofVar3 != null) {
                            boolean z9 = zofVar3.c;
                            z8 |= z9;
                            if (!z9) {
                                zofVar2 = zofVar3;
                            }
                        }
                        i7++;
                        z7 |= (!apfVar2.c || apfVar2.d || zofVar3 == null) ? false : true;
                    }
                    if (!z7) {
                        break;
                    }
                    Trace.beginSection(z8 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = yofVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r11) / 1000.0f);
                        yofVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = yofVar.i;
                        EGLSurface eGLSurface = yofVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, yofVar.j);
                        if (zofVar2 != null) {
                            try {
                                long j = yofVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    yo3 yo3Var2 = yofVar.m;
                                    int i8 = yofVar.c;
                                    yo3Var2.c(i8, i8, zofVar2.a, zofVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    yofVar.q = uptimeMillis;
                                    yofVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z2 = true;
                                z = true;
                                tg4.g(e, z2);
                                while (r1 < r0) {
                                }
                                yofVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                yofVar.g.set(false);
                                if (z5) {
                                }
                                throw th;
                            }
                        }
                        int length2 = apfVarArr.length;
                        int i9 = 0;
                        boolean z10 = false;
                        boolean z11 = false;
                        while (i9 < length2) {
                            apf apfVar3 = apfVarArr[i9];
                            if (apfVar3.c && ((zofVar = apfVar3.e) != null || !apfVar3.i)) {
                                EGLSurface eGLSurface2 = apfVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(yofVar.i, yofVar.l, apfVar3.b, new int[]{12344}, 0);
                                    apfVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (apfVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(yofVar.i, eGLSurface2, eGLSurface2, yofVar.j)) {
                                    EGL14.eglSwapInterval(yofVar.i, 0);
                                    if (EGL14.eglQuerySurface(yofVar.i, apfVar3.h, 12375, yofVar.h, 0) && EGL14.eglQuerySurface(yofVar.i, apfVar3.h, 12374, yofVar.h, r5)) {
                                        int i10 = apfVar3.f;
                                        int[] iArr = yofVar.h;
                                        int i11 = iArr[0];
                                        boolean z12 = (i10 == i11 && apfVar3.g == iArr[r5]) ? false : r5;
                                        apfVar3.f = i11;
                                        apfVar3.g = iArr[r5];
                                        if (zofVar == null) {
                                            if (apfVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(yofVar.i, apfVar3.h) && apfVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                apfVar3.i = r5;
                                            }
                                        } else if (z12 || zofVar.c || apfVar3.j || apfVar3.i || apfVar3.k != yofVar.r || apfVar3.l != 1.0f) {
                                            yo3 yo3Var3 = yofVar.m;
                                            z10 = z10;
                                            z11 = z11;
                                            if (zofVar.c) {
                                                if (zofVar.d) {
                                                    yo3Var = yofVar.n;
                                                    yo3Var.c(378, 378, zofVar.a, zofVar.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z4 = r5;
                                                    z3 = z11;
                                                } else {
                                                    yo3 yo3Var4 = yofVar.o;
                                                    if (yo3Var4 == null) {
                                                        yo3Var4 = new yo3(yofVar.a, 2);
                                                        yo3Var4.C = yofVar.d;
                                                        yofVar.o = yo3Var4;
                                                    }
                                                    yo3Var = yo3Var4;
                                                    int i12 = yofVar.c;
                                                    yo3Var.c(i12, i12, zofVar.a, zofVar.b, 0.0f, z11 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z3 = r5;
                                                    z4 = z10;
                                                }
                                                yo3Var3 = yo3Var;
                                                z10 = z4;
                                                z11 = z3;
                                            }
                                            yo3Var3.d(1.0f, 0.0f, apfVar3.f, apfVar3.g);
                                            if (!EGL14.eglSwapBuffers(yofVar.i, apfVar3.h) && apfVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            apfVar3.i = false;
                                            apfVar3.k = yofVar.r;
                                            apfVar3.l = 1.0f;
                                            apfVar3.j = zofVar.c;
                                            apfVar3.d = true;
                                        }
                                    } else if (apfVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (apfVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r5 = 1;
                            z10 = z10;
                            z11 = z11;
                        }
                        yofVar.g.set(false);
                    } catch (RuntimeException e5) {
                        e = e5;
                        z2 = true;
                        z = true;
                    } catch (Throwable th4) {
                        th = th4;
                        z5 = true;
                    }
                    Trace.endSection();
                    return;
                }
                yofVar.g.set(false);
                return;
            case 17:
                apf apfVar4 = (apf) this.b;
                bpf bpfVar = apfVar4.a;
                if (bpfVar.e == apfVar4) {
                    bpfVar.n = false;
                    bpfVar.a();
                    return;
                }
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 19:
                uqf uqfVar = (uqf) this.b;
                boolean z13 = uqfVar.h != -1;
                if (!z13 && !uqfVar.s) {
                    uqfVar.c = uqfVar.c();
                    uqfVar.d = 0.0f;
                }
                if (!z13 && !uqfVar.s && uqfVar.e <= 1.001f) {
                    z6 = false;
                }
                fmf fmfVar = uqfVar.b;
                float f = uqfVar.c;
                float f2 = uqfVar.d;
                fmfVar.r = f;
                fmfVar.s = f2;
                fmfVar.w = z6;
                fmfVar.x = z6;
                return;
            case 20:
                zqf zqfVar = (zqf) this.b;
                zqfVar.removeSelfFromStack();
                Runnable runnable2 = zqfVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 21:
                ((ck) this.b).requestLayout();
                return;
            case 22:
                dsf dsfVar = (dsf) this.b;
                if (dsfVar.X && (editTextBoldCursor = dsfVar.h) != null && editTextBoldCursor.isAttachedToWindow() && dsfVar.h.hasWindowFocus()) {
                    dsfVar.h.requestFocus();
                    if (nm.J3(dsfVar.h)) {
                        dsfVar.X = false;
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((jsf) this.b).h0();
                return;
            case 24:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (wsf.a.matcher(str).matches()) {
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
                    tg4.g(th5, true);
                    return;
                }
            case 25:
                ((WallpapersListActivity) this.b).M0(false);
                return;
            case 26:
                eye eyeVar = (eye) ((uce) this.b).b;
                long j2 = eyeVar.e;
                LinkedHashMap linkedHashMap = mb3.a;
                synchronized (mb3.class) {
                }
                Locale locale = Locale.US;
                bb4 bb4Var = new bb4("Muxer error", new IllegalStateException(vs8.n(j2, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                rd3 rd3Var = eyeVar.o;
                if (rd3Var == null) {
                    eyeVar.m.c2(new cb4().a(), bb4Var);
                    return;
                }
                iye iyeVar = rd3Var.q;
                iyeVar.getClass();
                iyeVar.c(bb4Var);
                return;
            case 27:
                ((tuf) this.b).invalidateSelf();
                return;
            case 28:
                a();
                return;
            default:
                ((awf) ((yy5) ((hb) this.b).b).b).w.c();
                return;
        }
    }
}
