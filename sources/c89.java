// default package

import android.R;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class c89 implements wn0, awb, ene, rga, bl, nw9, hx9, rwa, s78, ple, spa, r0b, gb3, ud8, e07, uga, pf2, h9, dpe, WebMessageListenerBoundaryInterface, cr9 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ c89() {
        this.a = (byte) 25;
    }

    @Override // r0b
    public final void A0() {
        ((y66) this.b).k();
    }

    @Override // pf2
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override // gb3
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // gb3
    public final long C0(long j, long j2) {
        return 0L;
    }

    @Override // nw9
    public final void C1() {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            uz9 uz9Var = ((qz9) j0aVar).a;
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.g();
            }
            uz9Var.s3.onContentChanged();
        }
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ey9 ey9Var = (ey9) this.b;
        ey9Var.E0(i, i2, z);
        vj7 vj7Var = ey9Var.S0;
        if (vj7Var != null) {
            vj7Var.g();
            ey9Var.S0 = null;
        }
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        ica icaVar = (ica) this.b;
        icaVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        icaVar.s.requestLayout();
        return w9f.b;
    }

    @Override // r0b
    public final c8 E0(String str) {
        c8 g = ((y66) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // wn0
    public final int E1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.E1();
        }
        return 0;
    }

    @Override // nw9
    public final qpd F0() {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            return ((qz9) j0aVar).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // hx9
    public final void G(ix9 ix9Var, int i, int i2) {
        s2a s2aVar;
        qpd textSelectionHelper;
        u2a u2aVar = (u2a) this.b;
        if (u2aVar.x || i == i2 || (s2aVar = u2aVar.s) == null || (textSelectionHelper = ((bz9) s2aVar).a.getTextSelectionHelper()) == null) {
            return;
        }
        ix9Var.post(new a21((Object) this, (Object) ix9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // wn0
    public final int G0() {
        n4b n4bVar;
        n4b n4bVar2;
        wn0 g2 = g2();
        if (g2 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        n4bVar = ((e) profileActivity).simpleActionBar;
        if (n4bVar == null) {
            return 0;
        }
        n4bVar2 = ((e) profileActivity).simpleActionBar;
        if (n4bVar2.D0) {
            return g2.G0();
        }
        return 0;
    }

    @Override // spa
    public final void G1(Location location) {
        wpa wpaVar = (wpa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = an.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = an.c0(location.getLongitude());
        HashMap hashMap = wpaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            vh7 vh7Var = (vh7) ((Map.Entry) it.next()).getValue();
            wpaVar.q0(upa.d(tL_messageMediaGeo, vh7.E0(vh7Var.k), vh7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // pf2
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
        oud oudVar = (oud) this.b;
        oub oubVar = oudVar.I;
        if (oudVar.a()) {
            oudVar.H = 0;
            wf2Var.invalidate();
            an.r(oubVar);
            an.i3(oubVar, 5000L);
        }
    }

    @Override // rga
    public final void H0(float f) {
        vh7 vh7Var = ((ew9) this.b).T;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
    }

    @Override // ene
    public final int I(View view) {
        return ap9.w(view) - ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).leftMargin;
    }

    @Override // hx9
    public final void I1(ix9 ix9Var) {
        jn0 jn0Var;
        u2a u2aVar = (u2a) this.b;
        s2a s2aVar = u2aVar.s;
        if (s2aVar == null || (jn0Var = u2aVar.a) == null) {
            return;
        }
        uz9 uz9Var = ((bz9) s2aVar).a;
        ArrayList arrayList = uz9Var.w3;
        long j = jn0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((jn0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                iy9 iy9Var = uz9Var.U3;
                if (iy9Var != null) {
                    iy9Var.d();
                }
                jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = jn0Var.k;
                ArrayList arrayList3 = jn0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    kl4.v(1, arrayList3);
                }
                arrayList.add(i + 1, jn0Var2);
                uz9Var.C4();
                uz9Var.j3.O(false);
                iy9 iy9Var2 = uz9Var.U3;
                if (iy9Var2 != null) {
                    iy9Var2.h();
                }
                uz9Var.post(new py9(uz9Var, jn0Var2, (byte) 26));
            }
        }
    }

    @Override // pf2
    public final boolean J() {
        return false;
    }

    @Override // wn0
    public final float J0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.J0();
        }
        return -1.0f;
    }

    @Override // wn0
    public final float K0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.K0();
        }
        return -1.0f;
    }

    @Override // pf2
    public final yu8 K1() {
        return null;
    }

    @Override // pf2
    public final boolean L() {
        return false;
    }

    @Override // hx9
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    @Override // pf2
    public final boolean M1(long j) {
        return false;
    }

    @Override // gb3
    public final dk9 N(long j) {
        return (dk9) this.b;
    }

    @Override // nw9
    public final void N0(CharSequence charSequence) {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            qz9 qz9Var = (qz9) j0aVar;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            qz9Var.a.D4(charSequence.toString());
        }
    }

    @Override // ud8
    public final void N1(float f) {
        ((umb) this.b).setOutlineWidth(f);
    }

    @Override // pf2
    public final int O() {
        return 0;
    }

    @Override // pf2
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override // ene
    public final View O1(int i) {
        return ((ap9) this.b).q(i);
    }

    @Override // pf2
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override // pf2
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override // hx9
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // gb3
    public final long R1() {
        return 0L;
    }

    @Override // dpe
    public final boolean S(int i) {
        xoe xoeVar = ((fpe) this.b).P;
        if (xoeVar == null) {
            return false;
        }
        return xoeVar.c(i);
    }

    @Override // pf2
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override // pf2
    public final by1 T() {
        return null;
    }

    @Override // ene
    public final int V0() {
        ap9 ap9Var = (ap9) this.b;
        return ap9Var.m - ap9Var.D();
    }

    @Override // pf2
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override // dpe
    public final void X0(ArrayList arrayList) {
        xoe xoeVar = ((fpe) this.b).P;
        if (xoeVar == null) {
            return;
        }
        xoeVar.a(arrayList);
    }

    @Override // ene
    public final int X1(View view) {
        return ap9.x(view) + ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).rightMargin;
    }

    @Override // rga
    public final void Y(float f) {
        ew9 ew9Var = (ew9) this.b;
        vh7 vh7Var = ew9Var.T;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(ew9Var.T, f);
    }

    @Override // nw9
    public final ppd Y0() {
        return (l0a) this.b;
    }

    @Override // pf2
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override // gb3
    public final long Z1(long j) {
        return 1L;
    }

    @Override // dpe
    public final void a(float f) {
        fpe fpeVar = (fpe) this.b;
        View[] viewArr = fpeVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                fpeVar.G();
                fpeVar.h.put(fpeVar.f[1], viewArr[1]);
                fpeVar.removeView(viewArr[1]);
                fpeVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            fpeVar.A(fpeVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (fpeVar.H) {
            fpeVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            fpeVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            fpeVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            fpeVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        fpeVar.w(false);
    }

    @Override // pf2
    public final boolean a0() {
        return false;
    }

    @Override // r0b
    public final c8 a2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        y66 y66Var = (y66) this.b;
        int A = y66Var.A();
        y66Var.b(i, str, new y47((Object) runnable, z2, (Object) y66Var, (byte) 24), z);
        View z3 = y66Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        aff affVar = (aff) ((kff) obj).k();
        vnd vndVar = (vnd) this.b;
        Parcel c = affVar.c();
        eef.b(c, vndVar);
        try {
            affVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override // pf2
    public final boolean b() {
        switch (this.a) {
            case 23:
                return ((oud) this.b).a();
            default:
                fpe fpeVar = (fpe) this.b;
                return (fpeVar.y || fpeVar.L) ? false : true;
        }
    }

    @Override // pf2
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override // gb3
    public final long b2(long j, long j2) {
        return 1L;
    }

    @Override // e07
    public final void c(int i, z83 z83Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, z83Var.i, j, i2);
    }

    @Override // awb
    public final void c0(long j, int i, pm8 pm8Var) {
        q79 q79Var = (q79) this.b;
        int i2 = ProfileStoriesView.w0;
        q79Var.f(true, false);
        pm8Var.run();
    }

    @Override // nw9
    public final jn0 c1() {
        return ((l0a) this.b).a;
    }

    @Override // dpe
    public final void d(int i, boolean z) {
        fpe fpeVar = (fpe) this.b;
        fpeVar.H = z;
        fpeVar.d = i;
        fpeVar.K(1);
        fpeVar.y(i, z);
        View[] viewArr = fpeVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                fpeVar.F(view2, measuredWidth);
            } else {
                fpeVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // pf2
    public final boolean d0() {
        return ((oud) this.b).a();
    }

    @Override // nw9
    public final boolean d1() {
        j0a j0aVar = ((l0a) this.b).K;
        return j0aVar != null && ((qz9) j0aVar).a.e5();
    }

    @Override // nw9, hx9
    public final void e(ix9 ix9Var) {
        switch (this.a) {
            case 8:
                j0a j0aVar = ((l0a) this.b).K;
                if (j0aVar != null) {
                    uz9 uz9Var = ((qz9) j0aVar).a;
                    uz9Var.r4(ix9Var);
                    uz9Var.s3.X(ix9Var, true);
                    break;
                }
                break;
            default:
                s2a s2aVar = ((u2a) this.b).s;
                if (s2aVar != null) {
                    uz9 uz9Var2 = ((bz9) s2aVar).a;
                    uz9Var2.r4(ix9Var);
                    uz9Var2.s3.X(ix9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // gb3
    public final long f(long j) {
        return 0L;
    }

    @Override // nw9
    public final void f2() {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            ((qz9) j0aVar).a.f4();
        }
    }

    public final wn0 g2() {
        n4b n4bVar;
        n4b n4bVar2;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        n4bVar = ((e) profileActivity).simpleActionBar;
        if (n4bVar == null) {
            return null;
        }
        n4bVar2 = ((e) profileActivity).simpleActionBar;
        return n4bVar2.getMenuGlassColorProvider();
    }

    @Override // ud8
    public final float get() {
        return ((umb) this.b).J;
    }

    @Override // uga
    public final CharSequence getContentDescription() {
        jsd jsdVar = (jsd) this.b;
        return String.valueOf(Math.round((jsdVar.b.getProgress() * (jsdVar.d - r0)) + jsdVar.c));
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // e07
    public final void h(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // uga
    public final int h0() {
        jsd jsdVar = (jsd) this.b;
        return jsdVar.d - jsdVar.c;
    }

    @Override // pf2
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean i() {
        return true;
    }

    @Override // pf2
    public final boolean i1() {
        return false;
    }

    @Override // pf2
    public final boolean i2(int i) {
        return false;
    }

    @Override // ene
    public final int j0() {
        return ((ap9) this.b).C();
    }

    @Override // pf2
    public final /* synthetic */ boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override // pf2
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override // dpe
    public final void k() {
        ((fpe) this.b).q();
    }

    @Override // pf2
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean k1(wf2 wf2Var, int i) {
        return i == ((oud) this.b).H;
    }

    @Override // wn0
    public final int l() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.l();
        }
        return ord.u0(ord.A8, ((ProfileActivity) this.b).D0);
    }

    @Override // pf2
    public final rpd l2() {
        return null;
    }

    @Override // awb
    public final boolean m(long j, int i, int i2, int i3, bwb bwbVar) {
        ImageReceiver imageReceiver;
        vc9 vc9Var;
        vc9 vc9Var2;
        bwbVar.b = null;
        bwbVar.c = null;
        q79 q79Var = (q79) this.b;
        n79 n79Var = q79Var.h;
        ArrayList arrayList = q79Var.x;
        if (q79Var.R < 0.2f) {
            bwbVar.b = n79Var.getImageReceiver();
            bwbVar.c = null;
            bwbVar.a = n79Var;
            bwbVar.h = 0.0f;
            bwbVar.i = an.q.y;
            bwbVar.g = (View) q79Var.getParent();
            bwbVar.d = q79Var.H;
            bwbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                vc9Var = null;
                vc9Var2 = null;
                break;
            }
            vc9 vc9Var3 = (vc9) arrayList.get(i4);
            if (vc9Var3.e < 1.0f || vc9Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                vc9 d = ProfileStoriesView.d(i5 >= 0 ? (vc9) arrayList.get(i5) : null, i6 >= 0 ? (vc9) arrayList.get(i6) : null, vc9Var3);
                imageReceiver = vc9Var3.b;
                vc9Var2 = d;
                vc9Var = vc9Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        bwbVar.c = imageReceiver;
        bwbVar.b = null;
        bwbVar.a = q79Var;
        bwbVar.h = 0.0f;
        bwbVar.i = an.q.y;
        bwbVar.g = (View) q79Var.getParent();
        if (vc9Var == null || vc9Var2 == null) {
            bwbVar.f = null;
            return true;
        }
        bwbVar.f = new ri(this, new RectF(vc9Var.m), vc9Var, new RectF(vc9Var2.m), vc9Var2);
        return true;
    }

    @Override // wn0
    public final int m0() {
        n4b n4bVar;
        n4b n4bVar2;
        wn0 g2 = g2();
        if (g2 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        n4bVar = ((e) profileActivity).simpleActionBar;
        if (n4bVar == null) {
            return 0;
        }
        n4bVar2 = ((e) profileActivity).simpleActionBar;
        if (n4bVar2.D0) {
            return g2.m0();
        }
        return 0;
    }

    @Override // nw9
    public final void n1(int i, int i2) {
        iy9 iy9Var;
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar == null || (iy9Var = ((qz9) j0aVar).a.U3) == null) {
            return;
        }
        iy9Var.f(i, i2);
    }

    public final void n2() {
        xr9 xr9Var = ((zr9) this.b).d;
        if (xr9Var != null) {
            wr9 wr9Var = xr9Var.s;
            if (wr9Var != null) {
                xr9Var.cancelRunnable(wr9Var);
                xr9Var.s = null;
            }
            wr9 wr9Var2 = new wr9(xr9Var, (byte) 2);
            xr9Var.s = wr9Var2;
            xr9Var.postRunnable(wr9Var2, 1L);
        }
    }

    @Override // uga
    public final void o(boolean z, float f) {
        jsd jsdVar = (jsd) this.b;
        jsdVar.L.M0(Math.round(((jsdVar.d - r0) * f) + jsdVar.c));
    }

    @Override // pf2
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // wn0
    public final float o1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.o1();
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        rz rzVar;
        rz rzVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) g11.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        g9a[] g9aVarArr = new g9a[ports.length];
        boolean z2 = false;
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            g9a g9aVar = new g9a((byte) 16, z2);
            g9aVar.b = (WebMessagePortBoundaryInterface) g11.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            g9aVarArr[i] = g9aVar;
        }
        if (k6f.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) g11.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                rzVar = new rz(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    rzVar2 = null;
                    if (rzVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) g11.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((g6f) this.b).c(webView, rzVar2, uri, z, (x76) jsReplyProxyBoundaryInterface.getOrCreatePeer(new fm(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                rzVar = new rz(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            rzVar = new rz(webMessageBoundaryInterface.getData());
        }
        rzVar2 = rzVar;
        if (rzVar2 == null) {
        }
    }

    @Override // ple
    public final void onRenderedFirstFrame() {
        an.h3(new ay9(this, (byte) 24));
    }

    @Override // ple
    public final void onStateChanged(boolean z, int i) {
        iga igaVar = (iga) this.b;
        if (i == 4) {
            igaVar.dismiss();
        } else {
            an.r(igaVar.e0);
            an.i3(igaVar.e0, 16L);
        }
    }

    @Override // ple
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // hx9
    public final boolean p() {
        return false;
    }

    @Override // wn0
    public final int p1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.p1();
        }
        return 0;
    }

    @Override // spa
    public final void q1() {
        wpa wpaVar = (wpa) this.b;
        HashMap hashMap = wpaVar.n;
        wpaVar.getNotificationCenter().k(e38.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    public void q2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // pf2
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // pf2
    public final void r1(wf2 wf2Var, int i) {
        oud oudVar = (oud) this.b;
        oub oubVar = oudVar.I;
        if (oudVar.a()) {
            oudVar.H = 2;
            wf2Var.invalidate();
            an.r(oubVar);
            an.i3(oubVar, 5000L);
        }
    }

    public final xta r2(JSONObject jSONObject) {
        oua vqhVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            vqhVar = new bbh((byte) 18);
        } else {
            vqhVar = new vqh((byte) 26);
        }
        return vqhVar.c1((yhg) this.b, jSONObject);
    }

    @Override // nw9
    public final void s() {
        l0a l0aVar = (l0a) this.b;
        j0a j0aVar = l0aVar.K;
        if (j0aVar != null) {
            ((qz9) j0aVar).a.c4(l0aVar.a);
        }
    }

    @Override // rwa
    public final boolean s0() {
        switch (this.a) {
            case 10:
                if (an.H3()) {
                    ((y8a) this.b).M.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                q51 k = ((geb) this.b).j().k(false);
                k.u = true;
                k.j();
                break;
        }
        return true;
    }

    public final void s2(pp9 pp9Var, ai9 ai9Var, ai9 ai9Var2) {
        int i;
        int i2;
        boolean z;
        pp9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(pp9Var);
        recyclerView.h(pp9Var);
        pp9Var.q(false);
        g5b g5bVar = (g5b) recyclerView.g0;
        g5bVar.getClass();
        int i4 = ai9Var.b;
        int i5 = ai9Var.c;
        View view = pp9Var.a;
        if (ai9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = ai9Var2.b;
            i = ai9Var2.c;
            i2 = i6;
        }
        if (pp9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = pp9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            pp9Var.i = (pp9Var.h - i8) + (i8 * 1000);
            g5bVar.s(pp9Var, ai9Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = g5bVar.r(pp9Var, ai9Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override // e07
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // gb3
    public final boolean t1() {
        return true;
    }

    public void t2() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new he(view, (byte) 6));
        }
    }

    @Override // pf2
    public final String u(long j) {
        return null;
    }

    @Override // pf2
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override // pf2
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        oud oudVar = (oud) this.b;
        oub oubVar = oudVar.I;
        if (oudVar.a()) {
            oudVar.H = 2;
            an.r(oubVar);
            an.i3(oubVar, 5000L);
        }
    }

    public final void u2(pp9 pp9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        ap9 ap9Var = recyclerView.y;
        View view = pp9Var.a;
        vl2 vl2Var = recyclerView.b;
        ta7 ta7Var = ap9Var.a;
        kc5 kc5Var = (kc5) ta7Var.b;
        int indexOfChild = ((RecyclerView) kc5Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((gl2) ta7Var.c).H(indexOfChild)) {
                ta7Var.D0(view);
            }
            kc5Var.g1(indexOfChild);
        }
        vl2Var.h(view);
    }

    @Override // pf2
    public final int v0() {
        return 0;
    }

    @Override // pf2
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override // hx9
    public final boolean w0(ix9 ix9Var) {
        return false;
    }

    @Override // pf2
    public final boolean x1() {
        return false;
    }

    @Override // gb3
    public final long y(long j, long j2) {
        return 0L;
    }

    @Override // pf2
    public final boolean y0(long j) {
        return false;
    }

    @Override // rwa
    public final void z() {
        byte b = this.a;
    }

    @Override // wn0
    public final int z0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.z0();
        }
        return 0;
    }

    @Override // hx9
    public final void z1(Editable editable) {
        ((u2a) this.b).h();
    }

    public /* synthetic */ c89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ple
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    private final void o2() {
    }

    private final void p2() {
    }

    @Override // pf2
    public final void A1() {
    }

    @Override // pf2
    public final void S0() {
    }

    @Override // dpe
    public final void T1() {
    }

    @Override // pf2
    public final void d2() {
    }

    @Override // e07
    public final void e1() {
    }

    @Override // e07
    public final void flush() {
    }

    @Override // pf2
    public final void j() {
    }

    @Override // pf2
    public final void k2() {
    }

    @Override // pf2
    public final void q0() {
    }

    @Override // pf2
    public final void r() {
    }

    @Override // e07
    public final void shutdown() {
    }

    @Override // e07
    public final void start() {
    }

    @Override // uga
    public final void x() {
    }

    @Override // hx9
    public final void x0() {
    }

    @Override // pf2
    public final void B(wf2 wf2Var) {
    }

    @Override // pf2
    public final void D0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void F(wf2 wf2Var) {
    }

    @Override // pf2
    public final void H1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void J1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void L0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Q0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void R(wf2 wf2Var) {
    }

    @Override // pf2
    public final void T0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void U(vh7 vh7Var) {
    }

    @Override // pf2
    public final void W0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Z(int i) {
    }

    @Override // pf2
    public final void Z0(wf2 wf2Var) {
    }

    @Override // hx9
    public final void a1(CharSequence charSequence) {
    }

    @Override // pf2
    public final void e0(vh7 vh7Var) {
    }

    @Override // pf2
    public final void e2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void f0(String str) {
    }

    @Override // awb
    public final void g(boolean z) {
    }

    @Override // pf2
    public final void g1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void i0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void m1(sh7 sh7Var) {
    }

    @Override // pf2
    public final void m2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void n(wf2 wf2Var) {
    }

    @Override // ple
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ple
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ple
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // pf2
    public final void w1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override // pf2
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void L1(String str, String str2) {
    }

    @Override // pf2
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pf2
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // pf2
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override // pf2
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override // pf2
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override // ple
    public final void onError(rle rleVar, Exception exc) {
    }

    @Override // gb3
    public final long t(long j, long j2) {
        return j2;
    }

    @Override // pf2
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override // hx9
    public final void v(int i, int i2) {
    }

    @Override // pf2
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override // pf2
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pf2
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override // pf2
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pf2
    public final void M0(wf2 wf2Var, float f, float f2) {
    }

    @Override // pf2
    public final void c2(wf2 wf2Var, float f, float f2) {
    }

    @Override // pf2
    public final void f1(wf2 wf2Var, float f, float f2) {
    }

    @Override // pf2
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override // pf2
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void w(wf2 wf2Var, float f, float f2) {
    }

    @Override // pf2
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pf2
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // ple
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // pf2
    public final void p0(wf2 wf2Var, float f, float f2, boolean z) {
    }

    @Override // pf2
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // pf2
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // pf2
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // pf2
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
