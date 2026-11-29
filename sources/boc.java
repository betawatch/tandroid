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
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class boc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ boc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        o3d o3dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        q3d q3dVar = (q3d) this.b;
        int i = q3dVar.a;
        long j = q3dVar.c;
        Iterator it = r3d.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                o3dVar = null;
                break;
            }
            o3dVar = (o3d) it.next();
            if (o3dVar.b == i && !o3dVar.k && o3dVar.z != 0) {
                if (j == 0) {
                    if (o3dVar.l == q3dVar.b && o3dVar.d > 0) {
                        break;
                    }
                } else if (o3dVar.o && o3dVar.n == j) {
                    break;
                }
            }
        }
        if (o3dVar == null) {
            r3d.F();
            return;
        }
        int i2 = o3dVar.b;
        if (j != 0) {
            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
            getprofilewidgetpublicdata.bot = ye7.t1(i2).p1(j);
            getprofilewidgetpublicdata.hash = q3dVar.d;
            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
        } else {
            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
            tL_messages_getWidgetPublicData2.peer = ye7.t1(i2).k1(o3dVar.c);
            tL_messages_getWidgetPublicData2.msg_id = o3dVar.d;
            tL_messages_getWidgetPublicData2.hash = q3dVar.d;
            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
        }
        q3dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new qs9(q3dVar, (byte) 28));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.l != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        u3d u3dVar = (u3d) this.b;
        synchronized (u3dVar.E.a) {
            if (!u3dVar.n && u3dVar.e <= 0) {
                if (u3dVar.E.r() <= 1) {
                    x xVar = u3dVar.E;
                    if (xVar.k) {
                    }
                }
                u3dVar.E.o(u3dVar);
                u3dVar.E.u();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0226, code lost:
    
        if ((r10 - r1.p) < (r14 ? 16 : 33)) goto L126;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0443 A[Catch: all -> 0x045c, TRY_LEAVE, TryCatch #8 {all -> 0x045c, blocks: (B:141:0x043c, B:143:0x0443), top: B:140:0x043c }] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0466  */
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
        View d;
        ?? r16;
        boolean z;
        vuc vucVar;
        vuc vucVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z2 = true;
        ?? r7 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                doc docVar = (doc) this.b;
                docVar.e = false;
                HashMap hashMap = docVar.a;
                ArrayList arrayList = docVar.c;
                ArrayList arrayList2 = docVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (docVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(docVar, docVar.d);
                }
                int i = 0;
                while (i < arrayList2.size()) {
                    coc cocVar = (coc) arrayList2.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (cocVar.a.equals(((coc) arrayList.get(i2)).a)) {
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
                    docVar.addView((View) arrayList2.get(i3), dve.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    docVar.removeView((View) arrayList.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < docVar.getChildCount(); i5++) {
                    coc cocVar2 = (coc) docVar.getChildAt(i5);
                    hashMap.put(cocVar2.a, cocVar2);
                }
                arrayList2.clear();
                arrayList.clear();
                docVar.e = true;
                hm.d3(new boc(docVar, z3 ? 1 : 0), 700L);
                Runnable runnable = docVar.h;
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
                lu9 lu9Var = (lu9) this.b;
                lu9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = lu9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    lu9Var.b.dispose();
                    lu9Var.b = null;
                }
                Surface surface = lu9Var.c;
                if (surface != null) {
                    surface.release();
                    lu9Var.c = null;
                    return;
                }
                return;
            case 4:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 5:
                TextView[] textViewArr = ((hpc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 6:
                TextView[] textViewArr2 = ((hpc) ((ac2) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 7:
                lpc lpcVar = (lpc) this.b;
                if (lpcVar.getVisibility() == 0) {
                    lpcVar.a();
                    return;
                }
                return;
            case 8:
                upc upcVar = (upc) this.b;
                upcVar.e = Bitmap.createBitmap(upcVar.getMeasuredWidth(), upcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(upcVar.e).drawText(upcVar.d, upcVar.getMeasuredWidth() / 2, (int) ((upcVar.getMeasuredHeight() / 2) - ((upcVar.a.ascent() + upcVar.a.descent()) / 2.0f)), upcVar.a);
                upcVar.postInvalidate();
                return;
            case 9:
                zqc zqcVar = (zqc) this.b;
                if (zqcVar.q0) {
                    return;
                }
                zqcVar.setVisibility(8);
                zqcVar.s();
                zqc zqcVar2 = zqcVar.a.h;
                if (zqcVar2 != null) {
                    hm.B2(zqcVar2);
                    Log.d("VoiceLive", "overlay removed");
                    return;
                }
                return;
            case 10:
                utc utcVar = (utc) this.b;
                wa waVar = utcVar.c;
                if (waVar == null || waVar.getScrollState() != 0) {
                    return;
                }
                scc r0 = utcVar.j.r0();
                if ((r0 == null || r0.getScrollState() == 0) && (d = utcVar.d(utcVar.c.f3)) != null) {
                    v66 v66Var = utcVar.c.f3;
                    v66Var.getClass();
                    int i6 = new int[]{0, ia9.y(d) - v66Var.E()}[1];
                    if (i6 != 0) {
                        utcVar.c.y0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                zc zcVar = (zc) this.b;
                h19 h19Var = (h19) zcVar.b;
                g19 g19Var = (g19) zcVar.c;
                if (g19Var != null) {
                    h19Var.a(g19Var);
                    h19Var.D = 0.0f;
                    zcVar.c = null;
                    zcVar.invalidate();
                    return;
                }
                return;
            case 12:
                uuc uucVar = (uuc) this.b;
                wuc[] wucVarArr = uucVar.f;
                try {
                    try {
                    } catch (RuntimeException e) {
                        e = e;
                        r16 = false;
                        z = true;
                    }
                    if (wucVarArr.length != 0) {
                        if (uucVar.m == null) {
                            try {
                                uucVar.a();
                            } catch (RuntimeException e2) {
                                e = e2;
                                z = true;
                                r16 = false;
                                try {
                                    fd4.g(e, z);
                                    for (wuc wucVar : wucVarArr) {
                                        wucVar.a.post(new boc(wucVar, (byte) 13));
                                    }
                                    uucVar.g.set(false);
                                    if (r16 == false) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    b = r16;
                                    uucVar.g.set(false);
                                    if (b != 0) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = wucVarArr.length;
                        int i7 = 0;
                        boolean z4 = false;
                        boolean z5 = false;
                        while (i7 < length) {
                            wuc wucVar2 = wucVarArr[i7];
                            vuc vucVar3 = wucVar2.e;
                            if (wucVar2.c && vucVar3 != null) {
                                boolean z6 = vucVar3.c;
                                z5 |= z6;
                                if (!z6) {
                                    vucVar2 = vucVar3;
                                }
                            }
                            i7++;
                            z4 |= (!wucVar2.c || wucVar2.d || vucVar3 == null) ? false : true;
                        }
                        if (!z4) {
                            break;
                        }
                        Trace.beginSection(z5 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = uucVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r3) / 1000.0f);
                            uucVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = uucVar.i;
                            EGLSurface eGLSurface = uucVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, uucVar.j);
                            if (vucVar2 != null) {
                                try {
                                    long j = uucVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        bn3 bn3Var = uucVar.m;
                                        int i8 = uucVar.c;
                                        bn3Var.c(i8, i8, vucVar2.a, vucVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        uucVar.q = uptimeMillis;
                                        uucVar.r++;
                                    }
                                } catch (RuntimeException e3) {
                                    e = e3;
                                    z = true;
                                    r16 = true;
                                    fd4.g(e, z);
                                    while (r2 < r0) {
                                    }
                                    uucVar.g.set(false);
                                    if (r16 == false) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    uucVar.g.set(false);
                                    if (b != 0) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = wucVarArr.length;
                            int i9 = 0;
                            boolean z7 = false;
                            boolean z8 = false;
                            while (i9 < length2) {
                                wuc wucVar3 = wucVarArr[i9];
                                if (wucVar3.c && ((vucVar = wucVar3.e) != null || !wucVar3.i)) {
                                    EGLSurface eGLSurface2 = wucVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(uucVar.i, uucVar.l, wucVar3.b, new int[]{12344}, 0);
                                        wucVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (wucVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(uucVar.i, eGLSurface2, eGLSurface2, uucVar.j)) {
                                        EGL14.eglSwapInterval(uucVar.i, 0);
                                        if (EGL14.eglQuerySurface(uucVar.i, wucVar3.h, 12375, uucVar.h, 0) && EGL14.eglQuerySurface(uucVar.i, wucVar3.h, 12374, uucVar.h, r7)) {
                                            int i10 = wucVar3.f;
                                            int[] iArr = uucVar.h;
                                            int i11 = iArr[0];
                                            boolean z9 = (i10 == i11 && wucVar3.g == iArr[r7]) ? false : r7;
                                            wucVar3.f = i11;
                                            wucVar3.g = iArr[r7];
                                            if (vucVar == null) {
                                                if (wucVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(uucVar.i, wucVar3.h) && wucVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    wucVar3.i = r7;
                                                }
                                            } else if (z9 || vucVar.c || wucVar3.j || wucVar3.i || wucVar3.k != uucVar.r || wucVar3.l != 1.0f) {
                                                bn3 bn3Var2 = uucVar.m;
                                                if (vucVar.c) {
                                                    if (vucVar.d) {
                                                        bn3 bn3Var3 = uucVar.n;
                                                        bn3Var3.c(378, 378, vucVar.a, vucVar.b, 0.0f, z7 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        bn3Var2 = bn3Var3;
                                                        z7 = true;
                                                    } else {
                                                        bn3 bn3Var4 = uucVar.o;
                                                        if (bn3Var4 == null) {
                                                            bn3Var4 = new bn3(uucVar.a, 2);
                                                            bn3Var4.C = uucVar.d;
                                                            uucVar.o = bn3Var4;
                                                        }
                                                        bn3 bn3Var5 = bn3Var4;
                                                        int i12 = uucVar.c;
                                                        bn3Var5.c(i12, i12, vucVar.a, vucVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        bn3Var2 = bn3Var5;
                                                        z8 = true;
                                                    }
                                                }
                                                bn3Var2.d(1.0f, 0.0f, wucVar3.f, wucVar3.g);
                                                if (!EGL14.eglSwapBuffers(uucVar.i, wucVar3.h) && wucVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                wucVar3.i = false;
                                                wucVar3.k = uucVar.r;
                                                wucVar3.l = 1.0f;
                                                wucVar3.j = vucVar.c;
                                                wucVar3.d = true;
                                            }
                                        } else if (wucVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (wucVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r7 = 1;
                            }
                            uucVar.g.set(false);
                        } catch (RuntimeException e4) {
                            e = e4;
                            z = true;
                            r16 = true;
                        } catch (Throwable th3) {
                            th = th3;
                            b = 1;
                        }
                        Trace.endSection();
                        return;
                    }
                    uucVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    b = 0;
                }
                break;
            case 13:
                wuc wucVar4 = (wuc) this.b;
                xuc xucVar = wucVar4.a;
                if (xucVar.e == wucVar4) {
                    xucVar.n = false;
                    xucVar.a();
                    return;
                }
                return;
            case 14:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 15:
                owc owcVar = (owc) this.b;
                boolean z10 = owcVar.h != -1;
                if (!z10 && !owcVar.s) {
                    owcVar.c = owcVar.c();
                    owcVar.d = 0.0f;
                }
                if (!z10 && !owcVar.s && owcVar.e <= 1.001f) {
                    z2 = false;
                }
                csc cscVar = owcVar.b;
                float f = owcVar.c;
                float f2 = owcVar.d;
                cscVar.r = f;
                cscVar.s = f2;
                cscVar.w = z2;
                cscVar.x = z2;
                return;
            case 16:
                vwc vwcVar = (vwc) this.b;
                vwcVar.removeSelfFromStack();
                Runnable runnable2 = vwcVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 17:
                ((sj) this.b).requestLayout();
                return;
            case 18:
                ((yxc) this.b).Z();
                return;
            case 19:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (lyc.a.matcher(str).matches()) {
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
                    fd4.g(th5, true);
                    return;
                }
            case 20:
                ((WallpapersListActivity) this.b).E0(false);
                return;
            case 21:
                ((k0d) this.b).invalidateSelf();
                return;
            case 22:
                q0d q0dVar = (q0d) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length3 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length3 += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length3 += q0d.e0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length3 += q0d.e0(file4, null);
                }
                long j2 = length3;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                hm.c3(new w30(q0dVar, j2, file5.exists() ? q0d.e0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 23:
                ((p1d) ((rt5) ((gb) this.b).b).b).w.c();
                return;
            case 24:
                ((l1d) this.b).d(false, true);
                return;
            case 25:
                r1d r1dVar = (r1d) this.b;
                hm.d3(new q1d(r1dVar.a, r1dVar.b, b), 500L);
                return;
            case 26:
                r3d.s((o3d) this.b);
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                l6d l6dVar = (l6d) this.b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + l6dVar.a.getAction() + " finishing.");
                l6dVar.b.trySetResult(null);
                return;
        }
    }
}
