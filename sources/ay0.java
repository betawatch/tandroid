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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ay0 implements dw0 {
    public boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ iwb c;
    public final /* synthetic */ fy0 d;

    public ay0(fy0 fy0Var, Context context, iwb iwbVar) {
        this.d = fy0Var;
        this.b = context;
        this.c = iwbVar;
    }

    @Override // dw0
    public final ft0 A() {
        fy0 fy0Var = this.d;
        if (fy0Var.D0 == null) {
            ft0 ft0Var = new ft0(this.b);
            fy0Var.D0 = ft0Var;
            ft0Var.k = fy0Var.E.getWebView();
        }
        return fy0Var.D0;
    }

    @Override // dw0
    public final void a() {
        fy0 fy0Var = this.d;
        TLRPC.User X1 = xi7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
        i37 i37Var = new i37((byte) 9, false);
        i37Var.b = new yx0(this, (byte) 0);
        e41 V = new m41(fy0Var.r0, fy0Var.G).V(Arrays.asList(X1), bm.V2(kh6.a0(null, null, 2131753073, bkc.r(X1))), null, i37Var);
        V.j = 5000;
        V.k(true);
    }

    @Override // dw0
    public final void b() {
        this.d.m(true);
    }

    @Override // dw0
    public final void c() {
        fy0 fy0Var = this.d;
        if (fy0Var.F0 != null) {
            hz0 O = LaunchActivity.H1.O();
            if (O != null) {
                O.e(fy0Var.F0);
            }
            fy0Var.F0 = null;
        }
    }

    @Override // dw0
    public final void d(TLRPC.Document document) {
        fy0 fy0Var = this.d;
        new m41(fy0Var.r0, fy0Var.G).q(document, kh6.M0(2131753061, null)).k(true);
    }

    @Override // dw0
    public final void e(String str) {
        fy0 fy0Var = this.d;
        if (fy0Var.o() || fy0Var.L != 0 || this.a) {
            return;
        }
        this.a = true;
        TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
        tL_messages_sendWebViewData.bot = xi7.s1(fy0Var.I).o1(fy0Var.J);
        tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
        tL_messages_sendWebViewData.button_text = fy0Var.O;
        tL_messages_sendWebViewData.data = str;
        ConnectionsManager.getInstance(fy0Var.I).sendRequest(tL_messages_sendWebViewData, new zx0(this, (byte) 0));
    }

    @Override // dw0
    public final void f(ArrayList arrayList) {
        int size = arrayList.size();
        fy0 fy0Var = this.d;
        new m41(fy0Var.r0, fy0Var.G).Q(R.raw.forward, 36, bm.V2(size == 1 ? kh6.a0(null, null, 2131752947, xi7.s1(fy0Var.I).A1(((Long) arrayList.get(0)).longValue(), false)) : kh6.G(arrayList.size(), "BotSharedToMany", new Object[0]))).k(true);
    }

    @Override // dw0
    public final String g(boolean z, boolean z2) {
        fy0 fy0Var = this.d;
        boolean z3 = fy0Var.f0;
        if (z3 != z) {
            fy0Var.C(z, true, z2);
            return null;
        }
        if (z3) {
            return "ALREADY_FULLSCREEN";
        }
        return null;
    }

    @Override // dw0
    public final boolean h() {
        fy0 fy0Var = this.d;
        if (fy0Var.o()) {
            return false;
        }
        return dy6.d0(fy0Var.I).l(fy0Var.J) || xi7.s1(fy0Var.I).V3.contains(Long.valueOf(fy0Var.J));
    }

    @Override // dw0
    public final void i(boolean z) {
        fy0 fy0Var = this.d;
        ImageView backButton = fy0Var.Y.getBackButton();
        fy0Var.y0 = z;
        bm.O3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        gr0 gr0Var = fy0Var.o0;
        if (gr0Var != null) {
            gr0Var.L = z;
            gr0Var.invalidate();
        }
    }

    @Override // dw0
    public final void j() {
        z();
    }

    @Override // dw0
    public final void k(boolean z) {
        this.d.t0 = z;
    }

    @Override // dw0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        fy0 fy0Var = this.d;
        by0 by0Var = fy0Var.n0;
        gq0 gq0Var = new gq0();
        gq0Var.a = z;
        gq0Var.b = z2;
        gq0Var.c = z3;
        gq0Var.d = z4;
        gq0Var.e = str;
        gq0Var.f = j;
        gq0Var.g = i;
        gq0Var.h = i2;
        gq0Var.i = str2;
        int totalHeight = by0Var.getTotalHeight();
        by0Var.e.d = gq0Var;
        hq0.b(by0Var.f[1].l, gq0Var, true);
        by0Var.invalidate();
        if (totalHeight != by0Var.getTotalHeight() && by0Var.r != null) {
            int totalHeight2 = by0Var.getTotalHeight();
            Runnable runnable = by0Var.r;
            if (totalHeight < totalHeight2) {
                bm.g3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (fy0Var.f0) {
            fy0Var.I();
            fy0Var.L();
        }
    }

    @Override // dw0
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override // dw0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        fy0 fy0Var = this.d;
        wx0 wx0Var = fy0Var.x;
        ey0 ey0Var = fy0Var.f;
        e lastFragment = ((LaunchActivity) fy0Var.m0).N().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            bm.w1(ey0Var);
            de deVar = new de(3, null, fy0Var.getContext());
            deVar.r(150L);
            s5b.v(fy0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(deVar, (byte) 4), new y0(this, str, (byte) 8));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            xi7.s1(fy0Var.I).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
            bm.w1(ey0Var);
            d28 d28Var = new d28(this.b);
            d28Var.show();
            pVar.a1 = new cf((Object) this, (Object) d28Var, (Object) str, (byte) 7);
            pVar.Z0 = this.c;
            d28Var.c(pVar);
        }
    }

    @Override // dw0
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override // dw0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        fy0 fy0Var = this.d;
        by0 by0Var = fy0Var.n0;
        gq0 gq0Var = new gq0();
        gq0Var.a = z;
        gq0Var.b = z2;
        gq0Var.c = z3;
        gq0Var.d = z4;
        gq0Var.e = str;
        gq0Var.f = j;
        gq0Var.g = i;
        gq0Var.h = i2;
        gq0Var.i = null;
        int totalHeight = by0Var.getTotalHeight();
        by0Var.e.c = gq0Var;
        fq0[] fq0VarArr = by0Var.f;
        fq0VarArr[0].l.a();
        if (gq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) gq0Var.e);
            spannableStringBuilder.setSpan(new bn(gq0Var.f, 1.4f, fq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            fq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            fq0VarArr[0].l.t(gq0Var.e, true, true);
        }
        by0Var.invalidate();
        if (totalHeight != by0Var.getTotalHeight() && by0Var.r != null) {
            int totalHeight2 = by0Var.getTotalHeight();
            Runnable runnable = by0Var.r;
            if (totalHeight < totalHeight2) {
                bm.g3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (fy0Var.f0) {
            fy0Var.I();
            fy0Var.L();
        }
    }

    @Override // dw0
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override // dw0
    public final void s() {
        wx0 wx0Var = this.d.x;
        if (wx0Var.c) {
            return;
        }
        wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
    }

    @Override // dw0
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override // dw0
    public final void u(int i, int i2, boolean z) {
        fy0 fy0Var = this.d;
        fy0Var.w0 = i;
        fy0Var.y(i2, z, true);
    }

    @Override // dw0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        fy0 fy0Var = this.d;
        if (isEmpty) {
            Activity activity = fy0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof kw1) {
                    ((kw1) lastFragment).a0.setFieldText("@" + bkc.p(user) + " " + str);
                    fy0Var.m(false);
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
        bm3 bm3Var = new bm3(bundle);
        bm.w1(fy0Var.f);
        d28 d28Var = new d28(this.b);
        bm3Var.E2 = new lu((Object) this, (Object) user, (Object) d28Var, str, (byte) 2);
        d28Var.show();
        d28Var.c(bm3Var);
    }

    @Override // dw0
    public final void w(boolean z) {
        fy0 fy0Var = this.d;
        iwb iwbVar = fy0Var.G;
        FrameLayout frameLayout = fy0Var.r0;
        TLRPC.User X1 = xi7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
        byte b = 1;
        if (z) {
            i37 i37Var = new i37((byte) 9, false);
            kh6.M0(2131743473, null);
            i37Var.b = new yx0(this, b);
            e41 V = new m41(frameLayout, iwbVar).V(Arrays.asList(X1), bm.V2(kh6.a0(null, null, 2131753031, bkc.r(X1))), null, i37Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        j07.s(null, null, 2131753033, new Object[]{bkc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(kh6.M0(2131753032, null), new yx0(this, (byte) 2)), true));
        e41 P = new m41(frameLayout, iwbVar).P(R.raw.error, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override // dw0
    public final void x(int i) {
        r(i);
    }

    @Override // dw0
    public final void y(boolean z) {
        wx0 wx0Var = this.d.x;
        if (wx0Var != null) {
            wx0Var.setAllowSwipes(z);
        }
    }

    @Override // dw0
    public final void z() {
        this.d.m(false);
    }

    @Override // dw0
    public final void o(int i, boolean z) {
    }
}
