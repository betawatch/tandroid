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
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tlgen.TLMethod_bots_getProfileWidgetPublicData;
import org.telegram.tlgen.TLMethod_messages_getWidgetPublicData;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x02fa, code lost:
    
        if ((r11 - r9.p) < (r15 ? 16 : 33)) goto L169;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0517 A[Catch: all -> 0x0530, TRY_LEAVE, TryCatch #0 {all -> 0x0530, blocks: (B:208:0x0510, B:210:0x0517), top: B:207:0x0510 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r4v36, types: [org.telegram.tlgen.TLMethod_bots_getProfileWidgetPublicData] */
    /* JADX WARN: Type inference failed for: r7v28 */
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
        gfd gfdVar;
        fs3 fs3Var;
        boolean z2;
        boolean z3;
        EditTextBoldCursor editTextBoldCursor;
        lod lodVar;
        TLMethod_messages_getWidgetPublicData tLMethod_messages_getWidgetPublicData;
        gfd gfdVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z4 = true;
        ?? r7 = 1;
        switch (this.a) {
            case 0:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 1:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 2:
                t9a t9aVar = (t9a) this.b;
                t9aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = t9aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    t9aVar.b.dispose();
                    t9aVar.b = null;
                }
                Surface surface = t9aVar.c;
                if (surface != null) {
                    surface.release();
                    t9aVar.c = null;
                    return;
                }
                return;
            case 3:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 4:
                TextView[] textViewArr = ((n9d) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 5:
                TextView[] textViewArr2 = ((n9d) ((f42) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 6:
                s9d s9dVar = (s9d) this.b;
                if (s9dVar.getVisibility() == 0) {
                    s9dVar.a();
                    return;
                }
                return;
            case 7:
                bad badVar = (bad) this.b;
                badVar.e = Bitmap.createBitmap(badVar.getMeasuredWidth(), badVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(badVar.e).drawText(badVar.d, badVar.getMeasuredWidth() / 2, (int) ((badVar.getMeasuredHeight() / 2) - ((badVar.a.ascent() + badVar.a.descent()) / 2.0f)), badVar.a);
                badVar.postInvalidate();
                return;
            case 8:
                hbd hbdVar = (hbd) this.b;
                if (hbdVar.v0) {
                    return;
                }
                hbdVar.setVisibility(8);
                hbdVar.s();
                hbd hbdVar2 = hbdVar.a.h;
                if (hbdVar2 != null) {
                    cn.F2(hbdVar2);
                    tk4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 9:
                ((qdd) this.b).a();
                return;
            case 10:
                eed eedVar = (eed) this.b;
                za zaVar = eedVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                yuc z0 = eedVar.j.z0();
                if ((z0 == null || z0.getScrollState() == 0) && (e = eedVar.e(eedVar.c.i3)) != null) {
                    di6 di6Var = eedVar.c.i3;
                    di6Var.getClass();
                    int i = new int[]{0, gp9.y(e) - di6Var.E()}[1];
                    if (i != 0) {
                        eedVar.c.C0(0, i, null);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                dd ddVar = (dd) this.b;
                lg9 lg9Var = (lg9) ddVar.c;
                kg9 kg9Var = (kg9) ddVar.b;
                if (kg9Var != null) {
                    lg9Var.a(kg9Var);
                    lg9Var.D = 0.0f;
                    ddVar.b = null;
                    ddVar.invalidate();
                    return;
                }
                return;
            case 12:
                ffd ffdVar = (ffd) this.b;
                hfd[] hfdVarArr = ffdVar.f;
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
                if (hfdVarArr.length != 0) {
                    if (ffdVar.m == null) {
                        try {
                            ffdVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z = true;
                            r16 = false;
                            try {
                                tk4.g(e, z);
                                for (hfd hfdVar : hfdVarArr) {
                                    hfdVar.a.post(new g8d(hfdVar, (byte) 13));
                                }
                                ffdVar.g.set(false);
                                if (r16 == false) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                b = r16;
                                ffdVar.g.set(false);
                                if (b != 0) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = hfdVarArr.length;
                    int i2 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i2 < length) {
                        long j = r4;
                        hfd hfdVar2 = hfdVarArr[i2];
                        gfd gfdVar3 = hfdVar2.e;
                        if (hfdVar2.c && gfdVar3 != null) {
                            boolean z7 = gfdVar3.c;
                            z6 |= z7;
                            if (!z7) {
                                gfdVar2 = gfdVar3;
                            }
                        }
                        boolean z8 = (!hfdVar2.c || hfdVar2.d || gfdVar3 == null) ? false : true;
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
                        float min = ffdVar.p == j2 ? 0.0f : Math.min(0.1f, (uptimeMillis - r4) / 1000.0f);
                        ffdVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = ffdVar.i;
                        EGLSurface eGLSurface = ffdVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ffdVar.j);
                        if (gfdVar2 != null) {
                            try {
                                long j3 = ffdVar.q;
                                if (j3 == j2 || uptimeMillis - j3 >= 33) {
                                    fs3 fs3Var2 = ffdVar.m;
                                    int i3 = ffdVar.c;
                                    fs3Var2.c(i3, i3, gfdVar2.a, gfdVar2.b, 0.0f, j3 == j2 ? 0.0f : (uptimeMillis - j3) / 1000.0f, 1.0f, 0.0f, true);
                                    ffdVar.q = uptimeMillis;
                                    ffdVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z = true;
                                r16 = true;
                                tk4.g(e, z);
                                while (r1 < r0) {
                                }
                                ffdVar.g.set(false);
                                if (r16 == false) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                ffdVar.g.set(false);
                                if (b != 0) {
                                }
                                throw th;
                            }
                        }
                        int length2 = hfdVarArr.length;
                        int i4 = 0;
                        boolean z9 = false;
                        boolean z10 = false;
                        while (i4 < length2) {
                            hfd hfdVar3 = hfdVarArr[i4];
                            if (hfdVar3.c && ((gfdVar = hfdVar3.e) != null || !hfdVar3.i)) {
                                EGLSurface eGLSurface2 = hfdVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(ffdVar.i, ffdVar.l, hfdVar3.b, new int[]{12344}, 0);
                                    hfdVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (hfdVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(ffdVar.i, eGLSurface2, eGLSurface2, ffdVar.j)) {
                                    EGL14.eglSwapInterval(ffdVar.i, 0);
                                    if (EGL14.eglQuerySurface(ffdVar.i, hfdVar3.h, 12375, ffdVar.h, 0) && EGL14.eglQuerySurface(ffdVar.i, hfdVar3.h, 12374, ffdVar.h, r7)) {
                                        int i5 = hfdVar3.f;
                                        int[] iArr = ffdVar.h;
                                        int i6 = iArr[0];
                                        boolean z11 = (i5 == i6 && hfdVar3.g == iArr[r7]) ? false : r7;
                                        hfdVar3.f = i6;
                                        hfdVar3.g = iArr[r7];
                                        if (gfdVar == null) {
                                            if (hfdVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(ffdVar.i, hfdVar3.h) && hfdVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                hfdVar3.i = r7;
                                            }
                                        } else if (z11 || gfdVar.c || hfdVar3.j || hfdVar3.i || hfdVar3.k != ffdVar.r || hfdVar3.l != 1.0f) {
                                            fs3 fs3Var3 = ffdVar.m;
                                            z9 = z9;
                                            z10 = z10;
                                            if (gfdVar.c) {
                                                if (gfdVar.d) {
                                                    fs3Var = ffdVar.n;
                                                    fs3Var.c(378, 378, gfdVar.a, gfdVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z3 = r7;
                                                    z2 = z10;
                                                } else {
                                                    fs3 fs3Var4 = ffdVar.o;
                                                    if (fs3Var4 == null) {
                                                        fs3Var4 = new fs3(ffdVar.a, 2);
                                                        fs3Var4.C = ffdVar.d;
                                                        ffdVar.o = fs3Var4;
                                                    }
                                                    fs3Var = fs3Var4;
                                                    int i7 = ffdVar.c;
                                                    fs3Var.c(i7, i7, gfdVar.a, gfdVar.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z2 = r7;
                                                    z3 = z9;
                                                }
                                                fs3Var3 = fs3Var;
                                                z9 = z3;
                                                z10 = z2;
                                            }
                                            fs3Var3.d(1.0f, 0.0f, hfdVar3.f, hfdVar3.g);
                                            if (!EGL14.eglSwapBuffers(ffdVar.i, hfdVar3.h) && hfdVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            hfdVar3.i = false;
                                            hfdVar3.k = ffdVar.r;
                                            hfdVar3.l = 1.0f;
                                            hfdVar3.j = gfdVar.c;
                                            hfdVar3.d = true;
                                        }
                                    } else if (hfdVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (hfdVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i4++;
                            r7 = 1;
                            z9 = z9;
                            z10 = z10;
                        }
                        ffdVar.g.set(false);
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
                ffdVar.g.set(false);
                return;
            case 13:
                hfd hfdVar4 = (hfd) this.b;
                ifd ifdVar = hfdVar4.a;
                if (ifdVar.e == hfdVar4) {
                    ifdVar.n = false;
                    ifdVar.a();
                    return;
                }
                return;
            case 14:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 15:
                ygd ygdVar = (ygd) this.b;
                boolean z12 = ygdVar.h != -1;
                if (!z12 && !ygdVar.s) {
                    ygdVar.c = ygdVar.c();
                    ygdVar.d = 0.0f;
                }
                if (!z12 && !ygdVar.s && ygdVar.e <= 1.001f) {
                    z4 = false;
                }
                lcd lcdVar = ygdVar.b;
                float f = ygdVar.c;
                float f2 = ygdVar.d;
                lcdVar.r = f;
                lcdVar.s = f2;
                lcdVar.w = z4;
                lcdVar.x = z4;
                return;
            case 16:
                ehd ehdVar = (ehd) this.b;
                ehdVar.removeSelfFromStack();
                Runnable runnable = ehdVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 17:
                ((nk) this.b).requestLayout();
                return;
            case 18:
                jid jidVar = (jid) this.b;
                if (jidVar.X && (editTextBoldCursor = jidVar.h) != null && editTextBoldCursor.isAttachedToWindow() && jidVar.h.hasWindowFocus()) {
                    jidVar.h.requestFocus();
                    if (cn.I3(jidVar.h)) {
                        jidVar.X = false;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((pid) this.b).g0();
                return;
            case 20:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (ejd.a.matcher(str).matches()) {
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
                    tk4.g(th5, true);
                    return;
                }
            case 21:
                ((WallpapersListActivity) this.b).M0(false);
                return;
            case 22:
                ync yncVar = (ync) ((jzb) this.b).b;
                long j4 = yncVar.e;
                LinkedHashMap linkedHashMap = re3.a;
                synchronized (re3.class) {
                }
                Locale locale = Locale.US;
                xe4 xe4Var = new xe4("Muxer error", new IllegalStateException(j19.n(j4, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                wg3 wg3Var = yncVar.o;
                if (wg3Var == null) {
                    yncVar.m.E(new ye4().a(), xe4Var);
                    return;
                }
                coc cocVar = wg3Var.q;
                cocVar.getClass();
                cocVar.c(xe4Var);
                return;
            case 23:
                ((dld) this.b).invalidateSelf();
                return;
            case 24:
                jld jldVar = (jld) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length3 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length3 += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length3 += jld.l0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length3 += jld.l0(file4, null);
                }
                long j5 = length3;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                cn.g3(new o50(jldVar, j5, file5.exists() ? jld.l0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 25:
                ((kmd) ((t46) ((jb) this.b).b).b).w.c();
                return;
            case 26:
                ((gmd) this.b).d(false, true);
                return;
            case 27:
                mmd mmdVar = (mmd) this.b;
                cn.h3(new lmd(mmdVar.a, mmdVar.b, b), 500L);
                return;
            case 28:
                ood.s((lod) this.b);
                return;
            default:
                nod nodVar = (nod) this.b;
                int i8 = nodVar.a;
                long j6 = nodVar.c;
                for (lod lodVar2 : ood.a.values()) {
                    if (lodVar2.b == i8 && !lodVar2.k && lodVar2.z != 0) {
                        if (j6 != 0) {
                            lodVar = (lodVar2.o && lodVar2.n == j6) ? lodVar2 : null;
                        } else if (lodVar2.l == nodVar.b && lodVar2.d > 0) {
                        }
                        if (lodVar != null) {
                            ood.E();
                            return;
                        }
                        int i9 = lodVar.b;
                        if (j6 != 0) {
                            ?? tLMethod_bots_getProfileWidgetPublicData = new TLMethod_bots_getProfileWidgetPublicData();
                            tLMethod_bots_getProfileWidgetPublicData.bot = pq7.v1(i9).r1(j6);
                            tLMethod_bots_getProfileWidgetPublicData.hash = nodVar.d;
                            tLMethod_messages_getWidgetPublicData = tLMethod_bots_getProfileWidgetPublicData;
                        } else {
                            TLMethod_messages_getWidgetPublicData tLMethod_messages_getWidgetPublicData2 = new TLMethod_messages_getWidgetPublicData();
                            tLMethod_messages_getWidgetPublicData2.peer = pq7.v1(i9).m1(lodVar.c);
                            tLMethod_messages_getWidgetPublicData2.msg_id = lodVar.d;
                            tLMethod_messages_getWidgetPublicData2.hash = nodVar.d;
                            tLMethod_messages_getWidgetPublicData = tLMethod_messages_getWidgetPublicData2;
                        }
                        nodVar.f = ConnectionsManager.getInstance(i8).sendRequest(tLMethod_messages_getWidgetPublicData, new aka(nodVar, (byte) 29));
                        return;
                    }
                }
                if (lodVar != null) {
                }
                break;
        }
    }
}
