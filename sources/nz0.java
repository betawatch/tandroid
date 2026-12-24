// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_sendWebViewData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nz0 implements px0 {
    public boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ h8c c;
    public final /* synthetic */ sz0 d;

    public nz0(sz0 sz0Var, Context context, h8c h8cVar) {
        this.d = sz0Var;
        this.b = context;
        this.c = h8cVar;
    }

    @Override // px0
    public final tu0 A() {
        sz0 sz0Var = this.d;
        if (sz0Var.G0 == null) {
            tu0 tu0Var = new tu0(this.b);
            sz0Var.G0 = tu0Var;
            tu0Var.k = sz0Var.H.getWebView();
        }
        return sz0Var.G0;
    }

    @Override // px0
    public final void a() {
        sz0 sz0Var = this.d;
        TLRPC.User a2 = pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M));
        ab7 ab7Var = new ab7((byte) 10);
        ab7Var.b = new lz0(this, (byte) 0);
        w51 V = new d61(sz0Var.u0, sz0Var.J).V(Arrays.asList(a2), cn.W2(xo6.a0(null, null, 2131753042, uwc.r(a2))), null, ab7Var);
        V.j = 5000;
        V.k(true);
    }

    @Override // px0
    public final void b() {
        this.d.m(true);
    }

    @Override // px0
    public final void c() {
        sz0 sz0Var = this.d;
        if (sz0Var.I0 != null) {
            v01 P = LaunchActivity.O1.P();
            if (P != null) {
                P.e(sz0Var.I0);
            }
            sz0Var.I0 = null;
        }
    }

    @Override // px0
    public final void d(TLRPC.Document document) {
        sz0 sz0Var = this.d;
        new d61(sz0Var.u0, sz0Var.J).q(document, xo6.M0(2131753030, null)).k(true);
    }

    @Override // px0
    public final void e(String str) {
        sz0 sz0Var = this.d;
        if (sz0Var.o() || sz0Var.O != 0 || this.a) {
            return;
        }
        this.a = true;
        TLMethod_messages_sendWebViewData tLMethod_messages_sendWebViewData = new TLMethod_messages_sendWebViewData();
        tLMethod_messages_sendWebViewData.bot = pq7.v1(sz0Var.L).r1(sz0Var.M);
        tLMethod_messages_sendWebViewData.random_id = Utilities.b.nextLong();
        tLMethod_messages_sendWebViewData.button_text = sz0Var.R;
        tLMethod_messages_sendWebViewData.data = str;
        ConnectionsManager.getInstance(sz0Var.L).sendRequest(tLMethod_messages_sendWebViewData, new mz0(this, (byte) 0));
    }

    @Override // px0
    public final void f(ArrayList arrayList) {
        int size = arrayList.size();
        sz0 sz0Var = this.d;
        new d61(sz0Var.u0, sz0Var.J).Q(R.raw.forward, 36, cn.W2(size == 1 ? xo6.a0(null, null, 2131752916, pq7.v1(sz0Var.L).D1(((Long) arrayList.get(0)).longValue(), false)) : xo6.G(arrayList.size(), "BotSharedToMany", new Object[0]))).k(true);
    }

    @Override // px0
    public final String g(boolean z, boolean z2) {
        sz0 sz0Var = this.d;
        boolean z3 = sz0Var.i0;
        if (z3 != z) {
            sz0Var.C(z, true, z2);
            return null;
        }
        if (z3) {
            return "ALREADY_FULLSCREEN";
        }
        return null;
    }

    @Override // px0
    public final boolean h() {
        sz0 sz0Var = this.d;
        if (sz0Var.o()) {
            return false;
        }
        return x57.e0(sz0Var.L).m(sz0Var.M) || pq7.v1(sz0Var.L).Y3.contains(Long.valueOf(sz0Var.M));
    }

    @Override // px0
    public final void i(boolean z) {
        sz0 sz0Var = this.d;
        ImageView backButton = sz0Var.b0.getBackButton();
        sz0Var.B0 = z;
        cn.P3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        xs0 xs0Var = sz0Var.r0;
        if (xs0Var != null) {
            xs0Var.O = z;
            xs0Var.invalidate();
        }
    }

    @Override // px0
    public final void j() {
        z();
    }

    @Override // px0
    public final void k(boolean z) {
        this.d.w0 = z;
    }

    @Override // px0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        sz0 sz0Var = this.d;
        oz0 oz0Var = sz0Var.q0;
        xr0 xr0Var = new xr0();
        xr0Var.a = z;
        xr0Var.b = z2;
        xr0Var.c = z3;
        xr0Var.d = z4;
        xr0Var.e = str;
        xr0Var.f = j;
        xr0Var.g = i;
        xr0Var.h = i2;
        xr0Var.i = str2;
        int totalHeight = oz0Var.getTotalHeight();
        oz0Var.e.d = xr0Var;
        yr0.b(oz0Var.f[1].l, xr0Var, true);
        oz0Var.invalidate();
        if (totalHeight != oz0Var.getTotalHeight() && oz0Var.r != null) {
            int totalHeight2 = oz0Var.getTotalHeight();
            Runnable runnable = oz0Var.r;
            if (totalHeight < totalHeight2) {
                cn.h3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (sz0Var.i0) {
            sz0Var.I();
            sz0Var.L();
        }
    }

    @Override // px0
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override // px0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        sz0 sz0Var = this.d;
        jz0 jz0Var = sz0Var.x;
        rz0 rz0Var = sz0Var.f;
        e lastFragment = ((LaunchActivity) sz0Var.p0).O().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            cn.x1(rz0Var);
            ef efVar = new ef(3, null, sz0Var.getContext());
            efVar.r(150L);
            ygb.v(sz0Var.L, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(efVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            pq7.v1(sz0Var.L).o4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            jz0Var.d(jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY()));
            cn.x1(rz0Var);
            bb8 bb8Var = new bb8(this.b);
            bb8Var.show();
            pVar.d1 = new eg((Object) this, (Object) bb8Var, (Object) str, (byte) 7);
            pVar.c1 = this.c;
            bb8Var.c(pVar);
        }
    }

    @Override // px0
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override // px0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        sz0 sz0Var = this.d;
        oz0 oz0Var = sz0Var.q0;
        xr0 xr0Var = new xr0();
        xr0Var.a = z;
        xr0Var.b = z2;
        xr0Var.c = z3;
        xr0Var.d = z4;
        xr0Var.e = str;
        xr0Var.f = j;
        xr0Var.g = i;
        xr0Var.h = i2;
        xr0Var.i = null;
        int totalHeight = oz0Var.getTotalHeight();
        oz0Var.e.c = xr0Var;
        wr0[] wr0VarArr = oz0Var.f;
        wr0VarArr[0].l.a();
        if (xr0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) xr0Var.e);
            spannableStringBuilder.setSpan(new co(xr0Var.f, 1.4f, wr0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            wr0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            wr0VarArr[0].l.t(xr0Var.e, true, true);
        }
        oz0Var.invalidate();
        if (totalHeight != oz0Var.getTotalHeight() && oz0Var.r != null) {
            int totalHeight2 = oz0Var.getTotalHeight();
            Runnable runnable = oz0Var.r;
            if (totalHeight < totalHeight2) {
                cn.h3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (sz0Var.i0) {
            sz0Var.I();
            sz0Var.L();
        }
    }

    @Override // px0
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override // px0
    public final void s() {
        jz0 jz0Var = this.d.x;
        if (jz0Var.c) {
            return;
        }
        jz0Var.d(jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY()));
    }

    @Override // px0
    public final void t(boolean z) {
        this.d.g0 = z;
    }

    @Override // px0
    public final void u(int i, int i2, boolean z) {
        sz0 sz0Var = this.d;
        sz0Var.z0 = i;
        sz0Var.y(i2, z, true);
    }

    @Override // px0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        sz0 sz0Var = this.d;
        if (isEmpty) {
            Activity activity = sz0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof yx1) {
                    ((yx1) lastFragment).e0.setFieldText("@" + uwc.p(user) + " " + str);
                    sz0Var.m(false);
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        gq3 gq3Var = new gq3(bundle);
        cn.x1(sz0Var.f);
        bb8 bb8Var = new bb8(this.b);
        gq3Var.H2 = new ov((Object) this, (Object) user, (Object) bb8Var, str, (byte) 2);
        bb8Var.show();
        bb8Var.c(gq3Var);
    }

    @Override // px0
    public final void w(boolean z) {
        sz0 sz0Var = this.d;
        h8c h8cVar = sz0Var.J;
        FrameLayout frameLayout = sz0Var.u0;
        TLRPC.User a2 = pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M));
        byte b = 1;
        if (z) {
            ab7 ab7Var = new ab7((byte) 10);
            xo6.M0(2131743331, null);
            ab7Var.b = new lz0(this, b);
            w51 V = new d61(frameLayout, h8cVar).V(Arrays.asList(a2), cn.W2(xo6.a0(null, null, 2131753000, uwc.r(a2))), null, ab7Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        yz6.t(null, null, 2131753002, new Object[]{uwc.r(a2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) cn.H2(cn.m2(xo6.M0(2131753001, null), new lz0(this, (byte) 2)), true));
        w51 P = new d61(frameLayout, h8cVar).P(R.raw.error, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override // px0
    public final void x(int i) {
        r(i);
    }

    @Override // px0
    public final void y(boolean z) {
        jz0 jz0Var = this.d.x;
        if (jz0Var != null) {
            jz0Var.setAllowSwipes(z);
        }
    }

    @Override // px0
    public final void z() {
        this.d.m(false);
    }

    @Override // px0
    public final void o(int i, boolean z) {
    }
}
