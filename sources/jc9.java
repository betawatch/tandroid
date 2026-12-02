// default package

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class jc9 implements bmc, l3a, gj, ck9, wk9, zia, vv7, pkc, kca, dna, p73, upa, ojb, o3a, znc, WebMessageListenerBoundaryInterface, me9, afa, r9 {
    public final /* synthetic */ byte a;
    public Object b;

    public jc9(View view) {
        this.a = (byte) 13;
        if (Build.VERSION.SDK_INT < 30) {
            this.b = new xm8((Object) view, (byte) 16);
            return;
        }
        bta btaVar = new bta(view, (byte) 16);
        btaVar.c = view;
        this.b = btaVar;
    }

    @Override // p73
    public final f79 A(long j) {
        return (f79) this.b;
    }

    @Override // znc
    public final boolean B(int i) {
        tnc tncVar = ((boc) this.b).M;
        if (tncVar == null) {
            return false;
        }
        return tncVar.c(i);
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void C(tda tdaVar) {
    }

    @Override // bmc
    public final int D() {
        return ((kc9) this.b).C();
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void E(tda tdaVar, boolean z) {
    }

    @Override // ck9
    public final void E1() {
        xn9 xn9Var = ((zn9) this.b).H;
        if (xn9Var != null) {
            in9 in9Var = ((en9) xn9Var).a;
            vl9 vl9Var = in9Var.R3;
            if (vl9Var != null) {
                vl9Var.g();
            }
            in9Var.p3.onContentChanged();
        }
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void F(tda tdaVar, int i) {
    }

    @Override // zia
    public final boolean G() {
        switch (this.a) {
            case 6:
                if (gl.D3()) {
                    ((yv9) this.b).J.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                ((StickersActivity) this.b).e0();
                break;
        }
        return true;
    }

    @Override // wk9
    public final boolean H(xk9 xk9Var) {
        return false;
    }

    @Override // ck9
    public final grb H0() {
        xn9 xn9Var = ((zn9) this.b).H;
        if (xn9Var != null) {
            return ((en9) xn9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // dna
    public final void J() {
        ((hx5) this.b).k();
    }

    @Override // p73
    public final long K(long j, long j2) {
        return 0L;
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void L(tda tdaVar, int i) {
    }

    @Override // dna
    public final a8 M(String str) {
        a8 g = ((hx5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // bmc
    public final int N() {
        kc9 kc9Var = (kc9) this.b;
        return kc9Var.m - kc9Var.D();
    }

    @Override // znc
    public final void O(ArrayList arrayList) {
        tnc tncVar = ((boc) this.b).M;
        if (tncVar == null) {
            return;
        }
        tncVar.a(arrayList);
    }

    @Override // ck9
    public final void O0(CharSequence charSequence) {
        xn9 xn9Var = ((zn9) this.b).H;
        if (xn9Var != null) {
            en9 en9Var = (en9) xn9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            en9Var.a.A4(charSequence.toString());
        }
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void Q(tda tdaVar, String str) {
    }

    @Override // kca
    public final void R() {
        oca ocaVar = (oca) this.b;
        HashMap hashMap = ocaVar.n;
        ocaVar.getNotificationCenter().k(or7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // afa
    public final void S(tda tdaVar, String str) {
        nw6 nw6Var;
        oh6 oh6Var = jod.i;
        jod jodVar = (jod) this.b;
        byte b = 1;
        oh6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(jodVar.e));
        if (jodVar.a.E && jodVar.e == 2) {
            if (jodVar.h == null) {
                oh6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                pe9 a = jodVar.a();
                if (a == null) {
                    oh6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    oh6Var.b("resume SessionState to current session", new Object[0]);
                    ffa ffaVar = jodVar.h;
                    if (ffaVar != null && (nw6Var = ffaVar.a) != null) {
                        pe9.k.b("resume SessionState", new Object[0]);
                        x1f.e("Must be called from the main thread.");
                        if (a.w()) {
                            pe9.x(new akd(a, nw6Var, b));
                        } else {
                            pe9.t();
                        }
                    }
                }
            }
        }
        jodVar.c();
    }

    @Override // wk9
    public final void T(Editable editable) {
        ((jq9) this.b).g();
    }

    @Override // p73
    public final boolean U() {
        return true;
    }

    @Override // kca
    public final void V(Location location) {
        oca ocaVar = (oca) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = gl.c0(location.getLongitude());
        HashMap hashMap = ocaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            z77 z77Var = (z77) ((Map.Entry) it.next()).getValue();
            ocaVar.q0(mca.d(tL_messageMediaGeo, z77.B0(z77Var.k), z77Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // wk9
    public final void W(xk9 xk9Var) {
        xk0 xk0Var;
        jq9 jq9Var = (jq9) this.b;
        hq9 hq9Var = jq9Var.s;
        if (hq9Var == null || (xk0Var = jq9Var.a) == null) {
            return;
        }
        in9 in9Var = ((pm9) hq9Var).a;
        ArrayList arrayList = in9Var.t3;
        long j = xk0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((xk0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                vl9 vl9Var = in9Var.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = xk0Var.k;
                ArrayList arrayList3 = xk0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    nf4.w(1, arrayList3);
                }
                arrayList.add(i + 1, xk0Var2);
                in9Var.z4();
                in9Var.g3.O(false);
                vl9 vl9Var2 = in9Var.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                in9Var.post(new cm9(in9Var, xk0Var2, (byte) 26));
            }
        }
    }

    @Override // bmc
    public final View X(int i) {
        return ((kc9) this.b).q(i);
    }

    @Override // wk9
    public final boolean Y(boolean z) {
        return false;
    }

    @Override // ck9
    public final frb Y0() {
        return (zn9) this.b;
    }

    @Override // p73
    public final long Z() {
        return 0L;
    }

    @Override // znc
    public final void a(float f) {
        boc bocVar = (boc) this.b;
        View[] viewArr = bocVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                bocVar.G();
                bocVar.h.put(bocVar.f[1], viewArr[1]);
                bocVar.removeView(viewArr[1]);
                bocVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            bocVar.A(bocVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (bocVar.E) {
            bocVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            bocVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            bocVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            bocVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        bocVar.x(false);
    }

    @Override // bmc
    public final int a0(View view) {
        return kc9.x(view) + ((ViewGroup.MarginLayoutParams) ((lc9) view.getLayoutParams())).rightMargin;
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 24:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                kdd kddVar = (kdd) ((sdd) obj).k();
                npb npbVar = (npb) this.b;
                Parcel c = kddVar.c();
                ocd.b(c, npbVar);
                try {
                    kddVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 25:
                aed aedVar = (aed) this.b;
                zdd zddVar = new zdd((TaskCompletionSource) obj2);
                ved vedVar = (ved) ((bed) obj).k();
                String str = aedVar.l;
                Parcel e = vedVar.e();
                int i = ged.a;
                e.writeStrongBinder(zddVar);
                e.writeString(str);
                vedVar.f(e, 2);
                return;
            case 26:
                qw5 qw5Var = (qw5) this.b;
                ggd ggdVar = (ggd) obj;
                ggdVar.getClass();
                xfd xfdVar = new xfd((TaskCompletionSource) obj2, b);
                try {
                    enf enfVar = (enf) ggdVar.k();
                    Bundle B = ggdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = krd.a;
                    obtain.writeInt(1);
                    qw5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(xfdVar);
                    try {
                        enfVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    r5f.a(Status.h, Boolean.FALSE, xfdVar.c);
                    return;
                }
            default:
                trf trfVar = (trf) obj;
                jhd jhdVar = (jhd) trfVar.k();
                epd epdVar = ((lpd) this.b).l;
                Parcel R = jhdVar.R();
                tqd.d(R, epdVar);
                jhdVar.W(R, 18);
                jhd jhdVar2 = (jhd) trfVar.k();
                jhdVar2.W(jhdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override // znc
    public final boolean b() {
        boc bocVar = (boc) this.b;
        return (bocVar.y || bocVar.I) ? false : true;
    }

    @Override // p73
    public final long b0(long j) {
        return 1L;
    }

    @Override // znc
    public final void c(int i, boolean z) {
        boc bocVar = (boc) this.b;
        bocVar.E = z;
        bocVar.d = i;
        bocVar.K(1);
        bocVar.z(i, z);
        View[] viewArr = bocVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                bocVar.F(view2, measuredWidth);
            } else {
                bocVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // upa
    public final float c0() {
        int h;
        switch (this.a) {
            case 14:
                h = pg0.h(((m4b) this.b).c0);
                break;
            default:
                h = pg0.h(((wmb) this.b).c0);
                break;
        }
        return m00.d(9.66f, h, 0);
    }

    @Override // znc
    public final void d() {
        ((boc) this.b).p();
    }

    @Override // ck9
    public final xk0 d1() {
        return ((zn9) this.b).a;
    }

    @Override // ck9, wk9
    public final void e(xk9 xk9Var) {
        switch (this.a) {
            case 4:
                xn9 xn9Var = ((zn9) this.b).H;
                if (xn9Var != null) {
                    in9 in9Var = ((en9) xn9Var).a;
                    in9Var.o4(xk9Var);
                    in9Var.p3.g(xk9Var, true);
                    break;
                }
                break;
            default:
                hq9 hq9Var = ((jq9) this.b).s;
                if (hq9Var != null) {
                    in9 in9Var2 = ((pm9) hq9Var).a;
                    in9Var2.o4(xk9Var);
                    in9Var2.p3.g(xk9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // dna
    public final a8 e0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        hx5 hx5Var = (hx5) this.b;
        int A = hx5Var.A();
        hx5Var.b(i, str, new yu6((Object) runnable, z2, (Object) hx5Var, (byte) 22), z);
        View z3 = hx5Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override // p73
    public final long f(long j) {
        return 0L;
    }

    public final void f0() {
        hf9 hf9Var = ((jf9) this.b).d;
        if (hf9Var != null) {
            gf9 gf9Var = hf9Var.s;
            if (gf9Var != null) {
                hf9Var.cancelRunnable(gf9Var);
                hf9Var.s = null;
            }
            gf9 gf9Var2 = new gf9(hf9Var, (byte) 2);
            hf9Var.s = gf9Var2;
            hf9Var.postRunnable(gf9Var2, 1L);
        }
    }

    @Override // l3a
    public final void g(float f) {
        sj9 sj9Var = (sj9) this.b;
        z77 z77Var = sj9Var.Q;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(sj9Var.Q, f);
    }

    @Override // p73
    public final long g0(long j, long j2) {
        return 1L;
    }

    @Override // ck9
    public final boolean g1() {
        xn9 xn9Var = ((zn9) this.b).H;
        return xn9Var != null && ((en9) xn9Var).a.b5();
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // wk9
    public final boolean h() {
        return false;
    }

    @Override // upa
    public final int h0() {
        switch (this.a) {
            case 14:
                return ((m4b) this.b).d0;
            default:
                return ((wmb) this.b).d0;
        }
    }

    @Override // l3a
    public final void i(float f) {
        z77 z77Var = ((sj9) this.b).Q;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
    }

    @Override // o3a
    public final int j0() {
        return 0;
    }

    @Override // ck9
    public final void j2() {
        xn9 xn9Var = ((zn9) this.b).H;
        if (xn9Var != null) {
            ((en9) xn9Var).a.c4();
        }
    }

    @Override // r9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = hrd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            hrd.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final fga k0(JSONObject jSONObject) {
        wga tk2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            tk2Var = new xff((byte) 17);
        } else {
            tk2Var = new tk2((byte) 26);
        }
        return tk2Var.q0((r9f) this.b, jSONObject);
    }

    @Override // p73
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override // o3a
    public final void n(boolean z, float f) {
        uvb uvbVar = (uvb) this.b;
        uvbVar.n1 = f;
        uvbVar.p1();
    }

    @Override // afa
    public final void o(tda tdaVar, int i) {
        oh6 oh6Var = jod.i;
        oh6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        jod jodVar = (jod) this.b;
        byte b = jodVar.e;
        if (b != 0) {
            if (jodVar.h != null) {
                oh6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), jodVar.h);
                Iterator it = new HashSet(jodVar.b).iterator();
                while (it.hasNext()) {
                    ixe ixeVar = (ixe) it.next();
                    byte b2 = jodVar.e;
                    switch (ixeVar.a) {
                        case 0:
                            o2f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            o2f o2fVar = (o2f) ixeVar.b;
                            o2fVar.c();
                            fef b3 = o2fVar.c.b(o2fVar.g);
                            udf m = vdf.m(b3.d());
                            m.c();
                            vdf.v((vdf) m.b, b2);
                            b3.e((vdf) m.a());
                            o2fVar.a.a((hef) b3.a(), or7.G3);
                            o2fVar.i = false;
                            o2fVar.g = null;
                            break;
                    }
                }
            } else {
                oh6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            oh6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (jodVar.e == 2) {
            return;
        }
        jodVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        px pxVar;
        px pxVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) bz0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        bc9[] bc9VarArr = new bc9[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            bc9 bc9Var = new bc9((byte) 21);
            bc9Var.b = (WebMessagePortBoundaryInterface) bz0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            bc9VarArr[i] = bc9Var;
        }
        if (v4d.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) bz0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                pxVar = new px(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    pxVar2 = null;
                    if (pxVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) bz0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((r4d) this.b).k(webView, pxVar2, uri, z, (ey5) jsReplyProxyBoundaryInterface.getOrCreatePeer(new lk(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                pxVar = new px(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            pxVar = new px(webMessageBoundaryInterface.getData());
        }
        pxVar2 = pxVar;
        if (pxVar2 == null) {
        }
    }

    @Override // pkc
    public final void onRenderedFirstFrame() {
        gl.d3(new n0a(this, (byte) 7));
    }

    @Override // pkc
    public final void onStateChanged(boolean z, int i) {
        f3a f3aVar = (f3a) this.b;
        if (i == 4) {
            f3aVar.dismiss();
        } else {
            gl.r(f3aVar.a0);
            gl.e3(f3aVar.a0, 16L);
        }
    }

    @Override // pkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ck9
    public final void p() {
        zn9 zn9Var = (zn9) this.b;
        xn9 xn9Var = zn9Var.H;
        if (xn9Var != null) {
            ((en9) xn9Var).a.Z3(zn9Var.a);
        }
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void q(tda tdaVar) {
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        switch (this.a) {
            case 7:
                kt5 I0 = gl.I0(f8dVar, false);
                gz9 gz9Var = (gz9) this.b;
                gz9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                gz9Var.s.requestLayout();
                break;
            default:
                qyb qybVar = (qyb) this.b;
                kt5 g = f8dVar.a.g(519);
                qybVar.n = g;
                qybVar.c.setPadding(g.a, g.b, g.c, g.d);
                qybVar.b.requestLayout();
                break;
        }
        return f8d.b;
    }

    @Override // afa
    public final /* bridge */ /* synthetic */ void r(tda tdaVar, int i) {
    }

    @Override // ck9
    public final void r1(int i, int i2) {
        vl9 vl9Var;
        xn9 xn9Var = ((zn9) this.b).H;
        if (xn9Var == null || (vl9Var = ((en9) xn9Var).a.R3) == null) {
            return;
        }
        vl9Var.f(i, i2);
    }

    @Override // upa
    public final void s(boolean z) {
        switch (this.a) {
            case 14:
                m4b m4bVar = (m4b) this.b;
                qm0 qm0Var = m4bVar.Z;
                if (qm0Var != null) {
                    qm0Var.a(z, true);
                }
                a45 a45Var = m4bVar.s;
                if (a45Var != null) {
                    a45Var.invalidate();
                    break;
                }
                break;
            default:
                wmb wmbVar = (wmb) this.b;
                qm0 qm0Var2 = wmbVar.Z;
                if (qm0Var2 != null) {
                    qm0Var2.a(z, true);
                }
                a45 a45Var2 = wmbVar.s;
                if (a45Var2 != null) {
                    a45Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // bmc
    public final int t(View view) {
        return kc9.w(view) - ((ViewGroup.MarginLayoutParams) ((lc9) view.getLayoutParams())).leftMargin;
    }

    @Override // wk9
    public final void u(xk9 xk9Var, int i, int i2) {
        hq9 hq9Var;
        grb textSelectionHelper;
        jq9 jq9Var = (jq9) this.b;
        if (jq9Var.x || i == i2 || (hq9Var = jq9Var.s) == null || (textSelectionHelper = ((pm9) hq9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        xk9Var.post(new tz0((Object) this, (Object) xk9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // p73
    public final long v(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // zia
    public final void w() {
        switch (this.a) {
            case 6:
                break;
            default:
                ((StickersActivity) this.b).e0();
                break;
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        rl9 rl9Var = (rl9) this.b;
        rl9Var.w0(i, i2, z);
        z97 z97Var = rl9Var.P0;
        if (z97Var != null) {
            z97Var.g();
            rl9Var.P0 = null;
        }
    }

    @Override // wk9
    public final boolean z(xk9 xk9Var) {
        return false;
    }

    @Override // pkc
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    private final void i0() {
    }

    @Override // wk9
    public final void I() {
    }

    @Override // znc
    public final void d0() {
    }

    @Override // o3a
    public final void x() {
    }

    @Override // wk9
    public final void P(CharSequence charSequence) {
    }

    @Override // pkc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // pkc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // pkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ jc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jc9(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                break;
            default:
                this.b = new mof((byte) 17);
                break;
        }
    }

    @Override // p73
    public final long j(long j, long j2) {
        return j2;
    }

    @Override // wk9
    public final void m(int i, int i2) {
    }

    @Override // pkc
    public final void onError(rkc rkcVar, Exception exc) {
    }

    @Override // pkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
