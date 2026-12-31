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
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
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
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gmf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gmf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        v7g v7gVar = (v7g) this.b;
        WebView webView = (WebView) this.c;
        vy5 vy5Var = (vy5) this.d;
        synchronized (v7gVar.a) {
            if (v7gVar.u || v7gVar.o != webView || v7gVar.p != vy5Var || v7gVar.r) {
                return;
            }
            if (v7gVar.s) {
                qe4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                v7gVar.q();
            } else {
                v7gVar.s = true;
                qe4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                v7gVar.h();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        tn tnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        tn tnVar2;
        int i;
        int i2;
        EGLContext eglCreateContext;
        Object obj2;
        byte b = 23;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 1:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 2:
                xc9 xc9Var = (xc9) this.b;
                qq4 qq4Var = (qq4) this.c;
                ma3 ma3Var = (ma3) this.d;
                nof nofVar = (nof) xc9Var.c;
                String str = pjf.a;
                e84 e84Var = ((y74) nofVar).a;
                e84Var.S = qq4Var;
                ua3 ua3Var = e84Var.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1017, new qa3(U, qq4Var, ma3Var, (byte) 23));
                return;
            case 3:
                final gh8 gh8Var = (gh8) this.b;
                Uri uri = (Uri) this.c;
                z77 z77Var = (z77) this.d;
                gh8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.A(uri.getQueryParameter("account")).intValue();
                    Object obj3 = le4.I(intValue).K.get(Utilities.A(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.B(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.B(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.B(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.A(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.w(uri.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
                    mvb mvbVar = new mvb();
                    mvbVar.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(mvbVar);
                    tL_document.attributes.add(new qvb());
                    if (le4.I(intValue).V(le4.t(null, tL_document))) {
                        File B = le4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, zo6.r(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        le4.I(intValue);
                        absolutePath = le4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    tnVar = new tn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    gh8Var.b = tnVar;
                } else {
                    tnVar = new tn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    gh8Var.b = tnVar;
                }
                gh8Var.c = tnVar.d[4];
                float f = gh8Var.h;
                if (f != 0.0f) {
                    gh8Var.e(z77Var, f, gh8Var.r);
                    gh8Var.h = 0.0f;
                }
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: uof
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        gh8 gh8Var2 = gh8Var;
                        switch (b3) {
                            case 0:
                                gh8Var2.a = true;
                                gh8Var2.e = null;
                                if (gh8Var2.b != null) {
                                    gh8Var2.s = true;
                                    PhotoViewer photoViewer = gh8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                gh8Var2.a = true;
                                gh8Var2.e = null;
                                if (gh8Var2.b != null) {
                                    gh8Var2.s = true;
                                    PhotoViewer photoViewer2 = gh8Var2.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.m9;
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
            case 4:
                final gh8 gh8Var2 = (gh8) this.b;
                aof aofVar = (aof) this.c;
                z77 z77Var2 = (z77) this.d;
                gh8Var2.getClass();
                if (aofVar.b()) {
                    tnVar2 = new tn(new File(aofVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    gh8Var2.b = tnVar2;
                } else {
                    int i4 = zhf.w0;
                    try {
                        i4 = Utilities.A(aofVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = le4.I(i5).K.get(Utilities.A(aofVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = aofVar.g;
                    if (le4.I(i5).V(le4.t(null, document))) {
                        File B2 = le4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, zo6.r(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        le4.I(i5);
                        absolutePath2 = le4.M(document, null, false, true).getAbsolutePath();
                    }
                    tnVar2 = new tn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    gh8Var2.b = tnVar2;
                }
                gh8Var2.c = tnVar2.d[4];
                float f2 = gh8Var2.h;
                if (f2 != 0.0f) {
                    gh8Var2.e(z77Var2, f2, gh8Var2.r);
                    gh8Var2.h = 0.0f;
                }
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: uof
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        gh8 gh8Var22 = gh8Var2;
                        switch (b32) {
                            case 0:
                                gh8Var22.a = true;
                                gh8Var22.e = null;
                                if (gh8Var22.b != null) {
                                    gh8Var22.s = true;
                                    PhotoViewer photoViewer = gh8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                gh8Var22.a = true;
                                gh8Var22.e = null;
                                if (gh8Var22.b != null) {
                                    gh8Var22.s = true;
                                    PhotoViewer photoViewer2 = gh8Var22.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.m9;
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
            case 5:
                gsf gsfVar = (gsf) this.b;
                TLObject tLObject = (TLObject) this.c;
                mme mmeVar = (mme) this.d;
                tof tofVar = gsfVar.f;
                int i6 = gsfVar.b;
                gsf.g = System.currentTimeMillis();
                if (tLObject != null) {
                    ktd ktdVar = (ktd) tLObject;
                    i = 0;
                    gg7.w1(i6).o4(ktdVar.users, false);
                    if (!gsfVar.d(mmeVar.id, ktdVar)) {
                        gsfVar.d = 0;
                        gsfVar.e = false;
                        return;
                    }
                    ws7.f(i6).k(ws7.E5, new Object[0]);
                } else {
                    i = 0;
                }
                gsfVar.d = i;
                if (gsfVar.e) {
                    pm.r(tofVar);
                    pm.i3(tofVar, 10000L);
                    return;
                }
                return;
            case 6:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (lke) this.d);
                return;
            case 7:
                cue cueVar = (cue) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                cueVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    qf6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context == null ? null : ((EglBase14.Context) context).getRawContext();
                nsf nsfVar = new nsf();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                nsfVar.d = eGLSurface;
                nsfVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr2 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr2, 0, iArr2, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                nsfVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr3 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr3[0] <= 0) {
                    tk4.h("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    tk4.h("eglChooseConfig returned null");
                    return;
                }
                nsfVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = nsfVar.c;
                EGLConfig eGLConfig2 = nsfVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    tk4.h("Invalid sharedContext");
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
                nsfVar.a = eglCreateContext;
                cueVar.r = nsfVar;
                return;
            case 8:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((jxb) this.c, (String) this.d);
                return;
            case 9:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ed2) this.c, (NativeInstance) this.d);
                return;
            case 10:
                ouf oufVar = (ouf) this.b;
                wx5 wx5Var = (wx5) this.c;
                wx5 wx5Var2 = (wx5) this.d;
                oufVar.run();
                wx5Var.N(wx5Var2);
                return;
            case 11:
                tjf tjfVar = (tjf) this.b;
                ep7[] ep7VarArr = (ep7[]) this.c;
                lcd lcdVar = (lcd) this.d;
                if (tjfVar == null) {
                    ep7 ep7Var = ep7VarArr[0];
                    if (ep7Var != null) {
                        ep7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(wu1.ra(lcdVar.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ep7[] ep7VarArr2 = (ep7[]) this.b;
                ep7VarArr2[0].setOnDismissListener(new ah((s8d) this.c, (lcd) this.d, (byte) 18));
                ep7VarArr2[0].dismiss();
                return;
            case 13:
                tjf tjfVar2 = (tjf) this.b;
                ep7[] ep7VarArr3 = (ep7[]) this.c;
                dcd dcdVar = (dcd) this.d;
                if (tjfVar2 == null) {
                    ep7 ep7Var2 = ep7VarArr3[0];
                    if (ep7Var2 != null) {
                        ep7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(wu1.ra(-dcdVar.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((rjf) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 15:
                c0g c0gVar = (c0g) this.b;
                yzf yzfVar = (yzf) this.c;
                zzf zzfVar = (zzf) this.d;
                c0gVar.b = yzfVar;
                yzfVar.m(c0gVar.c);
                c0gVar.k0 = Float.NaN;
                c0gVar.b(c0gVar.g0, c0gVar.j0);
                c0gVar.e.setVisibility(0);
                zzfVar.run();
                q09 q09Var = c0gVar.d;
                if (q09Var != null) {
                    c0gVar.d = null;
                    q09Var.run();
                    return;
                }
                return;
            case 16:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((z95) this.c, (yjf) this.d);
                return;
            case 17:
                ((rjf) this.b).a((Long) this.c, (String) this.d);
                return;
            case 18:
                ((rjf) this.b).a((String) this.c, (String) this.d);
                return;
            case 19:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((z95) this.c, (rjf) this.d);
                return;
            case 20:
                x1g x1gVar = (x1g) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                x1gVar.C = false;
                y1g y1gVar = x1gVar.d0;
                boolean z = y1gVar.e1;
                i0g i0gVar = y1gVar.c;
                if (z) {
                    return;
                }
                if (x1gVar.u == null) {
                    x1gVar.u = Bitmap.createBitmap(ws7.K4, ws7.K4, Bitmap.Config.ARGB_8888);
                    if (i0gVar.isShown() && i0gVar.getAlpha() > 0.0f) {
                        w1g w1gVar = x1gVar.r;
                        w1gVar.a(0.0f);
                        w1gVar.b = 1.0f;
                    }
                }
                x1gVar.u.setPixels(iArr5, 0, ws7.K4, 0, 0, ws7.K4, ws7.K4);
                if (bitmap != null && x1gVar.w == null) {
                    x1gVar.w = bitmap;
                }
                if (x1gVar.D) {
                    x1gVar.c();
                }
                y1gVar.h0();
                return;
            case 21:
                j2g j2gVar = (j2g) this.b;
                c cVar = (c) this.c;
                s75 s75Var = (s75) this.d;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j2gVar.getResourceProvider(), j2gVar.getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131742537, null);
                alertDialog$Builder.a.X = rf6.M0(2131742540, null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131742542, null), new da8(j2gVar, cVar, s75Var, b));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 22:
                q4g q4gVar = (q4g) this.b;
                p4g p4gVar = (p4g) this.c;
                pm.h3(new o4g(q4gVar, p4gVar, s4g.e(p4gVar.a, new yab((File) this.d, (byte) 5))));
                return;
            case 23:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        qe4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    qe4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = s5g.a;
                    qe4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    s5g.d = null;
                    sy0 sy0Var = s5g.c;
                    if (sy0Var != null) {
                        sy0Var.dismiss();
                        s5g.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = qp8.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                qe4.b(p.toString());
                BigInteger bigInteger2 = s5g.a;
                if (bArr.length != 272) {
                    qe4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                hm2 hm2Var = s5g.d;
                if (hm2Var != null && Arrays.equals((byte[]) hm2Var.b, copyOfRange)) {
                    qe4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                qe4.b("wear-auth: new session " + s5g.c(copyOfRange) + " from " + str3);
                s5g.d = new hm2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.N1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    wue resourceProvider = T3 != null ? T3.getResourceProvider() : null;
                    sy0 sy0Var2 = s5g.c;
                    if (sy0Var2 != null) {
                        sy0Var2.dismiss();
                        s5g.c = null;
                    }
                    sy0 g = dd8.g(1, resourceProvider, context2, false);
                    r5g r5gVar = new r5g(context2);
                    g.Q = r5gVar;
                    int i10 = zhf.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (zhf.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new p5g((byte) 0));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout = new FrameLayout(context2);
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    int M = pm.M(14.0f);
                    int i12 = ave.c5;
                    Drawable Z = ave.Z(M, ave.u0(i12, resourceProvider));
                    xve M2 = bwe.M(i12);
                    frameLayout2.setBackground(Z);
                    bwe.j(frameLayout2, Z, M2, null, resourceProvider);
                    wf0 wf0Var = new wf0(context2);
                    wf0Var.setRoundRadius(pm.M(14.0f));
                    wf0Var.getImageReceiver().E0 = true;
                    nd0 nd0Var = new nd0((wue) null);
                    int[] iArr6 = {zhf.w0};
                    s8d f3 = zhf.h(iArr6[0]).f();
                    nd0Var.p(f3);
                    wf0Var.g(f3, nd0Var);
                    frameLayout2.addView(wf0Var, g2i.e(28, 28, ws7.z1));
                    ImageView imageView = new ImageView(context2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    bwe.s(imageView, ave.l5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(R.drawable.arrows_select);
                    frameLayout2.addView(imageView, g2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout.addView(frameLayout2, g2i.e(52, 28, 17));
                    frameLayout.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
                    r5gVar.addView(frameLayout, g2i.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    u8i.a(frameLayout);
                    if (arrayList.size() <= 1) {
                        frameLayout.setVisibility(8);
                    }
                    LinearLayout j = dd8.j(context2, 1);
                    r5gVar.addView(j, g2i.e(-1, -1, ws7.D1));
                    wf0 wf0Var2 = new wf0(context2);
                    j.addView(wf0Var2, g2i.s(ws7.N1, ws7.N1, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    cw6.e0(i10).g2(wf0Var2, "Utya3D", "😎", "130_130");
                    int i13 = ave.d5;
                    TextView b4 = nci.b(context2, 20.0f, i13, true, resourceProvider);
                    dd8.o(b4, 17, null, 2131742253);
                    j.addView(b4, g2i.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b5 = nci.b(context2, 14.0f, i13, false, null);
                    dd8.o(b5, 17, null, 2131742254);
                    j.addView(b5, g2i.t(-1, -2, 49, 32, 0, 32, 24));
                    k61 i14 = loa.i(24, resourceProvider, context2, true);
                    i14.setText(rf6.M0(2131747786, null));
                    j.addView(i14, g2i.t(-1, 48, 7, 12, 12, 12, 8));
                    int i15 = ave.U6;
                    g.p0(i15);
                    g.F(i15);
                    frameLayout.setOnClickListener(new qh(g, frameLayout2, arrayList, iArr6, nd0Var, wf0Var, (byte) 5));
                    i14.setOnClickListener(new kpe(i14, iArr6, (byte) 25));
                    s5g.c = g;
                    g.show();
                    return;
                }
                return;
            case 24:
                x6g x6gVar = (x6g) this.b;
                w6g w6gVar = (w6g) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                x6gVar.getClass();
                if (x6g.f != null) {
                    boolean z2 = (w6gVar.d <= 0 || w6gVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        x6gVar.d.put(w6gVar.b, bitmap2);
                        if (z2) {
                            int i16 = w6gVar.d;
                            int i17 = w6gVar.e;
                            if (i16 == 0) {
                                if (i17 == 0) {
                                    w6gVar.d = bitmap2.getWidth();
                                    w6gVar.e = bitmap2.getHeight();
                                } else {
                                    w6gVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * w6gVar.e);
                                }
                            } else if (i17 == 0) {
                                w6gVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * w6gVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) x6g.f.remove(w6gVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            Pair pair = (Pair) obj4;
                            ((ImageReceiver) pair.first).d0(bitmap2);
                            if (z2 && (obj2 = pair.second) != null) {
                                ((Runnable) obj2).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                a();
                return;
            default:
                ((x) this.b).q((t9g) this.c, (String) this.d);
                return;
        }
    }
}
