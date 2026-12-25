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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mz0 implements ox0 {
    public boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ rz0 d;

    public mz0(rz0 rz0Var, Context context, z6c z6cVar) {
        this.d = rz0Var;
        this.b = context;
        this.c = z6cVar;
    }

    @Override // ox0
    public final su0 A() {
        rz0 rz0Var = this.d;
        if (rz0Var.G0 == null) {
            su0 su0Var = new su0(this.b);
            rz0Var.G0 = su0Var;
            su0Var.k = rz0Var.H.getWebView();
        }
        return rz0Var.G0;
    }

    @Override // ox0
    public final void a() {
        rz0 rz0Var = this.d;
        TLRPC.User b2 = cq7.w1(rz0Var.L).b2(Long.valueOf(rz0Var.M));
        la7 la7Var = new la7((byte) 10);
        la7Var.b = new kz0(this, (byte) 0);
        u51 V = new b61(rz0Var.u0, rz0Var.J).V(Arrays.asList(b2), cn.W2(uo6.a0(null, null, 2131753042, lvc.r(b2))), null, la7Var);
        V.j = 5000;
        V.k(true);
    }

    @Override // ox0
    public final void b() {
        this.d.m(true);
    }

    @Override // ox0
    public final void c() {
        rz0 rz0Var = this.d;
        if (rz0Var.I0 != null) {
            u01 P = LaunchActivity.N1.P();
            if (P != null) {
                P.e(rz0Var.I0);
            }
            rz0Var.I0 = null;
        }
    }

    @Override // ox0
    public final void d(TLRPC.Document document) {
        rz0 rz0Var = this.d;
        new b61(rz0Var.u0, rz0Var.J).q(document, uo6.M0(2131753030, null)).k(true);
    }

    @Override // ox0
    public final void e(String str) {
        rz0 rz0Var = this.d;
        if (rz0Var.o() || rz0Var.O != 0 || this.a) {
            return;
        }
        this.a = true;
        TLMethod_messages_sendWebViewData tLMethod_messages_sendWebViewData = new TLMethod_messages_sendWebViewData();
        tLMethod_messages_sendWebViewData.bot = cq7.w1(rz0Var.L).s1(rz0Var.M);
        tLMethod_messages_sendWebViewData.random_id = Utilities.b.nextLong();
        tLMethod_messages_sendWebViewData.button_text = rz0Var.R;
        tLMethod_messages_sendWebViewData.data = str;
        ConnectionsManager.getInstance(rz0Var.L).sendRequest(tLMethod_messages_sendWebViewData, new lz0(this, (byte) 0));
    }

    @Override // ox0
    public final void f(ArrayList arrayList) {
        int size = arrayList.size();
        rz0 rz0Var = this.d;
        new b61(rz0Var.u0, rz0Var.J).Q(R.raw.forward, 36, cn.W2(size == 1 ? uo6.a0(null, null, 2131752916, cq7.w1(rz0Var.L).E1(((Long) arrayList.get(0)).longValue(), false)) : uo6.G(arrayList.size(), "BotSharedToMany", new Object[0]))).k(true);
    }

    @Override // ox0
    public final String g(boolean z, boolean z2) {
        rz0 rz0Var = this.d;
        boolean z3 = rz0Var.i0;
        if (z3 != z) {
            rz0Var.C(z, true, z2);
            return null;
        }
        if (z3) {
            return "ALREADY_FULLSCREEN";
        }
        return null;
    }

    @Override // ox0
    public final boolean h() {
        rz0 rz0Var = this.d;
        if (rz0Var.o()) {
            return false;
        }
        return i57.e0(rz0Var.L).m(rz0Var.M) || cq7.w1(rz0Var.L).Y3.contains(Long.valueOf(rz0Var.M));
    }

    @Override // ox0
    public final void i(boolean z) {
        rz0 rz0Var = this.d;
        ImageView backButton = rz0Var.b0.getBackButton();
        rz0Var.B0 = z;
        cn.P3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        ws0 ws0Var = rz0Var.r0;
        if (ws0Var != null) {
            ws0Var.O = z;
            ws0Var.invalidate();
        }
    }

    @Override // ox0
    public final void j() {
        z();
    }

    @Override // ox0
    public final void k(boolean z) {
        this.d.w0 = z;
    }

    @Override // ox0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        rz0 rz0Var = this.d;
        nz0 nz0Var = rz0Var.q0;
        wr0 wr0Var = new wr0();
        wr0Var.a = z;
        wr0Var.b = z2;
        wr0Var.c = z3;
        wr0Var.d = z4;
        wr0Var.e = str;
        wr0Var.f = j;
        wr0Var.g = i;
        wr0Var.h = i2;
        wr0Var.i = str2;
        int totalHeight = nz0Var.getTotalHeight();
        nz0Var.e.d = wr0Var;
        xr0.b(nz0Var.f[1].l, wr0Var, true);
        nz0Var.invalidate();
        if (totalHeight != nz0Var.getTotalHeight() && nz0Var.r != null) {
            int totalHeight2 = nz0Var.getTotalHeight();
            Runnable runnable = nz0Var.r;
            if (totalHeight < totalHeight2) {
                cn.h3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (rz0Var.i0) {
            rz0Var.I();
            rz0Var.L();
        }
    }

    @Override // ox0
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override // ox0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        rz0 rz0Var = this.d;
        iz0 iz0Var = rz0Var.x;
        qz0 qz0Var = rz0Var.f;
        e lastFragment = ((LaunchActivity) rz0Var.p0).O().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            cn.x1(qz0Var);
            ef efVar = new ef(3, null, rz0Var.getContext());
            efVar.r(150L);
            zfb.v(rz0Var.L, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(efVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            cq7.w1(rz0Var.L).p4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            iz0Var.d(iz0Var.getTopActionBarOffsetY() + (-iz0Var.getOffsetY()));
            cn.x1(qz0Var);
            ea8 ea8Var = new ea8(this.b);
            ea8Var.show();
            pVar.d1 = new eg((Object) this, (Object) ea8Var, (Object) str, (byte) 7);
            pVar.c1 = this.c;
            ea8Var.c(pVar);
        }
    }

    @Override // ox0
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override // ox0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        rz0 rz0Var = this.d;
        nz0 nz0Var = rz0Var.q0;
        wr0 wr0Var = new wr0();
        wr0Var.a = z;
        wr0Var.b = z2;
        wr0Var.c = z3;
        wr0Var.d = z4;
        wr0Var.e = str;
        wr0Var.f = j;
        wr0Var.g = i;
        wr0Var.h = i2;
        wr0Var.i = null;
        int totalHeight = nz0Var.getTotalHeight();
        nz0Var.e.c = wr0Var;
        vr0[] vr0VarArr = nz0Var.f;
        vr0VarArr[0].l.a();
        if (wr0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) wr0Var.e);
            spannableStringBuilder.setSpan(new co(wr0Var.f, 1.4f, vr0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            vr0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            vr0VarArr[0].l.t(wr0Var.e, true, true);
        }
        nz0Var.invalidate();
        if (totalHeight != nz0Var.getTotalHeight() && nz0Var.r != null) {
            int totalHeight2 = nz0Var.getTotalHeight();
            Runnable runnable = nz0Var.r;
            if (totalHeight < totalHeight2) {
                cn.h3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (rz0Var.i0) {
            rz0Var.I();
            rz0Var.L();
        }
    }

    @Override // ox0
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override // ox0
    public final void s() {
        iz0 iz0Var = this.d.x;
        if (iz0Var.c) {
            return;
        }
        iz0Var.d(iz0Var.getTopActionBarOffsetY() + (-iz0Var.getOffsetY()));
    }

    @Override // ox0
    public final void t(boolean z) {
        this.d.g0 = z;
    }

    @Override // ox0
    public final void u(int i, int i2, boolean z) {
        rz0 rz0Var = this.d;
        rz0Var.z0 = i;
        rz0Var.y(i2, z, true);
    }

    @Override // ox0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        rz0 rz0Var = this.d;
        if (isEmpty) {
            Activity activity = rz0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof wx1) {
                    ((wx1) lastFragment).e0.setFieldText("@" + lvc.p(user) + " " + str);
                    rz0Var.m(false);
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
        eq3 eq3Var = new eq3(bundle);
        cn.x1(rz0Var.f);
        ea8 ea8Var = new ea8(this.b);
        eq3Var.H2 = new ov((Object) this, (Object) user, (Object) ea8Var, str, (byte) 2);
        ea8Var.show();
        ea8Var.c(eq3Var);
    }

    @Override // ox0
    public final void w(boolean z) {
        rz0 rz0Var = this.d;
        z6c z6cVar = rz0Var.J;
        FrameLayout frameLayout = rz0Var.u0;
        TLRPC.User b2 = cq7.w1(rz0Var.L).b2(Long.valueOf(rz0Var.M));
        byte b = 1;
        if (z) {
            la7 la7Var = new la7((byte) 10);
            uo6.M0(2131743334, null);
            la7Var.b = new kz0(this, b);
            u51 V = new b61(frameLayout, z6cVar).V(Arrays.asList(b2), cn.W2(uo6.a0(null, null, 2131753000, lvc.r(b2))), null, la7Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        jz6.u(null, null, 2131753002, new Object[]{lvc.r(b2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) cn.H2(cn.m2(uo6.M0(2131753001, null), new kz0(this, (byte) 2)), true));
        u51 P = new b61(frameLayout, z6cVar).P(R.raw.error, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override // ox0
    public final void x(int i) {
        r(i);
    }

    @Override // ox0
    public final void y(boolean z) {
        iz0 iz0Var = this.d.x;
        if (iz0Var != null) {
            iz0Var.setAllowSwipes(z);
        }
    }

    @Override // ox0
    public final void z() {
        this.d.m(false);
    }

    @Override // ox0
    public final void o(int i, boolean z) {
    }
}
