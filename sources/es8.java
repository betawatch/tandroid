// default package

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class es8 implements bl0, fgb, tkc, i2a, hj, yi9, sj9, tha, qu7, hjc, gba, xla, v63, moa, iib, l2a, smc, WebMessageListenerBoundaryInterface, hd9 {
    public final /* synthetic */ byte a;
    public Object b;

    public es8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT < 30) {
            this.b = new du8((Object) view, (byte) 14);
            return;
        }
        wra wraVar = new wra(view, (byte) 14);
        wraVar.c = view;
        this.b = wraVar;
    }

    @Override // tkc
    public final int A() {
        return ((fb9) this.b).C();
    }

    @Override // tha
    public final boolean B() {
        switch (this.a) {
            case 11:
                if (hl.D3()) {
                    ((vu9) this.b).J.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                ((StickersActivity) this.b).d0();
                break;
        }
        return true;
    }

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // yi9
    public final void B1() {
        tm9 tm9Var = ((vm9) this.b).H;
        if (tm9Var != null) {
            em9 em9Var = ((am9) tm9Var).a;
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null) {
                rk9Var.g();
            }
            em9Var.p3.onContentChanged();
        }
    }

    @Override // xla
    public final void C() {
        ((jw5) this.b).k();
    }

    @Override // fgb
    public final void D(long j, int i, c98 c98Var) {
        zt8 zt8Var = (zt8) this.b;
        int i2 = ProfileStoriesView.t0;
        zt8Var.f(true, false);
        c98Var.run();
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // sj9
    public final boolean E(tj9 tj9Var) {
        return false;
    }

    @Override // yi9
    public final ypb E0() {
        tm9 tm9Var = ((vm9) this.b).H;
        if (tm9Var != null) {
            return ((am9) tm9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // v63
    public final long G(long j, long j2) {
        return 0L;
    }

    @Override // xla
    public final a8 H(String str) {
        a8 g = ((jw5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // tkc
    public final int I() {
        fb9 fb9Var = (fb9) this.b;
        return fb9Var.m - fb9Var.D();
    }

    @Override // smc
    public final void J(ArrayList arrayList) {
        mmc mmcVar = ((umc) this.b).M;
        if (mmcVar == null) {
            return;
        }
        mmcVar.a(arrayList);
    }

    @Override // gba
    public final void L() {
        kba kbaVar = (kba) this.b;
        HashMap hashMap = kbaVar.n;
        kbaVar.getNotificationCenter().k(lq7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // yi9
    public final void L0(CharSequence charSequence) {
        tm9 tm9Var = ((vm9) this.b).H;
        if (tm9Var != null) {
            am9 am9Var = (am9) tm9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            am9Var.a.x4(charSequence.toString());
        }
    }

    @Override // sj9
    public final void M(Editable editable) {
        ((ep9) this.b).g();
    }

    @Override // v63
    public final boolean N() {
        return true;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        switch (this.a) {
            case 12:
                os5 I0 = hl.I0(a7dVar, false);
                dy9 dy9Var = (dy9) this.b;
                dy9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                dy9Var.s.requestLayout();
                break;
            default:
                ixb ixbVar = (ixb) this.b;
                os5 g = a7dVar.a.g(519);
                ixbVar.n = g;
                ixbVar.c.setPadding(g.a, g.b, g.c, g.d);
                ixbVar.b.requestLayout();
                break;
        }
        return a7d.b;
    }

    @Override // gba
    public final void P(Location location) {
        kba kbaVar = (kba) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = hl.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = hl.c0(location.getLongitude());
        HashMap hashMap = kbaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            a77 a77Var = (a77) ((Map.Entry) it.next()).getValue();
            kbaVar.q0(iba.d(tL_messageMediaGeo, a77.B0(a77Var.k), a77Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // sj9
    public final void Q(tj9 tj9Var) {
        mk0 mk0Var;
        ep9 ep9Var = (ep9) this.b;
        cp9 cp9Var = ep9Var.s;
        if (cp9Var == null || (mk0Var = ep9Var.a) == null) {
            return;
        }
        em9 em9Var = ((ll9) cp9Var).a;
        ArrayList arrayList = em9Var.t3;
        long j = mk0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((mk0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                rk9 rk9Var = em9Var.R3;
                if (rk9Var != null) {
                    rk9Var.d();
                }
                mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = mk0Var.k;
                ArrayList arrayList3 = mk0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    se4.w(1, arrayList3);
                }
                arrayList.add(i + 1, mk0Var2);
                em9Var.w4();
                em9Var.g3.O(false);
                rk9 rk9Var2 = em9Var.R3;
                if (rk9Var2 != null) {
                    rk9Var2.h();
                }
                em9Var.post(new yk9(em9Var, mk0Var2, (byte) 26));
            }
        }
    }

    @Override // bl0
    public final int Q1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return xrb.p1(profileActivity.e2(), ol0Var.a(ol0Var.e));
    }

    @Override // tkc
    public final View R(int i) {
        return ((fb9) this.b).q(i);
    }

    @Override // sj9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // yi9
    public final xpb S0() {
        return (vm9) this.b;
    }

    @Override // v63
    public final long T() {
        return 0L;
    }

    @Override // tkc
    public final int U(View view) {
        return fb9.x(view) + ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).rightMargin;
    }

    @Override // v63
    public final long W(long j) {
        return 1L;
    }

    @Override // bl0
    public final int X() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return fn2.f(profileActivity.e2(), 553648127, ol0Var.a(ol0Var.c));
    }

    @Override // yi9
    public final mk0 X0() {
        return ((vm9) this.b).a;
    }

    @Override // xla
    public final a8 Y(int i, Runnable runnable, String str, boolean z, boolean z2) {
        jw5 jw5Var = (jw5) this.b;
        int A = jw5Var.A();
        jw5Var.b(i, str, new bu6((Object) runnable, z2, (Object) jw5Var, (byte) 22), z);
        View z3 = jw5Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override // v63
    public final long Z(long j, long j2) {
        return 1L;
    }

    @Override // smc
    public final void a(float f) {
        umc umcVar = (umc) this.b;
        View[] viewArr = umcVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                umcVar.H();
                umcVar.h.put(umcVar.f[1], viewArr[1]);
                umcVar.removeView(viewArr[1]);
                umcVar.G(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            umcVar.B(umcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (umcVar.E) {
            umcVar.G(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            umcVar.G(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            umcVar.G(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            umcVar.G(viewArr[0], r0.getMeasuredWidth() * f);
        }
        umcVar.y(false);
    }

    public final void a0() {
        ce9 ce9Var = ((ee9) this.b).d;
        if (ce9Var != null) {
            be9 be9Var = ce9Var.s;
            if (be9Var != null) {
                ce9Var.cancelRunnable(be9Var);
                ce9Var.s = null;
            }
            be9 be9Var2 = new be9(ce9Var, (byte) 2);
            ce9Var.s = be9Var2;
            ce9Var.postRunnable(be9Var2, 1L);
        }
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        gcd gcdVar = (gcd) ((ocd) obj).k();
        fob fobVar = (fob) this.b;
        Parcel c = gcdVar.c();
        kbd.b(c, fobVar);
        try {
            gcdVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override // smc
    public final boolean b() {
        umc umcVar = (umc) this.b;
        return (umcVar.y || umcVar.I) ? false : true;
    }

    @Override // smc
    public final void c(int i, boolean z) {
        umc umcVar = (umc) this.b;
        umcVar.E = z;
        umcVar.d = i;
        umcVar.L(1);
        umcVar.A(i, z);
        View[] viewArr = umcVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                umcVar.G(view2, measuredWidth);
            } else {
                umcVar.G(view2, -measuredWidth);
            }
        }
    }

    @Override // moa
    public final float c0() {
        int f;
        switch (this.a) {
            case 19:
                f = eg0.f(((h3b) this.b).c0);
                break;
            default:
                f = eg0.f(((qlb) this.b).c0);
                break;
        }
        return b00.d(9.66f, f, 0);
    }

    @Override // smc
    public final void d() {
        ((umc) this.b).q();
    }

    public final afa d0(JSONObject jSONObject) {
        rfa ak2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            ak2Var = new uef((byte) 17);
        } else {
            ak2Var = new ak2((byte) 26);
        }
        return ak2Var.v0((o8f) this.b, jSONObject);
    }

    @Override // yi9
    public final boolean d1() {
        tm9 tm9Var = ((vm9) this.b).H;
        return tm9Var != null && ((am9) tm9Var).a.Y4();
    }

    @Override // yi9
    public final void e(tj9 tj9Var) {
        switch (this.a) {
            case 9:
                tm9 tm9Var = ((vm9) this.b).H;
                if (tm9Var != null) {
                    em9 em9Var = ((am9) tm9Var).a;
                    em9Var.l4(tj9Var);
                    em9Var.p3.u(tj9Var, true);
                    break;
                }
                break;
            default:
                cp9 cp9Var = ((ep9) this.b).s;
                if (cp9Var != null) {
                    em9 em9Var2 = ((ll9) cp9Var).a;
                    em9Var2.l4(tj9Var);
                    em9Var2.p3.u(tj9Var, true);
                    break;
                }
                break;
        }
    }

    public final void e0(ub9 ub9Var, a49 a49Var, a49 a49Var2) {
        int i;
        int i2;
        boolean z;
        ub9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(ub9Var);
        recyclerView.h(ub9Var);
        ub9Var.q(false);
        vpa vpaVar = (vpa) recyclerView.d0;
        vpaVar.getClass();
        int i4 = a49Var.b;
        int i5 = a49Var.c;
        View view = ub9Var.a;
        if (a49Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = a49Var2.b;
            i = a49Var2.c;
            i2 = i6;
        }
        if (ub9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = ub9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            ub9Var.i = (ub9Var.h - i8) + (i8 * 1000);
            vpaVar.s(ub9Var, a49Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = vpaVar.r(ub9Var, a49Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.p0();
        }
    }

    @Override // v63
    public final long f(long j) {
        return 0L;
    }

    public final void f0(ub9 ub9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        fb9 fb9Var = recyclerView.y;
        View view = ub9Var.a;
        xh2 xh2Var = recyclerView.b;
        wz6 wz6Var = fb9Var.a;
        h44 h44Var = (h44) wz6Var.b;
        int indexOfChild = ((RecyclerView) h44Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((ih2) wz6Var.c).z(indexOfChild)) {
                wz6Var.x0(view);
            }
            h44Var.W(indexOfChild);
        }
        xh2Var.h(view);
    }

    @Override // yi9
    public final void f2() {
        tm9 tm9Var = ((vm9) this.b).H;
        if (tm9Var != null) {
            ((am9) tm9Var).a.Z3();
        }
    }

    @Override // i2a
    public final void g(float f) {
        oi9 oi9Var = (oi9) this.b;
        a77 a77Var = oi9Var.Q;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        MediaController.z().k0(oi9Var.Q, f);
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // sj9
    public final boolean h() {
        return false;
    }

    @Override // moa
    public final int h0() {
        switch (this.a) {
            case 19:
                return ((h3b) this.b).d0;
            default:
                return ((qlb) this.b).d0;
        }
    }

    @Override // i2a
    public final void i(float f) {
        a77 a77Var = ((oi9) this.b).Q;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
    }

    @Override // l2a
    public final int i0() {
        return 0;
    }

    @Override // fgb
    public final boolean l(long j, int i, int i2, int i3, ggb ggbVar) {
        ImageReceiver imageReceiver;
        xy8 xy8Var;
        xy8 xy8Var2;
        ggbVar.b = null;
        ggbVar.c = null;
        zt8 zt8Var = (zt8) this.b;
        wt8 wt8Var = zt8Var.h;
        ArrayList arrayList = zt8Var.x;
        if (zt8Var.O < 0.2f) {
            ggbVar.b = wt8Var.getImageReceiver();
            ggbVar.c = null;
            ggbVar.a = wt8Var;
            ggbVar.h = 0.0f;
            ggbVar.i = hl.q.y;
            ggbVar.g = (View) zt8Var.getParent();
            ggbVar.d = zt8Var.E;
            ggbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                xy8Var = null;
                xy8Var2 = null;
                break;
            }
            xy8 xy8Var3 = (xy8) arrayList.get(i4);
            if (xy8Var3.e < 1.0f || xy8Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                xy8 d = ProfileStoriesView.d(i5 >= 0 ? (xy8) arrayList.get(i5) : null, i6 >= 0 ? (xy8) arrayList.get(i6) : null, xy8Var3);
                imageReceiver = xy8Var3.b;
                xy8Var2 = d;
                xy8Var = xy8Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        ggbVar.c = imageReceiver;
        ggbVar.b = null;
        ggbVar.a = zt8Var;
        ggbVar.h = 0.0f;
        ggbVar.i = hl.q.y;
        ggbVar.g = (View) zt8Var.getParent();
        if (xy8Var == null || xy8Var2 == null) {
            ggbVar.f = null;
            return true;
        }
        ggbVar.f = new xg(this, new RectF(xy8Var.m), xy8Var, new RectF(xy8Var2.m), xy8Var2);
        return true;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // yi9
    public final void n() {
        vm9 vm9Var = (vm9) this.b;
        tm9 tm9Var = vm9Var.H;
        if (tm9Var != null) {
            ((am9) tm9Var).a.W3(vm9Var.a);
        }
    }

    @Override // l2a
    public final void o(boolean z, float f) {
        nub nubVar = (nub) this.b;
        nubVar.n1 = f;
        nubVar.o1();
    }

    @Override // yi9
    public final void o1(int i, int i2) {
        rk9 rk9Var;
        tm9 tm9Var = ((vm9) this.b).H;
        if (tm9Var == null || (rk9Var = ((am9) tm9Var).a.R3) == null) {
            return;
        }
        rk9Var.f(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        qx qxVar;
        qx qxVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) qy0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        eb9[] eb9VarArr = new eb9[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            eb9 eb9Var = new eb9((byte) 20);
            eb9Var.b = (WebMessagePortBoundaryInterface) qy0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            eb9VarArr[i] = eb9Var;
        }
        if (q3d.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) qy0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                qxVar = new qx(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    qxVar2 = null;
                    if (qxVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) qy0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((m3d) this.b).k(webView, qxVar2, uri, z, (gx5) jsReplyProxyBoundaryInterface.getOrCreatePeer(new mk(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                qxVar = new qx(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            qxVar = new qx(webMessageBoundaryInterface.getData());
        }
        qxVar2 = qxVar;
        if (qxVar2 == null) {
        }
    }

    @Override // hjc
    public final void onRenderedFirstFrame() {
        hl.d3(new q0a(this, (byte) 3));
    }

    @Override // hjc
    public final void onStateChanged(boolean z, int i) {
        c2a c2aVar = (c2a) this.b;
        if (i == 4) {
            c2aVar.dismiss();
        } else {
            hl.r(c2aVar.a0);
            hl.e3(c2aVar.a0, 16L);
        }
    }

    @Override // hjc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // v63
    public final long p(long j, long j2) {
        return 0L;
    }

    @Override // bl0
    public final int p0() {
        return 0;
    }

    @Override // bl0
    public final int p1() {
        return 0;
    }

    @Override // sj9
    public final void q(tj9 tj9Var, int i, int i2) {
        cp9 cp9Var;
        ypb textSelectionHelper;
        ep9 ep9Var = (ep9) this.b;
        if (ep9Var.x || i == i2 || (cp9Var = ep9Var.s) == null || (textSelectionHelper = ((ll9) cp9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        tj9Var.post(new iz0((Object) this, (Object) tj9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // tkc
    public final int r(View view) {
        return fb9.w(view) - ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).leftMargin;
    }

    @Override // v63
    public final long s(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // moa
    public final void t(boolean z) {
        switch (this.a) {
            case 19:
                h3b h3bVar = (h3b) this.b;
                fm0 fm0Var = h3bVar.Z;
                if (fm0Var != null) {
                    fm0Var.a(z, true);
                }
                d35 d35Var = h3bVar.s;
                if (d35Var != null) {
                    d35Var.invalidate();
                    break;
                }
                break;
            default:
                qlb qlbVar = (qlb) this.b;
                fm0 fm0Var2 = qlbVar.Z;
                if (fm0Var2 != null) {
                    fm0Var2.a(z, true);
                }
                d35 d35Var2 = qlbVar.s;
                if (d35Var2 != null) {
                    d35Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // tha
    public final void u() {
        switch (this.a) {
            case 11:
                break;
            default:
                ((StickersActivity) this.b).d0();
                break;
        }
    }

    @Override // sj9
    public final boolean v(tj9 tj9Var) {
        return false;
    }

    @Override // v63
    public final b69 w(long j) {
        return (b69) this.b;
    }

    @Override // bl0
    public final int x0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return fn2.f(profileActivity.e2(), 352321535, ol0Var.a(ol0Var.d));
    }

    @Override // bl0
    public final int x1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return xrb.p1(profileActivity.e2(), ol0Var.a(ol0Var.b));
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        nk9 nk9Var = (nk9) this.b;
        nk9Var.v0(i, i2, z);
        z87 z87Var = nk9Var.P0;
        if (z87Var != null) {
            z87Var.g();
            nk9Var.P0 = null;
        }
    }

    @Override // smc
    public final boolean z(int i) {
        mmc mmcVar = ((umc) this.b).M;
        if (mmcVar == null) {
            return false;
        }
        return mmcVar.c(i);
    }

    @Override // hjc
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    private final void b0() {
    }

    @Override // sj9
    public final void F() {
    }

    @Override // smc
    public final void V() {
    }

    @Override // l2a
    public final void x() {
    }

    @Override // sj9
    public final void K(CharSequence charSequence) {
    }

    @Override // fgb
    public final void j(boolean z) {
    }

    @Override // hjc
    public final void onSeekFinished(uj ujVar) {
    }

    @Override // hjc
    public final void onSeekStarted(uj ujVar) {
    }

    @Override // hjc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ es8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public es8(byte b) {
        this.a = b;
        switch (b) {
            case 25:
                break;
            default:
                this.b = new jnf((byte) 17);
                break;
        }
    }

    @Override // v63
    public final long k(long j, long j2) {
        return j2;
    }

    @Override // sj9
    public final void m(int i, int i2) {
    }

    @Override // hjc
    public final void onError(jjc jjcVar, Exception exc) {
    }

    @Override // hjc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
