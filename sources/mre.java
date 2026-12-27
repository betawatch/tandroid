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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mre implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mre(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0267, code lost:
    
        if ((r11 - r9.p) < (r15 ? 16 : 33)) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0484 A[Catch: all -> 0x049d, TRY_LEAVE, TryCatch #7 {all -> 0x049d, blocks: (B:161:0x047d, B:163:0x0484), top: B:160:0x047d }] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04a7  */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r7v26 */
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
        nye nyeVar;
        zr3 zr3Var;
        boolean z2;
        boolean z3;
        EditTextBoldCursor editTextBoldCursor;
        nye nyeVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z4 = true;
        ?? r7 = 1;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                ore oreVar = (ore) this.b;
                oreVar.e = false;
                HashMap hashMap = oreVar.a;
                ArrayList arrayList = oreVar.c;
                ArrayList arrayList2 = oreVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (oreVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(oreVar, oreVar.d);
                }
                int i = 0;
                while (i < arrayList2.size()) {
                    nre nreVar = (nre) arrayList2.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (nreVar.a.equals(((nre) arrayList.get(i2)).a)) {
                                arrayList2.remove(i);
                                arrayList.remove(i2);
                                i--;
                            } else {
                                i2++;
                            }
                        }
                    }
                    i++;
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    oreVar.addView((View) arrayList2.get(i3), tzg.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    oreVar.removeView((View) arrayList.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < oreVar.getChildCount(); i5++) {
                    nre nreVar2 = (nre) oreVar.getChildAt(i5);
                    hashMap.put(nreVar2.a, nreVar2);
                }
                arrayList2.clear();
                arrayList.clear();
                oreVar.e = true;
                an.i3(new mre(oreVar, z5 ? 1 : 0), 700L);
                Runnable runnable = oreVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 2:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 3:
                m9a m9aVar = (m9a) this.b;
                m9aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = m9aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    m9aVar.b.dispose();
                    m9aVar.b = null;
                }
                Surface surface = m9aVar.c;
                if (surface != null) {
                    surface.release();
                    m9aVar.c = null;
                    return;
                }
                return;
            case 4:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 5:
                TextView[] textViewArr = ((use) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 6:
                TextView[] textViewArr2 = ((use) ((y32) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 7:
                yse yseVar = (yse) this.b;
                if (yseVar.getVisibility() == 0) {
                    yseVar.a();
                    return;
                }
                return;
            case 8:
                hte hteVar = (hte) this.b;
                hteVar.e = Bitmap.createBitmap(hteVar.getMeasuredWidth(), hteVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(hteVar.e).drawText(hteVar.d, hteVar.getMeasuredWidth() / 2, (int) ((hteVar.getMeasuredHeight() / 2) - ((hteVar.a.ascent() + hteVar.a.descent()) / 2.0f)), hteVar.a);
                hteVar.postInvalidate();
                return;
            case 9:
                oue oueVar = (oue) this.b;
                if (oueVar.v0) {
                    return;
                }
                oueVar.setVisibility(8);
                oueVar.s();
                oue oueVar2 = oueVar.a.h;
                if (oueVar2 != null) {
                    an.F2(oueVar2);
                    mk4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 10:
                ((wwe) this.b).a();
                return;
            case 11:
                kxe kxeVar = (kxe) this.b;
                za zaVar = kxeVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                cee z0 = kxeVar.j.z0();
                if ((z0 == null || z0.getScrollState() == 0) && (e = kxeVar.e(kxeVar.c.i3)) != null) {
                    xh6 xh6Var = kxeVar.c.i3;
                    xh6Var.getClass();
                    int i6 = new int[]{0, ap9.y(e) - xh6Var.E()}[1];
                    if (i6 != 0) {
                        kxeVar.c.C0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                dd ddVar = (dd) this.b;
                gg9 gg9Var = (gg9) ddVar.c;
                fg9 fg9Var = (fg9) ddVar.b;
                if (fg9Var != null) {
                    gg9Var.a(fg9Var);
                    gg9Var.D = 0.0f;
                    ddVar.b = null;
                    ddVar.invalidate();
                    return;
                }
                return;
            case 13:
                mye myeVar = (mye) this.b;
                oye[] oyeVarArr = myeVar.f;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        b = 0;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    r16 = false;
                    z = true;
                }
                if (oyeVarArr.length != 0) {
                    if (myeVar.m == null) {
                        try {
                            myeVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z = true;
                            r16 = false;
                            try {
                                mk4.g(e, z);
                                for (oye oyeVar : oyeVarArr) {
                                    oyeVar.a.post(new mre(oyeVar, (byte) 14));
                                }
                                myeVar.g.set(false);
                                if (r16 == false) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                b = r16;
                                myeVar.g.set(false);
                                if (b != 0) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = oyeVarArr.length;
                    int i7 = 0;
                    boolean z6 = false;
                    boolean z7 = false;
                    while (i7 < length) {
                        oye oyeVar2 = oyeVarArr[i7];
                        nye nyeVar3 = oyeVar2.e;
                        if (oyeVar2.c && nyeVar3 != null) {
                            boolean z8 = nyeVar3.c;
                            z7 |= z8;
                            if (!z8) {
                                nyeVar2 = nyeVar3;
                            }
                        }
                        i7++;
                        z6 |= (!oyeVar2.c || oyeVar2.d || nyeVar3 == null) ? false : true;
                    }
                    if (!z6) {
                        break;
                    }
                    Trace.beginSection(z7 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = myeVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
                        myeVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = myeVar.i;
                        EGLSurface eGLSurface = myeVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, myeVar.j);
                        if (nyeVar2 != null) {
                            try {
                                long j = myeVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    zr3 zr3Var2 = myeVar.m;
                                    int i8 = myeVar.c;
                                    zr3Var2.c(i8, i8, nyeVar2.a, nyeVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    myeVar.q = uptimeMillis;
                                    myeVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z = true;
                                r16 = true;
                                mk4.g(e, z);
                                while (r1 < r0) {
                                }
                                myeVar.g.set(false);
                                if (r16 == false) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                myeVar.g.set(false);
                                if (b != 0) {
                                }
                                throw th;
                            }
                        }
                        int length2 = oyeVarArr.length;
                        int i9 = 0;
                        boolean z9 = false;
                        boolean z10 = false;
                        while (i9 < length2) {
                            oye oyeVar3 = oyeVarArr[i9];
                            if (oyeVar3.c && ((nyeVar = oyeVar3.e) != null || !oyeVar3.i)) {
                                EGLSurface eGLSurface2 = oyeVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(myeVar.i, myeVar.l, oyeVar3.b, new int[]{12344}, 0);
                                    oyeVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (oyeVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(myeVar.i, eGLSurface2, eGLSurface2, myeVar.j)) {
                                    EGL14.eglSwapInterval(myeVar.i, 0);
                                    if (EGL14.eglQuerySurface(myeVar.i, oyeVar3.h, 12375, myeVar.h, 0) && EGL14.eglQuerySurface(myeVar.i, oyeVar3.h, 12374, myeVar.h, r7)) {
                                        int i10 = oyeVar3.f;
                                        int[] iArr = myeVar.h;
                                        int i11 = iArr[0];
                                        boolean z11 = (i10 == i11 && oyeVar3.g == iArr[r7]) ? false : r7;
                                        oyeVar3.f = i11;
                                        oyeVar3.g = iArr[r7];
                                        if (nyeVar == null) {
                                            if (oyeVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(myeVar.i, oyeVar3.h) && oyeVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                oyeVar3.i = r7;
                                            }
                                        } else if (z11 || nyeVar.c || oyeVar3.j || oyeVar3.i || oyeVar3.k != myeVar.r || oyeVar3.l != 1.0f) {
                                            zr3 zr3Var3 = myeVar.m;
                                            z9 = z9;
                                            z10 = z10;
                                            if (nyeVar.c) {
                                                if (nyeVar.d) {
                                                    zr3Var = myeVar.n;
                                                    zr3Var.c(378, 378, nyeVar.a, nyeVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z3 = r7;
                                                    z2 = z10;
                                                } else {
                                                    zr3 zr3Var4 = myeVar.o;
                                                    if (zr3Var4 == null) {
                                                        zr3Var4 = new zr3(myeVar.a, 2);
                                                        zr3Var4.C = myeVar.d;
                                                        myeVar.o = zr3Var4;
                                                    }
                                                    zr3Var = zr3Var4;
                                                    int i12 = myeVar.c;
                                                    zr3Var.c(i12, i12, nyeVar.a, nyeVar.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z2 = r7;
                                                    z3 = z9;
                                                }
                                                zr3Var3 = zr3Var;
                                                z9 = z3;
                                                z10 = z2;
                                            }
                                            zr3Var3.d(1.0f, 0.0f, oyeVar3.f, oyeVar3.g);
                                            if (!EGL14.eglSwapBuffers(myeVar.i, oyeVar3.h) && oyeVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            oyeVar3.i = false;
                                            oyeVar3.k = myeVar.r;
                                            oyeVar3.l = 1.0f;
                                            oyeVar3.j = nyeVar.c;
                                            oyeVar3.d = true;
                                        }
                                    } else if (oyeVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (oyeVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r7 = 1;
                            z9 = z9;
                            z10 = z10;
                        }
                        myeVar.g.set(false);
                    } catch (RuntimeException e5) {
                        e = e5;
                        z = true;
                        r16 = true;
                    } catch (Throwable th4) {
                        th = th4;
                        b = 1;
                    }
                    Trace.endSection();
                    return;
                }
                myeVar.g.set(false);
                return;
            case 14:
                oye oyeVar4 = (oye) this.b;
                pye pyeVar = oyeVar4.a;
                if (pyeVar.e == oyeVar4) {
                    pyeVar.n = false;
                    pyeVar.a();
                    return;
                }
                return;
            case 15:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 16:
                h0f h0fVar = (h0f) this.b;
                boolean z12 = h0fVar.h != -1;
                if (!z12 && !h0fVar.s) {
                    h0fVar.c = h0fVar.c();
                    h0fVar.d = 0.0f;
                }
                if (!z12 && !h0fVar.s && h0fVar.e <= 1.001f) {
                    z4 = false;
                }
                sve sveVar = h0fVar.b;
                float f = h0fVar.c;
                float f2 = h0fVar.d;
                sveVar.r = f;
                sveVar.s = f2;
                sveVar.w = z4;
                sveVar.x = z4;
                return;
            case 17:
                m0f m0fVar = (m0f) this.b;
                m0fVar.removeSelfFromStack();
                Runnable runnable2 = m0fVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                ((mk) this.b).requestLayout();
                return;
            case 19:
                r1f r1fVar = (r1f) this.b;
                if (r1fVar.X && (editTextBoldCursor = r1fVar.h) != null && editTextBoldCursor.isAttachedToWindow() && r1fVar.h.hasWindowFocus()) {
                    r1fVar.h.requestFocus();
                    if (an.J3(r1fVar.h)) {
                        r1fVar.X = false;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ((x1f) this.b).h0();
                return;
            case 21:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (l2f.a.matcher(str).matches()) {
                                new File(h, str).delete();
                            }
                        }
                    }
                    File file = new File(h, "rasterized/wallpaper");
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            file2.delete();
                        }
                    }
                    file.delete();
                    sharedPreferences.edit().putInt("wallpaperFilesCleanup", 1).apply();
                    return;
                } catch (Throwable th5) {
                    mk4.g(th5, true);
                    return;
                }
            case 22:
                ((WallpapersListActivity) this.b).M0(false);
                return;
            case 23:
                c7e c7eVar = (c7e) ((ryb) this.b).b;
                long j2 = c7eVar.e;
                LinkedHashMap linkedHashMap = je3.a;
                synchronized (je3.class) {
                }
                Locale locale = Locale.US;
                qe4 qe4Var = new qe4("Muxer error", new IllegalStateException(g19.n(j2, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                og3 og3Var = c7eVar.o;
                if (og3Var == null) {
                    c7eVar.m.a1(new re4().a(), qe4Var);
                    return;
                }
                g7e g7eVar = og3Var.q;
                g7eVar.getClass();
                g7eVar.c(qe4Var);
                return;
            case 24:
                ((k4f) this.b).invalidateSelf();
                return;
            case 25:
                q4f q4fVar = (q4f) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length3 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length3 += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length3 += q4f.m0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length3 += q4f.m0(file4, null);
                }
                long j3 = length3;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                an.h3(new m50(q4fVar, j3, file5.exists() ? q4f.m0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 26:
                ((p5f) ((l46) ((jb) this.b).b).b).w.c();
                return;
            case 27:
                ((l5f) this.b).d(false, true);
                return;
            case 28:
                r5f r5fVar = (r5f) this.b;
                an.i3(new q5f(r5fVar.a, r5fVar.b, b), 500L);
                return;
            default:
                v7f.s((r7f) this.b);
                return;
        }
    }
}
