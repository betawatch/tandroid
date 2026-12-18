// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pf9 implements if9, zzc, ck, uy5, uc9, j0d, tc9, kza, zm0, km6, zac, mfa, w95, h9, n3d, WebMessageListenerBoundaryInterface, qp9, hra, u9 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ pf9(di4 di4Var, String[] strArr) {
        this.a = (byte) 29;
        this.b = strArr;
    }

    @Override // w95
    public final void A(int i, int i2, float f, float f2, Matrix matrix) {
        ((rt7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // kza
    public final void A0() {
        ((m0b) this.b).h.a(-1);
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        ((tw9) this.b).E0(i, i2, z);
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void C(aqa aqaVar, int i) {
    }

    @Override // zm0
    public final int C1() {
        zm0 D = D();
        zm0 N = N();
        int C1 = D != null ? D.C1() : 0;
        if (N != null) {
            return lq2.f(((i3b) this.b).a, N.C1(), C1);
        }
        return C1;
    }

    public final zm0 D() {
        me7 me7Var = ((i3b) this.b).d;
        if (me7Var != null) {
            return me7Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // kza
    public final c8 E0(String str) {
        g3b g3bVar = ((m0b) this.b).h;
        return g3bVar.d(0, 0, null, str, true, true, g3bVar.q0);
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void F(aqa aqaVar, int i) {
    }

    @Override // km6
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                break;
            default:
                od8 od8Var = (od8) nm6Var;
                t16 t16Var = (t16) this.b;
                if (t16Var.a) {
                    im6 a = t16.a(od8Var, j, j2);
                    lq lqVar = (lq) t16Var.g;
                    lqVar.getClass();
                    lqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // zm0
    public final int G0() {
        i3b i3bVar = (i3b) this.b;
        zm0 D = D();
        int G0 = (D == null || !i3bVar.d.g()) ? 0 : D.G0();
        zm0 N = N();
        if (N != null) {
            return lq2.f(i3bVar.a, N.G0(), G0);
        }
        return G0;
    }

    @Override // zac
    public final void I(boolean z, float f) {
        ((bhb) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // n3d
    public final void J(ArrayList arrayList) {
        h3d h3dVar = ((p3d) this.b).P;
        if (h3dVar == null) {
            return;
        }
        h3dVar.a(arrayList);
    }

    @Override // zm0
    public final float J0() {
        i3b i3bVar = (i3b) this.b;
        zm0 D = D();
        zm0 N = N();
        float J0 = D != null ? D.J0() : -1.0f;
        float J02 = N != null ? N.J0() : J0;
        return (J02 < 0.0f || J0 < 0.0f) ? i3bVar.a < 0.5f ? J02 : J0 : cm.U1(J02, J0, i3bVar.a);
    }

    @Override // if9
    public final void K(jf9 jf9Var) {
        tf9 tf9Var = (tf9) this.b;
        FrameLayout frameLayout = tf9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(jf9Var);
        }
        if (tf9Var.J == jf9Var) {
            tf9Var.J = null;
        }
        hg9 hg9Var = tf9Var.d;
        if (hg9Var != null) {
            hg9Var.setScanHidden(false);
        }
    }

    @Override // zm0
    public final float K0() {
        i3b i3bVar = (i3b) this.b;
        zm0 D = D();
        zm0 N = N();
        float K0 = D != null ? D.K0() : -1.0f;
        float K02 = N != null ? N.K0() : K0;
        return (K02 < 0.0f || K0 < 0.0f) ? i3bVar.a < 0.5f ? K02 : K0 : cm.U1(K02, K0, i3bVar.a);
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void L(aqa aqaVar, String str) {
    }

    public final zm0 N() {
        me7 me7Var;
        i3b i3bVar = (i3b) this.b;
        if (i3bVar.a >= 1.0f || (me7Var = i3bVar.d) == null) {
            return null;
        }
        return me7Var.getButtonsGlassColorProvider();
    }

    @Override // zm0
    public final int O() {
        i3b i3bVar = (i3b) this.b;
        zm0 D = D();
        int O = (D == null || !i3bVar.d.g()) ? 0 : D.O();
        zm0 N = N();
        if (N != null) {
            return lq2.f(i3bVar.a, N.O(), O);
        }
        return O;
    }

    @Override // hra
    public final void P(aqa aqaVar, String str) {
        l57 l57Var;
        jq6 jq6Var = a4e.i;
        a4e a4eVar = (a4e) this.b;
        byte b = 1;
        jq6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(a4eVar.e));
        if (a4eVar.a.H && a4eVar.e == 2) {
            if (a4eVar.h == null) {
                jq6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                tp9 a = a4eVar.a();
                if (a == null) {
                    jq6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    jq6Var.b("resume SessionState to current session", new Object[0]);
                    mra mraVar = a4eVar.h;
                    if (mraVar != null && (l57Var = mraVar.a) != null) {
                        tp9.k.b("resume SessionState", new Object[0]);
                        mif.e("Must be called from the main thread.");
                        if (a.w()) {
                            tp9.x(new uzd(a, l57Var, b));
                        } else {
                            tp9.t();
                        }
                    }
                }
            }
        }
        a4eVar.c();
    }

    @Override // km6
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 12:
                ((ga3) this.b).a.y(iOException);
                return p97.y;
            default:
                od8 od8Var = (od8) nm6Var;
                lm6 lm6Var = p97.y;
                t16 t16Var = (t16) this.b;
                if (t16Var.a) {
                    int i2 = iOException instanceof rt5 ? ((rt5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        p97 p97Var = (p97) t16Var.j;
                        p97Var.getClass();
                        p97Var.i0(null);
                        fzb fzbVar = (fzb) t16Var.i;
                        fzbVar.getClass();
                        fzbVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) od8Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    v0e.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            akb akbVar = (akb) t16Var.h;
                            if (akbVar != null) {
                                long j4 = akbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        fzb fzbVar2 = (fzb) t16Var.i;
                        fzbVar2.getClass();
                        fzbVar2.g(new bkb(t16Var, b), j3);
                    } else {
                        z = true;
                    }
                    ((fzb) t16Var.d).f(new lb8(this, iOException, z));
                    im6 a = t16.a(od8Var, j, j2);
                    lq lqVar = (lq) t16Var.g;
                    lqVar.getClass();
                    lqVar.t(a, 8, iOException, z);
                }
                return lm6Var;
        }
    }

    @Override // n3d
    public final void a(float f) {
        p3d p3dVar = (p3d) this.b;
        View[] viewArr = p3dVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                p3dVar.G();
                p3dVar.h.put(p3dVar.f[1], viewArr[1]);
                p3dVar.removeView(viewArr[1]);
                p3dVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            p3dVar.A(p3dVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (p3dVar.H) {
            p3dVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            p3dVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            p3dVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            p3dVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        p3dVar.x(false);
    }

    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 23:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                htd htdVar = (htd) ((rtd) obj).k();
                p2c p2cVar = (p2c) this.b;
                Parcel c = htdVar.c();
                lsd.b(c, p2cVar);
                try {
                    htdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 24:
                aud audVar = (aud) this.b;
                ztd ztdVar = new ztd((TaskCompletionSource) obj2);
                vud vudVar = (vud) ((bud) obj).k();
                String str = audVar.l;
                Parcel e = vudVar.e();
                int i = gud.a;
                e.writeStrongBinder(ztdVar);
                e.writeString(str);
                vudVar.f(e, 2);
                return;
            case 25:
                g56 g56Var = (g56) this.b;
                ewd ewdVar = (ewd) obj;
                ewdVar.getClass();
                vvd vvdVar = new vvd((TaskCompletionSource) obj2, b);
                try {
                    w2g w2gVar = (w2g) ewdVar.k();
                    Bundle B = ewdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = c7e.a;
                    obtain.writeInt(1);
                    g56Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vvdVar);
                    try {
                        w2gVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    amf.a(Status.h, Boolean.FALSE, vvdVar.c);
                    return;
                }
            case 26:
                l7g l7gVar = (l7g) obj;
                exd exdVar = (exd) l7gVar.k();
                v4e v4eVar = ((c5e) this.b).l;
                Parcel R = exdVar.R();
                l6e.d(R, v4eVar);
                exdVar.W(R, 18);
                exd exdVar2 = (exd) l7gVar.k();
                exdVar2.W(exdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                dif difVar = new dif((TaskCompletionSource) obj2, (byte) 1);
                uxd uxdVar = (uxd) ((fvf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = uxdVar.R();
                l6e.d(R2, difVar);
                R2.writeStringArray(strArr);
                uxdVar.W(R2, 6);
                return;
        }
    }

    @Override // n3d
    public final boolean b() {
        p3d p3dVar = (p3d) this.b;
        return (p3dVar.y || p3dVar.L) ? false : true;
    }

    @Override // hra
    public final void c(aqa aqaVar, int i) {
        jq6 jq6Var = a4e.i;
        jq6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        a4e a4eVar = (a4e) this.b;
        byte b = a4eVar.e;
        if (b != 0) {
            if (a4eVar.h != null) {
                jq6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), a4eVar.h);
                Iterator it = new HashSet(a4eVar.b).iterator();
                while (it.hasNext()) {
                    zcf zcfVar = (zcf) it.next();
                    byte b2 = a4eVar.e;
                    switch (zcfVar.a) {
                        case 0:
                            fif.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            fif fifVar = (fif) zcfVar.b;
                            fifVar.c();
                            xtf b3 = fifVar.c.b(fifVar.g);
                            ltf m = mtf.m(b3.d());
                            m.c();
                            mtf.v((mtf) m.b, b2);
                            b3.e((mtf) m.a());
                            fifVar.a.a((ztf) b3.a(), 231);
                            fifVar.i = false;
                            fifVar.g = null;
                            break;
                    }
                }
            } else {
                jq6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            jq6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (a4eVar.e == 2) {
            return;
        }
        a4eVar.c();
    }

    @Override // n3d
    public final void d(int i, boolean z) {
        p3d p3dVar = (p3d) this.b;
        p3dVar.H = z;
        p3dVar.d = i;
        p3dVar.K(1);
        p3dVar.z(i, z);
        View[] viewArr = p3dVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                p3dVar.F(view2, measuredWidth);
            } else {
                p3dVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // j0d
    public final void e(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        kr8 kr8Var = secretMediaViewer.H;
        if (kr8Var != null) {
            long U = kr8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
            secretMediaViewer.H.g0();
        }
    }

    @Override // n3d
    public final void f() {
        ((p3d) this.b).r();
    }

    @Override // j0d
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        kr8 kr8Var = secretMediaViewer.H;
        if (kr8Var != null) {
            kr8Var.f0();
            long U = secretMediaViewer.H.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.H.p0((long) (f * U), false);
            }
        }
    }

    @Override // mfa
    public final int g0() {
        return ((v6c) this.b).b;
    }

    @Override // uc9
    public final Object get() {
        switch (this.a) {
            case 7:
                return new xaa(xaa.d, (Context) ((v9) this.b).a, "com.google.android.datatransport.events");
            default:
                return new esa((e1b) ((tc9) this.b).get());
        }
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((v6c) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // w95
    public final long h() {
        return ((rt7) this.b).i0;
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void i(aqa aqaVar) {
    }

    @Override // zm0
    public final int j() {
        me7 me7Var;
        i3b i3bVar = (i3b) this.b;
        zm0 D = D();
        int j = D != null ? D.j() : 0;
        return (i3bVar.a >= 1.0f || (me7Var = i3bVar.d) == null) ? j : lq2.f(i3bVar.a, me7Var.getButtonsGlassBackgroundColor(), j);
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void k(aqa aqaVar, int i) {
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
        ((k0a) this.b).u0(true);
    }

    @Override // mfa
    public final void n(boolean z, float f) {
        ((v6c) this.b).e.L0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // zm0
    public final float n1() {
        zm0 D = D();
        zm0 N = N();
        float n1 = D != null ? D.n1() : 0.0f;
        return N != null ? cm.U1(N.n1(), n1, ((i3b) this.b).a) : n1;
    }

    @Override // km6
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                break;
            default:
                od8 od8Var = (od8) nm6Var;
                t16 t16Var = (t16) this.b;
                if (t16Var.a) {
                    im6 a = t16.a(od8Var, j, j2);
                    lq lqVar = (lq) t16Var.g;
                    lqVar.getClass();
                    lqVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // zm0
    public final int o1() {
        zm0 D = D();
        zm0 N = N();
        int o1 = D != null ? D.o1() : 0;
        if (N != null) {
            return lq2.f(((i3b) this.b).a, N.o1(), o1);
        }
        return o1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        ty tyVar;
        ty tyVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) m01.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        it8[] it8VarArr = new it8[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            it8 it8Var = new it8();
            it8Var.b = (WebMessagePortBoundaryInterface) m01.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            it8VarArr[i] = it8Var;
        }
        if (pkd.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) m01.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                tyVar = new ty(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    tyVar2 = null;
                    if (tyVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) m01.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((lkd) this.b).h(webView, tyVar2, uri, z, (x66) jsReplyProxyBoundaryInterface.getOrCreatePeer(new hl(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                tyVar = new ty(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            tyVar = new ty(webMessageBoundaryInterface.getData());
        }
        tyVar2 = tyVar;
        if (tyVar2 == null) {
        }
    }

    @Override // zzc
    public final void onStateChanged(boolean z, int i) {
        vl9 vl9Var = (vl9) this.b;
        if (z && vl9Var.n.S() >= 0) {
            vl9Var.x = true;
        }
        zu8 zu8Var = vl9Var.f;
        bb9 bb9Var = vl9Var.y;
        zu8Var.a(z, true);
        cm.r(bb9Var);
        if (z) {
            cm.g3(bb9Var, 16L);
        }
    }

    @Override // zzc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // n3d
    public final boolean q(int i) {
        h3d h3dVar = ((p3d) this.b).P;
        if (h3dVar == null) {
            return false;
        }
        return h3dVar.c(i);
    }

    @Override // if9
    public final void r(String str) {
        tf9 tf9Var = (tf9) this.b;
        if (tf9Var.getParentActivity() != null) {
            l21.u(tf9Var.getParentActivity(), str);
        }
    }

    @Override // u9
    public final void s(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = z6e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            z6e.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void t(aqa aqaVar) {
    }

    @Override // km6
    public final void x(nm6 nm6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                ga3 ga3Var = (ga3) this.b;
                synchronized (i3e.b) {
                    z = i3e.c;
                }
                if (z) {
                    ga3Var.a();
                    return;
                } else {
                    ga3Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                od8 od8Var = (od8) nm6Var;
                if (((t16) this.b).a) {
                    akb akbVar = (akb) od8Var.f;
                    akbVar.getClass();
                    t16 t16Var = (t16) this.b;
                    t16Var.h = akbVar;
                    ((fzb) t16Var.d).f(new gab((Object) this, (Object) akbVar, (byte) 11));
                    t16 t16Var2 = (t16) this.b;
                    Uri uri = (Uri) t16Var2.e;
                    uri.getClass();
                    Uri uri2 = akbVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || oof.a(uri3)[0] == -1) ? oof.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    t16Var2.e = uri;
                    long j3 = akbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    fzb fzbVar = (fzb) ((t16) this.b).i;
                    fzbVar.getClass();
                    fzbVar.g(new bkb((t16) this.b, b), j3);
                    im6 a = t16.a(od8Var, j, j2);
                    lq lqVar = (lq) ((t16) this.b).g;
                    lqVar.getClass();
                    lqVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // kza
    public final c8 x1(int i, Runnable runnable, String str, boolean z, boolean z2) {
        m0b m0bVar = (m0b) this.b;
        c8 e = m0bVar.h.e(0, i, str);
        if (z) {
            int i2 = j6c.j7;
            e.d(m0bVar.c0(i2), m0bVar.c0(i2));
        }
        e.setOnClickListener(new d03(this, z2, runnable));
        return e;
    }

    @Override // hra
    public final /* bridge */ /* synthetic */ void z(aqa aqaVar, boolean z) {
    }

    @Override // zm0
    public final int z0() {
        zm0 D = D();
        zm0 N = N();
        int z0 = D != null ? D.z0() : 0;
        if (N != null) {
            return lq2.f(((i3b) this.b).a, N.z0(), z0);
        }
        return z0;
    }

    @Override // zzc
    public final void onRenderedFirstFrame() {
    }

    public /* synthetic */ pf9() {
        this.a = (byte) 19;
    }

    public /* synthetic */ pf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zac
    public final void H() {
    }

    @Override // n3d
    public final void S() {
    }

    @Override // zac
    public final void u0() {
    }

    @Override // mfa
    public final void w() {
    }

    @Override // zac
    public final void D0(long j) {
    }

    @Override // zac
    public final void M(float f) {
    }

    @Override // zac
    public final void Q(boolean z) {
    }

    @Override // zac
    public final void W(float f) {
    }

    @Override // zac
    public final void d0(long j) {
    }

    @Override // zac
    public final void e0(boolean z) {
    }

    @Override // zac
    public final void i0(float f) {
    }

    @Override // zac
    public final void m(int i) {
    }

    @Override // zac
    public final void o0(float f) {
    }

    @Override // zzc
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    @Override // zzc
    public final void onSeekFinished(pk pkVar) {
    }

    @Override // zzc
    public final void onSeekStarted(pk pkVar) {
    }

    @Override // zzc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // zac
    public final void p(float f) {
    }

    @Override // zac
    public final void t0(float f) {
    }

    @Override // zac
    public final void v(float f) {
    }

    @Override // zac
    public final void y0(float f) {
    }

    @Override // zac
    public final void B0(int i, long j) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }

    @Override // zac
    public final void R(float f, int i) {
    }

    @Override // zac
    public final void f0(float f, int i) {
    }

    @Override // zzc
    public final void onError(b0d b0dVar, Exception exc) {
    }

    @Override // zac
    public final void r0(float f, int i) {
    }

    @Override // zac
    public final void y(long j, boolean z) {
    }

    private final void T(nm6 nm6Var, long j, long j2, boolean z) {
    }

    private final void U(nm6 nm6Var, long j, long j2, int i) {
    }

    @Override // zzc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
