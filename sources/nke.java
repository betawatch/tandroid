// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.util.Pair;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nke implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nke(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        i4f i4fVar = (i4f) this.b;
        WebView webView = (WebView) this.c;
        v76 v76Var = (v76) this.d;
        synchronized (i4fVar.a) {
            if (i4fVar.u || i4fVar.o != webView || i4fVar.p != v76Var || i4fVar.r) {
                return;
            }
            if (i4fVar.s) {
                lk4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                i4fVar.q();
            } else {
                i4fVar.s = true;
                lk4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                i4fVar.h();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        fo foVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        fo foVar2;
        int i;
        int i2;
        EGLContext eglCreateContext;
        Object obj2;
        byte b = 23;
        int i3 = 0;
        switch (this.a) {
            case 0:
                m7b m7bVar = (m7b) this.b;
                bx4 bx4Var = (bx4) this.c;
                we3 we3Var = (we3) this.d;
                oke okeVar = (oke) m7bVar.c;
                String str = ufe.a;
                sd4 sd4Var = ((md4) okeVar).a;
                sd4Var.S = bx4Var;
                ef3 ef3Var = sd4Var.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 1017, new af3(U, bx4Var, we3Var, (byte) 23));
                return;
            case 1:
                final tr8 tr8Var = (tr8) this.b;
                Uri uri = (Uri) this.c;
                hh7 hh7Var = (hh7) this.d;
                tr8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = gk4.I(intValue).K.get(Utilities.z(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.A(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.A(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.A(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.z(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.v(uri.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (gk4.I(intValue).V(gk4.t(null, tL_document))) {
                        File B = gk4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, cz6.q(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        gk4.I(intValue);
                        absolutePath = gk4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    foVar = new fo(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    tr8Var.b = foVar;
                } else {
                    foVar = new fo(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    tr8Var.b = foVar;
                }
                tr8Var.c = foVar.d[4];
                float f = tr8Var.h;
                if (f != 0.0f) {
                    tr8Var.e(hh7Var, f, tr8Var.r);
                    tr8Var.h = 0.0f;
                }
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: uke
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        tr8 tr8Var2 = tr8Var;
                        switch (b3) {
                            case 0:
                                tr8Var2.a = true;
                                tr8Var2.e = null;
                                if (tr8Var2.b != null) {
                                    tr8Var2.s = true;
                                    PhotoViewer photoViewer = tr8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                tr8Var2.a = true;
                                tr8Var2.e = null;
                                if (tr8Var2.b != null) {
                                    tr8Var2.s = true;
                                    PhotoViewer photoViewer2 = tr8Var2.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.m2(true);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                return;
            case 2:
                final tr8 tr8Var2 = (tr8) this.b;
                bke bkeVar = (bke) this.c;
                hh7 hh7Var2 = (hh7) this.d;
                tr8Var2.getClass();
                if (bkeVar.b()) {
                    foVar2 = new fo(new File(bkeVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    tr8Var2.b = foVar2;
                } else {
                    int i4 = aee.w0;
                    try {
                        i4 = Utilities.z(bkeVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = gk4.I(i5).K.get(Utilities.z(bkeVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = bkeVar.g;
                    if (gk4.I(i5).V(gk4.t(null, document))) {
                        File B2 = gk4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, cz6.q(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        gk4.I(i5);
                        absolutePath2 = gk4.M(document, null, false, true).getAbsolutePath();
                    }
                    foVar2 = new fo(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    tr8Var2.b = foVar2;
                }
                tr8Var2.c = foVar2.d[4];
                float f2 = tr8Var2.h;
                if (f2 != 0.0f) {
                    tr8Var2.e(hh7Var2, f2, tr8Var2.r);
                    tr8Var2.h = 0.0f;
                }
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: uke
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        tr8 tr8Var22 = tr8Var2;
                        switch (b32) {
                            case 0:
                                tr8Var22.a = true;
                                tr8Var22.e = null;
                                if (tr8Var22.b != null) {
                                    tr8Var22.s = true;
                                    PhotoViewer photoViewer = tr8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                tr8Var22.a = true;
                                tr8Var22.e = null;
                                if (tr8Var22.b != null) {
                                    tr8Var22.s = true;
                                    PhotoViewer photoViewer2 = tr8Var22.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.m2(true);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                return;
            case 3:
                coe coeVar = (coe) this.b;
                TLObject tLObject = (TLObject) this.c;
                hhd hhdVar = (hhd) this.d;
                u6e u6eVar = coeVar.f;
                int i6 = coeVar.b;
                coe.g = System.currentTimeMillis();
                if (tLObject != null) {
                    toc tocVar = (toc) tLObject;
                    i = 0;
                    wp7.w1(i6).q4(tocVar.users, false);
                    if (!coeVar.d(hhdVar.id, tocVar)) {
                        coeVar.d = 0;
                        coeVar.e = false;
                        return;
                    }
                    q28.f(i6).k(q28.E5, new Object[0]);
                } else {
                    i = 0;
                }
                coeVar.d = i;
                if (coeVar.e) {
                    an.r(u6eVar);
                    an.i3(u6eVar, 10000L);
                    return;
                }
                return;
            case 4:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (ffd) this.d);
                return;
            case 5:
                hpd hpdVar = (hpd) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                hpdVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    no6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context == null ? null : ((EglBase14.Context) context).getRawContext();
                ioe ioeVar = new ioe();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                ioeVar.d = eGLSurface;
                ioeVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr2 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr2, 0, iArr2, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                ioeVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr3 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr3[0] <= 0) {
                    zq4.h("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    zq4.h("eglChooseConfig returned null");
                    return;
                }
                ioeVar.b = eGLConfig;
                int i7 = 0;
                while (true) {
                    if (i7 < iArr.length - 1) {
                        if (iArr[i7] == 12352) {
                            int i8 = iArr[i7 + 1];
                            if (i8 == 4) {
                                i2 = 2;
                            } else if (i8 == 64) {
                                i2 = 3;
                            }
                        } else {
                            i7++;
                        }
                    }
                }
                i2 = 1;
                Logging.d("VoIPEglBase", "Using OpenGL ES version " + i2);
                EGLDisplay eGLDisplay = ioeVar.c;
                EGLConfig eGLConfig2 = ioeVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    zq4.h("Invalid sharedContext");
                    return;
                }
                int[] iArr4 = {12440, i2, 12344};
                if (rawContext == null) {
                    rawContext = EGL14.EGL_NO_CONTEXT;
                }
                synchronized (EglBase.lock) {
                    eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, rawContext, iArr4, 0);
                }
                if (eglCreateContext == EGL14.EGL_NO_CONTEXT) {
                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                ioeVar.a = eglCreateContext;
                hpdVar.r = ioeVar;
                return;
            case 6:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 7:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((vg2) this.c, (NativeInstance) this.d);
                return;
            case 8:
                zqe zqeVar = (zqe) this.b;
                w66 w66Var = (w66) this.c;
                w66 w66Var2 = (w66) this.d;
                zqeVar.run();
                w66Var.N(w66Var2);
                return;
            case 9:
                zfe zfeVar = (zfe) this.b;
                xy7[] xy7VarArr = (xy7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (zfeVar == null) {
                    xy7 xy7Var = xy7VarArr[0];
                    if (xy7Var != null) {
                        xy7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(qx1.ra(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 10:
                xy7[] xy7VarArr2 = (xy7[]) this.b;
                xy7VarArr2[0].setOnDismissListener(new bh((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                xy7VarArr2[0].dismiss();
                return;
            case 11:
                zfe zfeVar2 = (zfe) this.b;
                xy7[] xy7VarArr3 = (xy7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (zfeVar2 == null) {
                    xy7 xy7Var2 = xy7VarArr3[0];
                    if (xy7Var2 != null) {
                        xy7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(qx1.ra(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((xfe) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 13:
                hwe hweVar = (hwe) this.b;
                dwe dweVar = (dwe) this.c;
                ewe eweVar = (ewe) this.d;
                hweVar.b = dweVar;
                dweVar.m(hweVar.c);
                hweVar.k0 = Float.NaN;
                hweVar.b(hweVar.g0, hweVar.j0);
                hweVar.e.setVisibility(0);
                eweVar.run();
                cc9 cc9Var = hweVar.d;
                if (cc9Var != null) {
                    hweVar.d = null;
                    cc9Var.run();
                    return;
                }
                return;
            case 14:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((tg5) this.c, (ege) this.d);
                return;
            case 15:
                ((xfe) this.b).a((Long) this.c, (String) this.d);
                return;
            case 16:
                ((xfe) this.b).a((String) this.c, (String) this.d);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((tg5) this.c, (xfe) this.d);
                return;
            case 18:
                fye fyeVar = (fye) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                fyeVar.C = false;
                gye gyeVar = fyeVar.d0;
                boolean z = gyeVar.e1;
                nwe nweVar = gyeVar.c;
                if (z) {
                    return;
                }
                if (fyeVar.u == null) {
                    fyeVar.u = Bitmap.createBitmap(q28.K4, q28.K4, Bitmap.Config.ARGB_8888);
                    if (nweVar.isShown() && nweVar.getAlpha() > 0.0f) {
                        dye dyeVar = fyeVar.r;
                        dyeVar.a(0.0f);
                        dyeVar.b = 1.0f;
                    }
                }
                fyeVar.u.setPixels(iArr5, 0, q28.K4, 0, 0, q28.K4, q28.K4);
                if (bitmap != null && fyeVar.w == null) {
                    fyeVar.w = bitmap;
                }
                if (fyeVar.D) {
                    fyeVar.c();
                }
                gyeVar.h0();
                return;
            case 19:
                rye ryeVar = (rye) this.b;
                c cVar = (c) this.c;
                ne5 ne5Var = (ne5) this.d;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ryeVar.getResourceProvider(), ryeVar.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131742574, null);
                alertDialog$Builder.a.X = oo6.M0(2131742577, null);
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.j(oo6.M0(2131742579, null), new ek8(ryeVar, cVar, ne5Var, b));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                c1f c1fVar = (c1f) this.b;
                b1f b1fVar = (b1f) this.c;
                an.h3(new a1f(c1fVar, b1fVar, e1f.e(b1fVar.a, new sqb((File) this.d, (byte) 5))));
                return;
            case 21:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        lk4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    lk4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = d2f.a;
                    lk4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    d2f.d = null;
                    d01 d01Var = d2f.c;
                    if (d01Var != null) {
                        d01Var.dismiss();
                        d2f.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = g09.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                lk4.b(p.toString());
                BigInteger bigInteger2 = d2f.a;
                if (bArr.length != 272) {
                    lk4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                iq2 iq2Var = d2f.d;
                if (iq2Var != null && Arrays.equals((byte[]) iq2Var.b, copyOfRange)) {
                    lk4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                lk4.b("wear-auth: new session " + d2f.c(copyOfRange) + " from " + str3);
                d2f.d = new iq2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.N1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    bqd resourceProvider = T3 != null ? T3.getResourceProvider() : null;
                    d01 d01Var2 = d2f.c;
                    if (d01Var2 != null) {
                        d01Var2.dismiss();
                        d2f.c = null;
                    }
                    d01 h = dd9.h(1, resourceProvider, context2, false);
                    c2f c2fVar = new c2f(context2);
                    h.Q = c2fVar;
                    int i10 = aee.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (aee.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new sea((byte) 24));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout = new FrameLayout(context2);
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    int M = an.M(14.0f);
                    int i12 = fqd.c5;
                    Drawable Z = fqd.Z(M, fqd.u0(i12, resourceProvider));
                    drd M2 = hrd.M(i12);
                    frameLayout2.setBackground(Z);
                    hrd.j(frameLayout2, Z, M2, null, resourceProvider);
                    vg0 vg0Var = new vg0(context2);
                    vg0Var.setRoundRadius(an.M(14.0f));
                    vg0Var.getImageReceiver().E0 = true;
                    je0 je0Var = new je0((bqd) null);
                    int[] iArr6 = {aee.w0};
                    TLRPC.User f3 = aee.h(iArr6[0]).f();
                    je0Var.q(f3);
                    vg0Var.g(f3, je0Var);
                    frameLayout2.addView(vg0Var, hyg.e(28, 28, q28.z1));
                    ImageView imageView = new ImageView(context2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    hrd.s(imageView, fqd.l5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(R.drawable.arrows_select);
                    frameLayout2.addView(imageView, hyg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout.addView(frameLayout2, hyg.e(52, 28, 17));
                    frameLayout.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
                    c2fVar.addView(frameLayout, hyg.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    y4h.a(frameLayout);
                    if (arrayList.size() <= 1) {
                        frameLayout.setVisibility(8);
                    }
                    LinearLayout j = dd9.j(context2, 1);
                    c2fVar.addView(j, hyg.e(-1, -1, q28.D1));
                    vg0 vg0Var2 = new vg0(context2);
                    j.addView(vg0Var2, hyg.s(q28.N1, q28.N1, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    c57.e0(i10).g2(vg0Var2, "Utya3D", "😎", "130_130");
                    int i13 = fqd.d5;
                    TextView b4 = q7h.b(context2, 20.0f, i13, true, resourceProvider);
                    dd9.p(b4, 17, null, 2131742290);
                    j.addView(b4, hyg.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b5 = q7h.b(context2, 14.0f, i13, false, null);
                    dd9.p(b5, 17, null, 2131742291);
                    j.addView(b5, hyg.t(-1, -2, 49, 32, 0, 32, 24));
                    y71 g = uwb.g(24, resourceProvider, context2, true);
                    g.setText(oo6.M0(2131747819, null));
                    j.addView(g, hyg.t(-1, 48, 7, 12, 12, 12, 8));
                    int i14 = fqd.U6;
                    h.q0(i14);
                    h.G(i14);
                    frameLayout.setOnClickListener(new rh(h, frameLayout2, arrayList, iArr6, je0Var, vg0Var, (byte) 5));
                    g.setOnClickListener(new kkd(g, iArr6, (byte) 25));
                    d2f.c = h;
                    h.show();
                    return;
                }
                return;
            case 22:
                k3f k3fVar = (k3f) this.b;
                j3f j3fVar = (j3f) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                k3fVar.getClass();
                if (k3f.f != null) {
                    boolean z2 = (j3fVar.d <= 0 || j3fVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        k3fVar.d.put(j3fVar.b, bitmap2);
                        if (z2) {
                            int i15 = j3fVar.d;
                            int i16 = j3fVar.e;
                            if (i15 == 0) {
                                if (i16 == 0) {
                                    j3fVar.d = bitmap2.getWidth();
                                    j3fVar.e = bitmap2.getHeight();
                                } else {
                                    j3fVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * j3fVar.e);
                                }
                            } else if (i16 == 0) {
                                j3fVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * j3fVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) k3f.f.remove(j3fVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            Pair pair = (Pair) obj4;
                            ((ImageReceiver) pair.first).e0(bitmap2);
                            if (z2 && (obj2 = pair.second) != null) {
                                ((Runnable) obj2).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                a();
                return;
            default:
                ((x) this.b).q((j6f) this.c, (String) this.d);
                return;
        }
    }
}
