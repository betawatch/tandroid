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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        q7g q7gVar = (q7g) this.b;
        WebView webView = (WebView) this.c;
        tw5 tw5Var = (tw5) this.d;
        synchronized (q7gVar.a) {
            if (q7gVar.u || q7gVar.o != webView || q7gVar.p != tw5Var || q7gVar.r) {
                return;
            }
            if (q7gVar.s) {
                xc4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                q7gVar.q();
            } else {
                q7gVar.s = true;
                xc4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                q7gVar.h();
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
                ((VideoPlayerHolderBase) this.b).lambda$release$3((dsb) this.c, (Runnable) this.d);
                return;
            case 2:
                lq8 lq8Var = (lq8) this.b;
                wo4 wo4Var = (wo4) this.c;
                h93 h93Var = (h93) this.d;
                mof mofVar = (mof) lq8Var.c;
                String str = ojf.a;
                m64 m64Var = ((g64) mofVar).a;
                m64Var.S = wo4Var;
                p93 p93Var = m64Var.s;
                cl U = p93Var.U();
                p93Var.V(U, 1017, new l93(U, wo4Var, h93Var, (byte) 23));
                return;
            case 3:
                final me8 me8Var = (me8) this.b;
                Uri uri = (Uri) this.c;
                n57 n57Var = (n57) this.d;
                me8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.A(uri.getQueryParameter("account")).intValue();
                    Object obj3 = sc4.I(intValue).K.get(Utilities.A(uri.getQueryParameter("rid")));
                    rsb rsbVar = new rsb();
                    rsbVar.access_hash = Utilities.B(uri.getQueryParameter("hash")).longValue();
                    rsbVar.id = Utilities.B(uri.getQueryParameter("id")).longValue();
                    rsbVar.size = Utilities.B(uri.getQueryParameter("size")).longValue();
                    rsbVar.dc_id = Utilities.A(uri.getQueryParameter("dc")).intValue();
                    rsbVar.mime_type = uri.getQueryParameter("mime");
                    rsbVar.file_reference = Utilities.w(uri.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
                    jsb jsbVar = new jsb();
                    jsbVar.file_name = uri.getQueryParameter("name");
                    rsbVar.attributes.add(jsbVar);
                    rsbVar.attributes.add(new psb());
                    if (sc4.I(intValue).V(sc4.t(null, rsbVar))) {
                        File B = sc4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(rsbVar.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, tm6.s(sb, rsbVar.id, ".temp")).getAbsolutePath();
                    } else {
                        sc4.I(intValue);
                        absolutePath = sc4.M(rsbVar, null, false, true).getAbsolutePath();
                    }
                    tnVar = new tn(new File(absolutePath), true, rsbVar.size, 1, rsbVar, null, obj3, 0L, intValue, true);
                    me8Var.b = tnVar;
                } else {
                    tnVar = new tn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    me8Var.b = tnVar;
                }
                me8Var.c = tnVar.d[4];
                float f = me8Var.h;
                if (f != 0.0f) {
                    me8Var.e(n57Var, f, me8Var.r);
                    me8Var.h = 0.0f;
                }
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: sof
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        me8 me8Var2 = me8Var;
                        switch (b3) {
                            case 0:
                                me8Var2.a = true;
                                me8Var2.e = null;
                                if (me8Var2.b != null) {
                                    me8Var2.s = true;
                                    PhotoViewer photoViewer = me8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                me8Var2.a = true;
                                me8Var2.e = null;
                                if (me8Var2.b != null) {
                                    me8Var2.s = true;
                                    PhotoViewer photoViewer2 = me8Var2.Q.a;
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
                final me8 me8Var2 = (me8) this.b;
                znf znfVar = (znf) this.c;
                n57 n57Var2 = (n57) this.d;
                me8Var2.getClass();
                if (znfVar.b()) {
                    tnVar2 = new tn(new File(znfVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    me8Var2.b = tnVar2;
                } else {
                    int i4 = yhf.w0;
                    try {
                        i4 = Utilities.A(znfVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = sc4.I(i5).K.get(Utilities.A(znfVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        obj = null;
                    }
                    dsb dsbVar = znfVar.g;
                    if (sc4.I(i5).V(sc4.t(null, dsbVar))) {
                        File B2 = sc4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(dsbVar.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, tm6.s(sb2, dsbVar.id, ".temp")).getAbsolutePath();
                    } else {
                        sc4.I(i5);
                        absolutePath2 = sc4.M(dsbVar, null, false, true).getAbsolutePath();
                    }
                    tnVar2 = new tn(new File(absolutePath2), true, dsbVar.size, 1, dsbVar, null, obj, 0L, i5, true);
                    me8Var2.b = tnVar2;
                }
                me8Var2.c = tnVar2.d[4];
                float f2 = me8Var2.h;
                if (f2 != 0.0f) {
                    me8Var2.e(n57Var2, f2, me8Var2.r);
                    me8Var2.h = 0.0f;
                }
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: sof
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        me8 me8Var22 = me8Var2;
                        switch (b32) {
                            case 0:
                                me8Var22.a = true;
                                me8Var22.e = null;
                                if (me8Var22.b != null) {
                                    me8Var22.s = true;
                                    PhotoViewer photoViewer = me8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                me8Var22.a = true;
                                me8Var22.e = null;
                                if (me8Var22.b != null) {
                                    me8Var22.s = true;
                                    PhotoViewer photoViewer2 = me8Var22.Q.a;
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
                esf esfVar = (esf) this.b;
                TLObject tLObject = (TLObject) this.c;
                ume umeVar = (ume) this.d;
                fpf fpfVar = esfVar.f;
                int i6 = esfVar.b;
                esf.g = System.currentTimeMillis();
                if (tLObject != null) {
                    ptd ptdVar = (ptd) tLObject;
                    i = 0;
                    rd7.w1(i6).o4(ptdVar.users, false);
                    if (!esfVar.d(umeVar.id, ptdVar)) {
                        esfVar.d = 0;
                        esfVar.e = false;
                        return;
                    }
                    jq7.f(i6).k(jq7.E5, new Object[0]);
                } else {
                    i = 0;
                }
                esfVar.d = i;
                if (esfVar.e) {
                    pm.r(fpfVar);
                    pm.i3(fpfVar, 10000L);
                    return;
                }
                return;
            case 6:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (tke) this.d);
                return;
            case 7:
                gue gueVar = (gue) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                gueVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    ld6.l("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context == null ? null : ((EglBase14.Context) context).getRawContext();
                lsf lsfVar = new lsf();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                lsfVar.d = eGLSurface;
                lsfVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr2 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr2, 0, iArr2, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                lsfVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr3 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr3[0] <= 0) {
                    zi4.h("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    zi4.h("eglChooseConfig returned null");
                    return;
                }
                lsfVar.b = eGLConfig;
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
                EGLDisplay eGLDisplay = lsfVar.c;
                EGLConfig eGLConfig2 = lsfVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    zi4.h("Invalid sharedContext");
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
                lsfVar.a = eglCreateContext;
                gueVar.r = lsfVar;
                return;
            case 8:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((bvb) this.c, (String) this.d);
                return;
            case 9:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((jc2) this.c, (NativeInstance) this.d);
                return;
            case 10:
                muf mufVar = (muf) this.b;
                uv5 uv5Var = (uv5) this.c;
                uv5 uv5Var2 = (uv5) this.d;
                mufVar.run();
                uv5Var.N(uv5Var2);
                return;
            case 11:
                sjf sjfVar = (sjf) this.b;
                qm7[] qm7VarArr = (qm7[]) this.c;
                pcd pcdVar = (pcd) this.d;
                if (sjfVar == null) {
                    qm7 qm7Var = qm7VarArr[0];
                    if (qm7Var != null) {
                        qm7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(ku1.ra(pcdVar.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                qm7[] qm7VarArr2 = (qm7[]) this.b;
                qm7VarArr2[0].setOnDismissListener(new ch((w8d) this.c, (pcd) this.d, (byte) 18));
                qm7VarArr2[0].dismiss();
                return;
            case 13:
                sjf sjfVar2 = (sjf) this.b;
                qm7[] qm7VarArr3 = (qm7[]) this.c;
                jcd jcdVar = (jcd) this.d;
                if (sjfVar2 == null) {
                    qm7 qm7Var2 = qm7VarArr3[0];
                    if (qm7Var2 != null) {
                        qm7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(ku1.ra(-jcdVar.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((qjf) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 15:
                yzf yzfVar = (yzf) this.b;
                uzf uzfVar = (uzf) this.c;
                vzf vzfVar = (vzf) this.d;
                yzfVar.b = uzfVar;
                uzfVar.m(yzfVar.c);
                yzfVar.k0 = Float.NaN;
                yzfVar.b(yzfVar.g0, yzfVar.j0);
                yzfVar.e.setVisibility(0);
                vzfVar.run();
                hx8 hx8Var = yzfVar.d;
                if (hx8Var != null) {
                    yzfVar.d = null;
                    hx8Var.run();
                    return;
                }
                return;
            case 16:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((d85) this.c, (xjf) this.d);
                return;
            case 17:
                ((qjf) this.b).a((Long) this.c, (String) this.d);
                return;
            case 18:
                ((qjf) this.b).a((String) this.c, (String) this.d);
                return;
            case 19:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((d85) this.c, (qjf) this.d);
                return;
            case 20:
                t1g t1gVar = (t1g) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                t1gVar.C = false;
                u1g u1gVar = t1gVar.d0;
                boolean z = u1gVar.e1;
                e0g e0gVar = u1gVar.c;
                if (z) {
                    return;
                }
                if (t1gVar.u == null) {
                    t1gVar.u = Bitmap.createBitmap(jq7.K4, jq7.K4, Bitmap.Config.ARGB_8888);
                    if (e0gVar.isShown() && e0gVar.getAlpha() > 0.0f) {
                        s1g s1gVar = t1gVar.r;
                        s1gVar.a(0.0f);
                        s1gVar.b = 1.0f;
                    }
                }
                t1gVar.u.setPixels(iArr5, 0, jq7.K4, 0, 0, jq7.K4, jq7.K4);
                if (bitmap != null && t1gVar.w == null) {
                    t1gVar.w = bitmap;
                }
                if (t1gVar.D) {
                    t1gVar.c();
                }
                u1gVar.h0();
                return;
            case 21:
                f2g f2gVar = (f2g) this.b;
                c cVar = (c) this.c;
                w55 w55Var = (w55) this.d;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f2gVar.getResourceProvider(), f2gVar.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131742475, null);
                alertDialog$Builder.a.X = md6.M0(2131742478, null);
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(md6.M0(2131742480, null), new k78(f2gVar, cVar, w55Var, b));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 22:
                n4g n4gVar = (n4g) this.b;
                m4g m4gVar = (m4g) this.c;
                pm.h3(new l4g(n4gVar, m4gVar, q4g.e(m4gVar.a, new p5b((File) this.d, (byte) 5))));
                return;
            case 23:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        xc4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    xc4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = o5g.a;
                    xc4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    o5g.d = null;
                    ny0 ny0Var = o5g.c;
                    if (ny0Var != null) {
                        ny0Var.dismiss();
                        o5g.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = qm8.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                xc4.b(p.toString());
                BigInteger bigInteger2 = o5g.a;
                if (bArr.length != 272) {
                    xc4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                ll2 ll2Var = o5g.d;
                if (ll2Var != null && Arrays.equals((byte[]) ll2Var.b, copyOfRange)) {
                    xc4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                xc4.b("wear-auth: new session " + o5g.c(copyOfRange) + " from " + str3);
                o5g.d = new ll2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.N1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    ave resourceProvider = T3 != null ? T3.getResourceProvider() : null;
                    ny0 ny0Var2 = o5g.c;
                    if (ny0Var2 != null) {
                        ny0Var2.dismiss();
                        o5g.c = null;
                    }
                    ny0 g = s98.g(1, resourceProvider, context2, false);
                    n5g n5gVar = new n5g(context2);
                    g.Q = n5gVar;
                    int i10 = yhf.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (yhf.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new l5g((byte) 0));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout = new FrameLayout(context2);
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    int M = pm.M(14.0f);
                    int i12 = eve.c5;
                    Drawable Z = eve.Z(M, eve.u0(i12, resourceProvider));
                    bwe M2 = fwe.M(i12);
                    frameLayout2.setBackground(Z);
                    fwe.j(frameLayout2, Z, M2, null, resourceProvider);
                    vf0 vf0Var = new vf0(context2);
                    vf0Var.setRoundRadius(pm.M(14.0f));
                    vf0Var.getImageReceiver().E0 = true;
                    md0 md0Var = new md0((ave) null);
                    int[] iArr6 = {yhf.w0};
                    w8d f3 = yhf.h(iArr6[0]).f();
                    md0Var.p(f3);
                    vf0Var.h(f3, md0Var);
                    frameLayout2.addView(vf0Var, f2i.e(28, 28, jq7.z1));
                    ImageView imageView = new ImageView(context2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    fwe.s(imageView, eve.l5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(R.drawable.arrows_select);
                    frameLayout2.addView(imageView, f2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout.addView(frameLayout2, f2i.e(52, 28, 17));
                    frameLayout.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
                    n5gVar.addView(frameLayout, f2i.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    bai.a(frameLayout);
                    if (arrayList.size() <= 1) {
                        frameLayout.setVisibility(8);
                    }
                    LinearLayout j = s98.j(context2, 1);
                    n5gVar.addView(j, f2i.e(-1, -1, jq7.D1));
                    vf0 vf0Var2 = new vf0(context2);
                    j.addView(vf0Var2, f2i.s(jq7.N1, jq7.N1, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    ut6.e0(i10).g2(vf0Var2, "Utya3D", "😎", "130_130");
                    int i13 = eve.d5;
                    TextView b4 = wdi.b(context2, 20.0f, i13, true, resourceProvider);
                    s98.o(b4, 17, null, 2131742191);
                    j.addView(b4, f2i.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b5 = wdi.b(context2, 14.0f, i13, false, null);
                    s98.o(b5, 17, null, 2131742192);
                    j.addView(b5, f2i.t(-1, -2, 49, 32, 0, 32, 24));
                    e61 g2 = dja.g(24, resourceProvider, context2, true);
                    g2.setText(md6.M0(2131747786, null));
                    j.addView(g2, f2i.t(-1, 48, 7, 12, 12, 12, 8));
                    int i14 = eve.U6;
                    g.q0(i14);
                    g.G(i14);
                    frameLayout.setOnClickListener(new sh(g, frameLayout2, arrayList, iArr6, md0Var, vf0Var, (byte) 5));
                    g2.setOnClickListener(new ppe(g2, iArr6, (byte) 25));
                    o5g.c = g;
                    g.show();
                    return;
                }
                return;
            case 24:
                t6g t6gVar = (t6g) this.b;
                s6g s6gVar = (s6g) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                t6gVar.getClass();
                if (t6g.f != null) {
                    boolean z2 = (s6gVar.d <= 0 || s6gVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        t6gVar.d.put(s6gVar.b, bitmap2);
                        if (z2) {
                            int i15 = s6gVar.d;
                            int i16 = s6gVar.e;
                            if (i15 == 0) {
                                if (i16 == 0) {
                                    s6gVar.d = bitmap2.getWidth();
                                    s6gVar.e = bitmap2.getHeight();
                                } else {
                                    s6gVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * s6gVar.e);
                                }
                            } else if (i16 == 0) {
                                s6gVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * s6gVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) t6g.f.remove(s6gVar.b);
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
                ((x) this.b).q((o9g) this.c, (String) this.d);
                return;
        }
    }
}
