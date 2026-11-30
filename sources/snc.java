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
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.a;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class snc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ snc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        a6d a6dVar = (a6d) this.b;
        Log.w("FirebaseMessaging", "Service took too long to process intent: " + a6dVar.a.getAction() + " finishing.");
        a6dVar.b.trySetResult(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x02d5, code lost:
    
        if ((r11 - r3.p) < (r15 ? 16 : 33)) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r2.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04f2 A[Catch: all -> 0x050b, TRY_LEAVE, TryCatch #7 {all -> 0x050b, blocks: (B:208:0x04eb, B:210:0x04f2), top: B:207:0x04eb }] */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r4v76, types: [org.telegram.tgnet.tl.TL_bots$getProfileWidgetPublicData] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View d;
        ?? r16;
        boolean z;
        luc lucVar;
        em3 em3Var;
        boolean z2;
        boolean z3;
        e3d e3dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = 28;
        luc lucVar2 = null;
        byte b2 = 1;
        ?? r9 = 1;
        switch (this.a) {
            case 0:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 1:
                bu9 bu9Var = (bu9) this.b;
                bu9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = bu9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    bu9Var.b.dispose();
                    bu9Var.b = null;
                }
                Surface surface = bu9Var.c;
                if (surface != null) {
                    surface.release();
                    bu9Var.c = null;
                    return;
                }
                return;
            case 2:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 3:
                TextView[] textViewArr = ((xoc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 4:
                TextView[] textViewArr2 = ((xoc) ((db2) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 5:
                bpc bpcVar = (bpc) this.b;
                if (bpcVar.getVisibility() == 0) {
                    bpcVar.a();
                    return;
                }
                return;
            case 6:
                kpc kpcVar = (kpc) this.b;
                kpcVar.e = Bitmap.createBitmap(kpcVar.getMeasuredWidth(), kpcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(kpcVar.e).drawText(kpcVar.d, kpcVar.getMeasuredWidth() / 2, (int) ((kpcVar.getMeasuredHeight() / 2) - ((kpcVar.a.ascent() + kpcVar.a.descent()) / 2.0f)), kpcVar.a);
                kpcVar.postInvalidate();
                return;
            case 7:
                pqc pqcVar = (pqc) this.b;
                if (pqcVar.q0) {
                    return;
                }
                pqcVar.setVisibility(8);
                pqcVar.s();
                pqc pqcVar2 = pqcVar.a.h;
                if (pqcVar2 != null) {
                    gl.C2(pqcVar2);
                    Log.d("VoiceLive", "overlay removed");
                    return;
                }
                return;
            case 8:
                ktc ktcVar = (ktc) this.b;
                va vaVar = ktcVar.c;
                if (vaVar == null || vaVar.getScrollState() != 0) {
                    return;
                }
                hcc p0 = ktcVar.j.p0();
                if ((p0 == null || p0.getScrollState() == 0) && (d = ktcVar.d(ktcVar.c.f3)) != null) {
                    a66 a66Var = ktcVar.c.f3;
                    a66Var.getClass();
                    int i = new int[]{0, y99.y(d) - a66Var.E()}[1];
                    if (i != 0) {
                        ktcVar.c.z0(0, i, null);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                sm4 sm4Var = (sm4) this.b;
                z09 z09Var = (z09) sm4Var.b;
                y09 y09Var = (y09) sm4Var.c;
                if (y09Var != null) {
                    z09Var.a(y09Var);
                    z09Var.D = 0.0f;
                    sm4Var.c = null;
                    sm4Var.invalidate();
                    return;
                }
                return;
            case 10:
                kuc kucVar = (kuc) this.b;
                muc[] mucVarArr = kucVar.f;
                try {
                    try {
                    } catch (RuntimeException e) {
                        e = e;
                        r16 = false;
                        z = true;
                    }
                    if (mucVarArr.length != 0) {
                        if (kucVar.m == null) {
                            try {
                                kucVar.a();
                            } catch (RuntimeException e2) {
                                e = e2;
                                r16 = false;
                                z = true;
                                try {
                                    yc4.g(e, z);
                                    for (muc mucVar : mucVarArr) {
                                        mucVar.a.post(new snc(mucVar, (byte) 11));
                                    }
                                    kucVar.g.set(false);
                                    if (r16 == false) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    b2 = r16;
                                    kucVar.g.set(false);
                                    if (b2 != 0) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = mucVarArr.length;
                        int i2 = 0;
                        boolean z4 = false;
                        boolean z5 = false;
                        while (i2 < length) {
                            long j = r5;
                            muc mucVar2 = mucVarArr[i2];
                            luc lucVar3 = mucVar2.e;
                            if (mucVar2.c && lucVar3 != null) {
                                boolean z6 = lucVar3.c;
                                z5 |= z6;
                                if (!z6) {
                                    lucVar2 = lucVar3;
                                }
                            }
                            boolean z7 = (!mucVar2.c || mucVar2.d || lucVar3 == null) ? false : true;
                            i2++;
                            r5 = j;
                            z4 |= z7;
                        }
                        long j2 = r5;
                        if (!z4) {
                            break;
                        }
                        Trace.beginSection(z5 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = kucVar.p == j2 ? 0.0f : Math.min(0.1f, (uptimeMillis - r5) / 1000.0f);
                            kucVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = kucVar.i;
                            EGLSurface eGLSurface = kucVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, kucVar.j);
                            if (lucVar2 != null) {
                                try {
                                    long j3 = kucVar.q;
                                    if (j3 == j2 || uptimeMillis - j3 >= 33) {
                                        em3 em3Var2 = kucVar.m;
                                        int i3 = kucVar.c;
                                        em3Var2.c(i3, i3, lucVar2.a, lucVar2.b, 0.0f, j3 == j2 ? 0.0f : (uptimeMillis - j3) / 1000.0f, 1.0f, 0.0f, true);
                                        kucVar.q = uptimeMillis;
                                        kucVar.r++;
                                    }
                                } catch (RuntimeException e3) {
                                    e = e3;
                                    z = true;
                                    r16 = true;
                                    yc4.g(e, z);
                                    while (r1 < r0) {
                                    }
                                    kucVar.g.set(false);
                                    if (r16 == false) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    kucVar.g.set(false);
                                    if (b2 != 0) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = mucVarArr.length;
                            int i4 = 0;
                            boolean z8 = false;
                            boolean z9 = false;
                            while (i4 < length2) {
                                muc mucVar3 = mucVarArr[i4];
                                if (mucVar3.c && ((lucVar = mucVar3.e) != null || !mucVar3.i)) {
                                    EGLSurface eGLSurface2 = mucVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(kucVar.i, kucVar.l, mucVar3.b, new int[]{12344}, 0);
                                        mucVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (mucVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(kucVar.i, eGLSurface2, eGLSurface2, kucVar.j)) {
                                        EGL14.eglSwapInterval(kucVar.i, 0);
                                        if (EGL14.eglQuerySurface(kucVar.i, mucVar3.h, 12375, kucVar.h, 0) && EGL14.eglQuerySurface(kucVar.i, mucVar3.h, 12374, kucVar.h, r9)) {
                                            int i5 = mucVar3.f;
                                            int[] iArr = kucVar.h;
                                            int i6 = iArr[0];
                                            boolean z10 = (i5 == i6 && mucVar3.g == iArr[r9]) ? false : r9;
                                            mucVar3.f = i6;
                                            mucVar3.g = iArr[r9];
                                            if (lucVar == null) {
                                                if (mucVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(kucVar.i, mucVar3.h) && mucVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    mucVar3.i = r9;
                                                }
                                            } else if (z10 || lucVar.c || mucVar3.j || mucVar3.i || mucVar3.k != kucVar.r || mucVar3.l != 1.0f) {
                                                em3 em3Var3 = kucVar.m;
                                                z8 = z8;
                                                z9 = z9;
                                                if (lucVar.c) {
                                                    if (lucVar.d) {
                                                        em3Var = kucVar.n;
                                                        em3Var.c(378, 378, lucVar.a, lucVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z3 = r9;
                                                        z2 = z9;
                                                    } else {
                                                        em3 em3Var4 = kucVar.o;
                                                        if (em3Var4 == null) {
                                                            em3Var4 = new em3(kucVar.a, 2);
                                                            em3Var4.C = kucVar.d;
                                                            kucVar.o = em3Var4;
                                                        }
                                                        em3Var = em3Var4;
                                                        int i7 = kucVar.c;
                                                        em3Var.c(i7, i7, lucVar.a, lucVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z2 = r9;
                                                        z3 = z8;
                                                    }
                                                    em3Var3 = em3Var;
                                                    z8 = z3;
                                                    z9 = z2;
                                                }
                                                em3Var3.d(1.0f, 0.0f, mucVar3.f, mucVar3.g);
                                                if (!EGL14.eglSwapBuffers(kucVar.i, mucVar3.h) && mucVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                mucVar3.i = false;
                                                mucVar3.k = kucVar.r;
                                                mucVar3.l = 1.0f;
                                                mucVar3.j = lucVar.c;
                                                mucVar3.d = true;
                                            }
                                        } else if (mucVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (mucVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i4++;
                                r9 = 1;
                                z8 = z8;
                                z9 = z9;
                            }
                            kucVar.g.set(false);
                        } catch (RuntimeException e4) {
                            e = e4;
                            z = true;
                            r16 = true;
                        } catch (Throwable th3) {
                            th = th3;
                            b2 = 1;
                        }
                        Trace.endSection();
                        return;
                    }
                    kucVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    b2 = 0;
                }
                break;
            case 11:
                muc mucVar4 = (muc) this.b;
                nuc nucVar = mucVar4.a;
                if (nucVar.e == mucVar4) {
                    nucVar.n = false;
                    nucVar.a();
                    return;
                }
                return;
            case 12:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 13:
                ewc ewcVar = (ewc) this.b;
                boolean z11 = ewcVar.h != -1;
                if (!z11 && !ewcVar.s) {
                    ewcVar.c = ewcVar.c();
                    ewcVar.d = 0.0f;
                }
                boolean z12 = z11 || ewcVar.s || ewcVar.e > 1.001f;
                src srcVar = ewcVar.b;
                float f = ewcVar.c;
                float f2 = ewcVar.d;
                srcVar.r = f;
                srcVar.s = f2;
                srcVar.w = z12;
                srcVar.x = z12;
                return;
            case 14:
                jwc jwcVar = (jwc) this.b;
                jwcVar.removeSelfFromStack();
                Runnable runnable = jwcVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                ((ri) this.b).requestLayout();
                return;
            case 16:
                ((oxc) this.b).X();
                return;
            case 17:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (byc.a.matcher(str).matches()) {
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
                    yc4.g(th5, true);
                    return;
                }
            case 18:
                ((WallpapersListActivity) this.b).D0(false);
                return;
            case 19:
                ((zzc) this.b).invalidateSelf();
                return;
            case 20:
                f0d f0dVar = (f0d) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length3 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length3 += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length3 += f0d.c0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length3 += f0d.c0(file4, null);
                }
                long j4 = length3;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                gl.d3(new w20(f0dVar, j4, file5.exists() ? f0d.c0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 21:
                ((e1d) ((ws5) ((fb) this.b).b).b).w.c();
                return;
            case 22:
                ((a1d) this.b).d(false, true);
                return;
            case 23:
                g1d g1dVar = (g1d) this.b;
                gl.e3(new f1d(g1dVar.a, g1dVar.b, b2), 500L);
                return;
            case 24:
                h3d.s((e3d) this.b);
                return;
            case 25:
                g3d g3dVar = (g3d) this.b;
                int i8 = g3dVar.a;
                long j5 = g3dVar.c;
                for (e3d e3dVar2 : h3d.a.values()) {
                    if (e3dVar2.b == i8 && !e3dVar2.k && e3dVar2.z != 0) {
                        if (j5 != 0) {
                            e3dVar = (e3dVar2.o && e3dVar2.n == j5) ? e3dVar2 : null;
                        } else if (e3dVar2.l == g3dVar.b && e3dVar2.d > 0) {
                        }
                        if (e3dVar != null) {
                            h3d.F();
                            return;
                        }
                        int i9 = e3dVar.b;
                        if (j5 != 0) {
                            ?? getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = ce7.s1(i9).o1(j5);
                            getprofilewidgetpublicdata.hash = g3dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = ce7.s1(i9).j1(e3dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = e3dVar.d;
                            tL_messages_getWidgetPublicData2.hash = g3dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        g3dVar.f = ConnectionsManager.getInstance(i8).sendRequest(tL_messages_getWidgetPublicData, new is9(g3dVar, b));
                        return;
                    }
                }
                if (e3dVar != null) {
                }
                break;
            case 26:
                k3d k3dVar = (k3d) this.b;
                synchronized (k3dVar.E.a) {
                    if (!k3dVar.n && k3dVar.e <= 0) {
                        if (k3dVar.E.r() <= 1) {
                            x xVar = k3dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        k3dVar.E.o(k3dVar);
                        k3dVar.E.u();
                        return;
                    }
                    return;
                }
            case 27:
                a();
                return;
            default:
                hba hbaVar = (hba) this.b;
                ((mu9) hbaVar.d).f(new lvb(hbaVar, b));
                return;
        }
    }
}
