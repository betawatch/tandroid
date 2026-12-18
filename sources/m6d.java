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
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.l != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        dmd dmdVar = (dmd) this.b;
        synchronized (dmdVar.H.a) {
            if (!dmdVar.n && dmdVar.e <= 0) {
                if (dmdVar.H.s() <= 1) {
                    x xVar = dmdVar.H;
                    if (xVar.k) {
                    }
                }
                dmdVar.H.p(dmdVar);
                dmdVar.H.w();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x030c, code lost:
    
        if ((r11 - r9.p) < (r15 ? 16 : 33)) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0529 A[Catch: all -> 0x0542, TRY_LEAVE, TryCatch #0 {all -> 0x0542, blocks: (B:197:0x0522, B:199:0x0529), top: B:196:0x0522 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r4v36, types: [org.telegram.tgnet.tl.TL_bots$getProfileWidgetPublicData] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        ?? r16;
        boolean z;
        scd scdVar;
        br3 br3Var;
        boolean z2;
        boolean z3;
        xld xldVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        scd scdVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z4 = true;
        ?? r7 = 1;
        switch (this.a) {
            case 0:
                e8a e8aVar = (e8a) this.b;
                e8aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = e8aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    e8aVar.b.dispose();
                    e8aVar.b = null;
                }
                Surface surface = e8aVar.c;
                if (surface != null) {
                    surface.release();
                    e8aVar.c = null;
                    return;
                }
                return;
            case 1:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 2:
                TextView[] textViewArr = ((b7d) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 3:
                TextView[] textViewArr2 = ((b7d) ((i32) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 4:
                f7d f7dVar = (f7d) this.b;
                if (f7dVar.getVisibility() == 0) {
                    f7dVar.a();
                    return;
                }
                return;
            case 5:
                p7d p7dVar = (p7d) this.b;
                p7dVar.e = Bitmap.createBitmap(p7dVar.getMeasuredWidth(), p7dVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(p7dVar.e).drawText(p7dVar.d, p7dVar.getMeasuredWidth() / 2, (int) ((p7dVar.getMeasuredHeight() / 2) - ((p7dVar.a.ascent() + p7dVar.a.descent()) / 2.0f)), p7dVar.a);
                p7dVar.postInvalidate();
                return;
            case 6:
                v8d v8dVar = (v8d) this.b;
                if (v8dVar.v0) {
                    return;
                }
                v8dVar.setVisibility(8);
                v8dVar.s();
                v8d v8dVar2 = v8dVar.a.h;
                if (v8dVar2 != null) {
                    cm.E2(v8dVar2);
                    pj4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 7:
                ((dbd) this.b).a();
                return;
            case 8:
                rbd rbdVar = (rbd) this.b;
                za zaVar = rbdVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                qsc y0 = rbdVar.j.y0();
                if ((y0 == null || y0.getScrollState() == 0) && (e = rbdVar.e(rbdVar.c.j3)) != null) {
                    ug6 ug6Var = rbdVar.c.j3;
                    ug6Var.getClass();
                    int i = new int[]{0, nn9.y(e) - ug6Var.E()}[1];
                    if (i != 0) {
                        rbdVar.c.C0(0, i, null);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                dt1 dt1Var = (dt1) this.b;
                se9 se9Var = (se9) dt1Var.b;
                re9 re9Var = (re9) dt1Var.c;
                if (re9Var != null) {
                    se9Var.a(re9Var);
                    se9Var.D = 0.0f;
                    dt1Var.c = null;
                    dt1Var.invalidate();
                    return;
                }
                return;
            case 10:
                rcd rcdVar = (rcd) this.b;
                tcd[] tcdVarArr = rcdVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        r16 = false;
                        z = true;
                    }
                    if (tcdVarArr.length != 0) {
                        if (rcdVar.m == null) {
                            try {
                                rcdVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z = true;
                                r16 = false;
                                try {
                                    pj4.g(e, z);
                                    for (tcd tcdVar : tcdVarArr) {
                                        tcdVar.a.post(new m6d(tcdVar, (byte) 11));
                                    }
                                    rcdVar.g.set(false);
                                    if (r16 == false) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    b = r16;
                                    rcdVar.g.set(false);
                                    if (b != 0) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = tcdVarArr.length;
                        int i2 = 0;
                        boolean z5 = false;
                        boolean z6 = false;
                        while (i2 < length) {
                            long j = r4;
                            tcd tcdVar2 = tcdVarArr[i2];
                            scd scdVar3 = tcdVar2.e;
                            if (tcdVar2.c && scdVar3 != null) {
                                boolean z7 = scdVar3.c;
                                z6 |= z7;
                                if (!z7) {
                                    scdVar2 = scdVar3;
                                }
                            }
                            boolean z8 = (!tcdVar2.c || tcdVar2.d || scdVar3 == null) ? false : true;
                            i2++;
                            r4 = j;
                            z5 |= z8;
                        }
                        long j2 = r4;
                        if (!z5) {
                            break;
                        }
                        Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = rcdVar.p == j2 ? 0.0f : Math.min(0.1f, (uptimeMillis - r4) / 1000.0f);
                            rcdVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = rcdVar.i;
                            EGLSurface eGLSurface = rcdVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, rcdVar.j);
                            if (scdVar2 != null) {
                                try {
                                    long j3 = rcdVar.q;
                                    if (j3 == j2 || uptimeMillis - j3 >= 33) {
                                        br3 br3Var2 = rcdVar.m;
                                        int i3 = rcdVar.c;
                                        br3Var2.c(i3, i3, scdVar2.a, scdVar2.b, 0.0f, j3 == j2 ? 0.0f : (uptimeMillis - j3) / 1000.0f, 1.0f, 0.0f, true);
                                        rcdVar.q = uptimeMillis;
                                        rcdVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z = true;
                                    r16 = true;
                                    pj4.g(e, z);
                                    while (r1 < r0) {
                                    }
                                    rcdVar.g.set(false);
                                    if (r16 == false) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    rcdVar.g.set(false);
                                    if (b != 0) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = tcdVarArr.length;
                            int i4 = 0;
                            boolean z9 = false;
                            boolean z10 = false;
                            while (i4 < length2) {
                                tcd tcdVar3 = tcdVarArr[i4];
                                if (tcdVar3.c && ((scdVar = tcdVar3.e) != null || !tcdVar3.i)) {
                                    EGLSurface eGLSurface2 = tcdVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(rcdVar.i, rcdVar.l, tcdVar3.b, new int[]{12344}, 0);
                                        tcdVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (tcdVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(rcdVar.i, eGLSurface2, eGLSurface2, rcdVar.j)) {
                                        EGL14.eglSwapInterval(rcdVar.i, 0);
                                        if (EGL14.eglQuerySurface(rcdVar.i, tcdVar3.h, 12375, rcdVar.h, 0) && EGL14.eglQuerySurface(rcdVar.i, tcdVar3.h, 12374, rcdVar.h, r7)) {
                                            int i5 = tcdVar3.f;
                                            int[] iArr = rcdVar.h;
                                            int i6 = iArr[0];
                                            boolean z11 = (i5 == i6 && tcdVar3.g == iArr[r7]) ? false : r7;
                                            tcdVar3.f = i6;
                                            tcdVar3.g = iArr[r7];
                                            if (scdVar == null) {
                                                if (tcdVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(rcdVar.i, tcdVar3.h) && tcdVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    tcdVar3.i = r7;
                                                }
                                            } else if (z11 || scdVar.c || tcdVar3.j || tcdVar3.i || tcdVar3.k != rcdVar.r || tcdVar3.l != 1.0f) {
                                                br3 br3Var3 = rcdVar.m;
                                                z9 = z9;
                                                z10 = z10;
                                                if (scdVar.c) {
                                                    if (scdVar.d) {
                                                        br3Var = rcdVar.n;
                                                        br3Var.c(378, 378, scdVar.a, scdVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z3 = r7;
                                                        z2 = z10;
                                                    } else {
                                                        br3 br3Var4 = rcdVar.o;
                                                        if (br3Var4 == null) {
                                                            br3Var4 = new br3(rcdVar.a, 2);
                                                            br3Var4.C = rcdVar.d;
                                                            rcdVar.o = br3Var4;
                                                        }
                                                        br3Var = br3Var4;
                                                        int i7 = rcdVar.c;
                                                        br3Var.c(i7, i7, scdVar.a, scdVar.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z2 = r7;
                                                        z3 = z9;
                                                    }
                                                    br3Var3 = br3Var;
                                                    z9 = z3;
                                                    z10 = z2;
                                                }
                                                br3Var3.d(1.0f, 0.0f, tcdVar3.f, tcdVar3.g);
                                                if (!EGL14.eglSwapBuffers(rcdVar.i, tcdVar3.h) && tcdVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                tcdVar3.i = false;
                                                tcdVar3.k = rcdVar.r;
                                                tcdVar3.l = 1.0f;
                                                tcdVar3.j = scdVar.c;
                                                tcdVar3.d = true;
                                            }
                                        } else if (tcdVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (tcdVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i4++;
                                r7 = 1;
                                z9 = z9;
                                z10 = z10;
                            }
                            rcdVar.g.set(false);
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
                    rcdVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    b = 0;
                }
                break;
            case 11:
                tcd tcdVar4 = (tcd) this.b;
                ucd ucdVar = tcdVar4.a;
                if (ucdVar.e == tcdVar4) {
                    ucdVar.n = false;
                    ucdVar.a();
                    return;
                }
                return;
            case 12:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 13:
                led ledVar = (led) this.b;
                boolean z12 = ledVar.h != -1;
                if (!z12 && !ledVar.s) {
                    ledVar.c = ledVar.c();
                    ledVar.d = 0.0f;
                }
                if (!z12 && !ledVar.s && ledVar.e <= 1.001f) {
                    z4 = false;
                }
                z9d z9dVar = ledVar.b;
                float f = ledVar.c;
                float f2 = ledVar.d;
                z9dVar.r = f;
                z9dVar.s = f2;
                z9dVar.w = z4;
                z9dVar.x = z4;
                return;
            case 14:
                red redVar = (red) this.b;
                redVar.removeSelfFromStack();
                Runnable runnable = redVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                ((nj) this.b).requestLayout();
                return;
            case 16:
                ((bgd) this.b).g0();
                return;
            case 17:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (pgd.a.matcher(str).matches()) {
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
                    pj4.g(th5, true);
                    return;
                }
            case 18:
                ((WallpapersListActivity) this.b).M0(false);
                return;
            case 19:
                ulc ulcVar = (ulc) ((t6c) this.b).b;
                long j4 = ulcVar.e;
                LinkedHashMap linkedHashMap = nd3.a;
                synchronized (nd3.class) {
                }
                Locale locale = Locale.US;
                td4 td4Var = new td4("Muxer error", new IllegalStateException(wz8.n(j4, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                sf3 sf3Var = ulcVar.o;
                if (sf3Var == null) {
                    ulcVar.m.G(new ud4().a(), td4Var);
                    return;
                }
                ylc ylcVar = sf3Var.q;
                ylcVar.getClass();
                ylcVar.c(td4Var);
                return;
            case 20:
                ((oid) this.b).invalidateSelf();
                return;
            case 21:
                uid uidVar = (uid) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length3 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length3 += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length3 += uid.l0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length3 += uid.l0(file4, null);
                }
                long j5 = length3;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                cm.f3(new o40(uidVar, j5, file5.exists() ? uid.l0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 22:
                ((vjd) ((m36) ((jb) this.b).b).b).w.c();
                return;
            case 23:
                ((rjd) this.b).d(false, true);
                return;
            case 24:
                xjd xjdVar = (xjd) this.b;
                cm.g3(new wjd(xjdVar.a, xjdVar.b, b), 500L);
                return;
            case 25:
                amd.s((xld) this.b);
                return;
            case 26:
                zld zldVar = (zld) this.b;
                int i8 = zldVar.a;
                long j6 = zldVar.c;
                for (xld xldVar2 : amd.a.values()) {
                    if (xldVar2.b == i8 && !xldVar2.k && xldVar2.z != 0) {
                        if (j6 != 0) {
                            xldVar = (xldVar2.o && xldVar2.n == j6) ? xldVar2 : null;
                        } else if (xldVar2.l == zldVar.b && xldVar2.d > 0) {
                        }
                        if (xldVar != null) {
                            amd.F();
                            return;
                        }
                        int i9 = xldVar.b;
                        if (j6 != 0) {
                            ?? getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = ep7.s1(i9).o1(j6);
                            getprofilewidgetpublicdata.hash = zldVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = ep7.s1(i9).j1(xldVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = xldVar.d;
                            tL_messages_getWidgetPublicData2.hash = zldVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        zldVar.f = ConnectionsManager.getInstance(i8).sendRequest(tL_messages_getWidgetPublicData, new cjd(zldVar, b));
                        return;
                    }
                }
                if (xldVar != null) {
                }
                break;
            case 27:
                a();
                return;
            case 28:
                sod sodVar = (sod) this.b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + sodVar.a.getAction() + " finishing.");
                sodVar.b.trySetResult(null);
                return;
            default:
                zjd zjdVar = (zjd) this.b;
                ((p8a) zjdVar.e).h(new emd(zjdVar, (byte) 4));
                return;
        }
    }
}
