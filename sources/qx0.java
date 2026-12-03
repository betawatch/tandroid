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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qx0 implements tv0 {
    public boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ vx0 d;

    public qx0(vx0 vx0Var, Context context, stb stbVar) {
        this.d = vx0Var;
        this.b = context;
        this.c = stbVar;
    }

    @Override // tv0
    public final vs0 A() {
        vx0 vx0Var = this.d;
        if (vx0Var.D0 == null) {
            vs0 vs0Var = new vs0(this.b);
            vx0Var.D0 = vs0Var;
            vs0Var.k = vx0Var.E.getWebView();
        }
        return vx0Var.D0;
    }

    @Override // tv0
    public final void a() {
        vx0 vx0Var = this.d;
        TLRPC.User X1 = ah7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J));
        o17 o17Var = new o17((byte) 10, false);
        o17Var.b = new ox0(this, (byte) 0);
        u31 V = new c41(vx0Var.r0, vx0Var.G).V(Arrays.asList(X1), pl.U2(qf6.a0(null, null, 2131753072, mhc.r(X1))), null, o17Var);
        V.j = 5000;
        V.k(true);
    }

    @Override // tv0
    public final void b() {
        this.d.m(true);
    }

    @Override // tv0
    public final void c() {
        vx0 vx0Var = this.d;
        if (vx0Var.F0 != null) {
            xy0 O = LaunchActivity.H1.O();
            if (O != null) {
                O.e(vx0Var.F0);
            }
            vx0Var.F0 = null;
        }
    }

    @Override // tv0
    public final void d(TLRPC.Document document) {
        vx0 vx0Var = this.d;
        new c41(vx0Var.r0, vx0Var.G).q(document, qf6.M0(2131753060, null)).k(true);
    }

    @Override // tv0
    public final void e(String str) {
        vx0 vx0Var = this.d;
        if (vx0Var.o() || vx0Var.L != 0 || this.a) {
            return;
        }
        this.a = true;
        TLRPC.TL_messages_sendWebViewData tL_messages_sendWebViewData = new TLRPC.TL_messages_sendWebViewData();
        tL_messages_sendWebViewData.bot = ah7.s1(vx0Var.I).o1(vx0Var.J);
        tL_messages_sendWebViewData.random_id = Utilities.b.nextLong();
        tL_messages_sendWebViewData.button_text = vx0Var.O;
        tL_messages_sendWebViewData.data = str;
        ConnectionsManager.getInstance(vx0Var.I).sendRequest(tL_messages_sendWebViewData, new px0(this, (byte) 0));
    }

    @Override // tv0
    public final void f(ArrayList arrayList) {
        int size = arrayList.size();
        vx0 vx0Var = this.d;
        new c41(vx0Var.r0, vx0Var.G).Q(R.raw.forward, 36, pl.U2(size == 1 ? qf6.a0(null, null, 2131752946, ah7.s1(vx0Var.I).A1(((Long) arrayList.get(0)).longValue(), false)) : qf6.G(arrayList.size(), "BotSharedToMany", new Object[0]))).k(true);
    }

    @Override // tv0
    public final String g(boolean z, boolean z2) {
        vx0 vx0Var = this.d;
        boolean z3 = vx0Var.f0;
        if (z3 != z) {
            vx0Var.C(z, true, z2);
            return null;
        }
        if (z3) {
            return "ALREADY_FULLSCREEN";
        }
        return null;
    }

    @Override // tv0
    public final boolean h() {
        vx0 vx0Var = this.d;
        if (vx0Var.o()) {
            return false;
        }
        return iw6.d0(vx0Var.I).l(vx0Var.J) || ah7.s1(vx0Var.I).V3.contains(Long.valueOf(vx0Var.J));
    }

    @Override // tv0
    public final void i(boolean z) {
        vx0 vx0Var = this.d;
        ImageView backButton = vx0Var.Y.getBackButton();
        vx0Var.y0 = z;
        pl.N3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        wq0 wq0Var = vx0Var.o0;
        if (wq0Var != null) {
            wq0Var.L = z;
            wq0Var.invalidate();
        }
    }

    @Override // tv0
    public final void j() {
        z();
    }

    @Override // tv0
    public final void k(boolean z) {
        this.d.t0 = z;
    }

    @Override // tv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        vx0 vx0Var = this.d;
        rx0 rx0Var = vx0Var.n0;
        wp0 wp0Var = new wp0();
        wp0Var.a = z;
        wp0Var.b = z2;
        wp0Var.c = z3;
        wp0Var.d = z4;
        wp0Var.e = str;
        wp0Var.f = j;
        wp0Var.g = i;
        wp0Var.h = i2;
        wp0Var.i = str2;
        int totalHeight = rx0Var.getTotalHeight();
        rx0Var.e.d = wp0Var;
        xp0.b(rx0Var.f[1].l, wp0Var, true);
        rx0Var.invalidate();
        if (totalHeight != rx0Var.getTotalHeight() && rx0Var.r != null) {
            int totalHeight2 = rx0Var.getTotalHeight();
            Runnable runnable = rx0Var.r;
            if (totalHeight < totalHeight2) {
                pl.f3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (vx0Var.f0) {
            vx0Var.I();
            vx0Var.L();
        }
    }

    @Override // tv0
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override // tv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        vx0 vx0Var = this.d;
        mx0 mx0Var = vx0Var.x;
        ux0 ux0Var = vx0Var.f;
        e lastFragment = ((LaunchActivity) vx0Var.m0).N().getLastFragment();
        byte b = 7;
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            pl.v1(ux0Var);
            qd qdVar = new qd(3, null, vx0Var.getContext());
            qdVar.q(150L);
            c3b.v(vx0Var.I, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new cd(qdVar, (byte) 3), new y0(this, str, (byte) 7));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ah7.s1(vx0Var.I).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            mx0Var.d(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()));
            pl.v1(ux0Var);
            jz7 jz7Var = new jz7(this.b);
            jz7Var.show();
            pVar.a1 = new qe(this, jz7Var, str, b);
            pVar.Z0 = this.c;
            jz7Var.c(pVar);
        }
    }

    @Override // tv0
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override // tv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        vx0 vx0Var = this.d;
        rx0 rx0Var = vx0Var.n0;
        wp0 wp0Var = new wp0();
        wp0Var.a = z;
        wp0Var.b = z2;
        wp0Var.c = z3;
        wp0Var.d = z4;
        wp0Var.e = str;
        wp0Var.f = j;
        wp0Var.g = i;
        wp0Var.h = i2;
        wp0Var.i = null;
        int totalHeight = rx0Var.getTotalHeight();
        rx0Var.e.c = wp0Var;
        vp0[] vp0VarArr = rx0Var.f;
        vp0VarArr[0].l.a();
        if (wp0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) wp0Var.e);
            spannableStringBuilder.setSpan(new pm(wp0Var.f, 1.4f, vp0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            vp0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            vp0VarArr[0].l.t(wp0Var.e, true, true);
        }
        rx0Var.invalidate();
        if (totalHeight != rx0Var.getTotalHeight() && rx0Var.r != null) {
            int totalHeight2 = rx0Var.getTotalHeight();
            Runnable runnable = rx0Var.r;
            if (totalHeight < totalHeight2) {
                pl.f3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (vx0Var.f0) {
            vx0Var.I();
            vx0Var.L();
        }
    }

    @Override // tv0
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override // tv0
    public final void s() {
        mx0 mx0Var = this.d.x;
        if (mx0Var.c) {
            return;
        }
        mx0Var.d(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()));
    }

    @Override // tv0
    public final void t(boolean z) {
        this.d.d0 = z;
    }

    @Override // tv0
    public final void u(int i, int i2, boolean z) {
        vx0 vx0Var = this.d;
        vx0Var.w0 = i;
        vx0Var.y(i2, z, true);
    }

    @Override // tv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        vx0 vx0Var = this.d;
        if (isEmpty) {
            Activity activity = vx0Var.m0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).N().getLastFragment();
                if (lastFragment instanceof cw1) {
                    ((cw1) lastFragment).a0.setFieldText("@" + mhc.p(user) + " " + str);
                    vx0Var.m(false);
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
        sl3 sl3Var = new sl3(bundle);
        pl.v1(vx0Var.f);
        jz7 jz7Var = new jz7(this.b);
        sl3Var.E2 = new bu((Object) this, (Object) user, (Object) jz7Var, str, (byte) 2);
        jz7Var.show();
        jz7Var.c(sl3Var);
    }

    @Override // tv0
    public final void w(boolean z) {
        vx0 vx0Var = this.d;
        stb stbVar = vx0Var.G;
        FrameLayout frameLayout = vx0Var.r0;
        TLRPC.User X1 = ah7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J));
        byte b = 1;
        if (z) {
            o17 o17Var = new o17((byte) 10, false);
            qf6.M0(2131743524, null);
            o17Var.b = new ox0(this, b);
            u31 V = new c41(frameLayout, stbVar).V(Arrays.asList(X1), pl.U2(qf6.a0(null, null, 2131753030, mhc.r(X1))), null, o17Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        x07.s(null, null, 2131753032, new Object[]{mhc.r(X1)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) pl.F2(pl.k2(qf6.M0(2131753031, null), new ox0(this, (byte) 2)), true));
        u31 P = new c41(frameLayout, stbVar).P(R.raw.error, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override // tv0
    public final void x(int i) {
        r(i);
    }

    @Override // tv0
    public final void y(boolean z) {
        mx0 mx0Var = this.d.x;
        if (mx0Var != null) {
            mx0Var.setAllowSwipes(z);
        }
    }

    @Override // tv0
    public final void z() {
        this.d.m(false);
    }

    @Override // tv0
    public final void o(int i, boolean z) {
    }
}
