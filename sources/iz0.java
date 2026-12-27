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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iz0 implements kx0 {
    public boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ nz0 d;

    public iz0(nz0 nz0Var, Context context, bqd bqdVar) {
        this.d = nz0Var;
        this.b = context;
        this.c = bqdVar;
    }

    @Override // kx0
    public final ou0 A() {
        nz0 nz0Var = this.d;
        if (nz0Var.G0 == null) {
            ou0 ou0Var = new ou0(this.b);
            nz0Var.G0 = ou0Var;
            ou0Var.k = nz0Var.H.getWebView();
        }
        return nz0Var.G0;
    }

    @Override // kx0
    public final void a() {
        nz0 nz0Var = this.d;
        TLRPC.User b2 = wp7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M));
        ea7 ea7Var = new ea7((byte) 10);
        ea7Var.b = new gz0(this, (byte) 0);
        p51 V = new w51(nz0Var.u0, nz0Var.J).V(Arrays.asList(b2), an.X2(oo6.a0(null, null, 2131753042, nee.r(b2))), null, ea7Var);
        V.j = 5000;
        V.k(true);
    }

    @Override // kx0
    public final void b() {
        this.d.m(true);
    }

    @Override // kx0
    public final void c() {
        nz0 nz0Var = this.d;
        if (nz0Var.I0 != null) {
            p01 P = LaunchActivity.N1.P();
            if (P != null) {
                P.e(nz0Var.I0);
            }
            nz0Var.I0 = null;
        }
    }

    @Override // kx0
    public final void d(TLRPC.Document document) {
        nz0 nz0Var = this.d;
        new w51(nz0Var.u0, nz0Var.J).q(document, oo6.M0(2131753030, null)).k(true);
    }

    @Override // kx0
    public final void e(String str) {
        nz0 nz0Var = this.d;
        if (nz0Var.o() || nz0Var.O != 0 || this.a) {
            return;
        }
        this.a = true;
        x9d x9dVar = new x9d();
        x9dVar.bot = wp7.w1(nz0Var.L).s1(nz0Var.M);
        x9dVar.random_id = Utilities.b.nextLong();
        x9dVar.button_text = nz0Var.R;
        x9dVar.data = str;
        ConnectionsManager.getInstance(nz0Var.L).sendRequest(x9dVar, new hz0(this, (byte) 0));
    }

    @Override // kx0
    public final void f(ArrayList arrayList) {
        int size = arrayList.size();
        nz0 nz0Var = this.d;
        new w51(nz0Var.u0, nz0Var.J).Q(R.raw.forward, 36, an.X2(size == 1 ? oo6.a0(null, null, 2131752916, wp7.w1(nz0Var.L).E1(((Long) arrayList.get(0)).longValue(), false)) : oo6.G(arrayList.size(), "BotSharedToMany", new Object[0]))).k(true);
    }

    @Override // kx0
    public final String g(boolean z, boolean z2) {
        nz0 nz0Var = this.d;
        boolean z3 = nz0Var.i0;
        if (z3 != z) {
            nz0Var.C(z, true, z2);
            return null;
        }
        if (z3) {
            return "ALREADY_FULLSCREEN";
        }
        return null;
    }

    @Override // kx0
    public final boolean h() {
        nz0 nz0Var = this.d;
        if (nz0Var.o()) {
            return false;
        }
        return c57.e0(nz0Var.L).m(nz0Var.M) || wp7.w1(nz0Var.L).Y3.contains(Long.valueOf(nz0Var.M));
    }

    @Override // kx0
    public final void i(boolean z) {
        nz0 nz0Var = this.d;
        ImageView backButton = nz0Var.b0.getBackButton();
        nz0Var.B0 = z;
        an.Q3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        ss0 ss0Var = nz0Var.r0;
        if (ss0Var != null) {
            ss0Var.O = z;
            ss0Var.invalidate();
        }
    }

    @Override // kx0
    public final void j() {
        z();
    }

    @Override // kx0
    public final void k(boolean z) {
        this.d.w0 = z;
    }

    @Override // kx0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        nz0 nz0Var = this.d;
        jz0 jz0Var = nz0Var.q0;
        sr0 sr0Var = new sr0();
        sr0Var.a = z;
        sr0Var.b = z2;
        sr0Var.c = z3;
        sr0Var.d = z4;
        sr0Var.e = str;
        sr0Var.f = j;
        sr0Var.g = i;
        sr0Var.h = i2;
        sr0Var.i = str2;
        int totalHeight = jz0Var.getTotalHeight();
        jz0Var.e.d = sr0Var;
        tr0.b(jz0Var.f[1].l, sr0Var, true);
        jz0Var.invalidate();
        if (totalHeight != jz0Var.getTotalHeight() && jz0Var.r != null) {
            int totalHeight2 = jz0Var.getTotalHeight();
            Runnable runnable = jz0Var.r;
            if (totalHeight < totalHeight2) {
                an.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (nz0Var.i0) {
            nz0Var.I();
            nz0Var.L();
        }
    }

    @Override // kx0
    public final void m(int i) {
        this.d.A(i, true);
    }

    @Override // kx0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        nz0 nz0Var = this.d;
        ez0 ez0Var = nz0Var.x;
        mz0 mz0Var = nz0Var.f;
        e lastFragment = ((LaunchActivity) nz0Var.p0).O().getLastFragment();
        p pVar = null;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            an.x1(mz0Var);
            df dfVar = new df(3, null, nz0Var.getContext());
            dfVar.r(150L);
            tfb.v(nz0Var.L, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(dfVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            wp7.w1(nz0Var.L).q4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, lastFragment);
        } else if (tLObject instanceof vmc) {
            pVar = new p((vmc) tLObject);
        }
        if (pVar != null) {
            ez0Var.d(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()));
            an.x1(mz0Var);
            z98 z98Var = new z98(this.b);
            z98Var.show();
            pVar.d1 = new dg((Object) this, (Object) z98Var, (Object) str, (byte) 7);
            pVar.c1 = this.c;
            z98Var.c(pVar);
        }
    }

    @Override // kx0
    public final void p(boolean z) {
        this.d.t(z);
    }

    @Override // kx0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        nz0 nz0Var = this.d;
        jz0 jz0Var = nz0Var.q0;
        sr0 sr0Var = new sr0();
        sr0Var.a = z;
        sr0Var.b = z2;
        sr0Var.c = z3;
        sr0Var.d = z4;
        sr0Var.e = str;
        sr0Var.f = j;
        sr0Var.g = i;
        sr0Var.h = i2;
        sr0Var.i = null;
        int totalHeight = jz0Var.getTotalHeight();
        jz0Var.e.c = sr0Var;
        rr0[] rr0VarArr = jz0Var.f;
        rr0VarArr[0].l.a();
        if (sr0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) sr0Var.e);
            spannableStringBuilder.setSpan(new ao(sr0Var.f, 1.4f, rr0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            rr0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            rr0VarArr[0].l.t(sr0Var.e, true, true);
        }
        jz0Var.invalidate();
        if (totalHeight != jz0Var.getTotalHeight() && jz0Var.r != null) {
            int totalHeight2 = jz0Var.getTotalHeight();
            Runnable runnable = jz0Var.r;
            if (totalHeight < totalHeight2) {
                an.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (nz0Var.i0) {
            nz0Var.I();
            nz0Var.L();
        }
    }

    @Override // kx0
    public final void r(int i) {
        this.d.D(i, true);
    }

    @Override // kx0
    public final void s() {
        ez0 ez0Var = this.d.x;
        if (ez0Var.c) {
            return;
        }
        ez0Var.d(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()));
    }

    @Override // kx0
    public final void t(boolean z) {
        this.d.g0 = z;
    }

    @Override // kx0
    public final void u(int i, int i2, boolean z) {
        nz0 nz0Var = this.d;
        nz0Var.z0 = i;
        nz0Var.y(i2, z, true);
    }

    @Override // kx0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        nz0 nz0Var = this.d;
        if (isEmpty) {
            Activity activity = nz0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof qx1) {
                    ((qx1) lastFragment).e0.setFieldText("@" + nee.p(user) + " " + str);
                    nz0Var.m(false);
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
        yp3 yp3Var = new yp3(bundle);
        an.x1(nz0Var.f);
        z98 z98Var = new z98(this.b);
        yp3Var.H2 = new mv((Object) this, (Object) user, (Object) z98Var, str, (byte) 2);
        z98Var.show();
        z98Var.c(yp3Var);
    }

    @Override // kx0
    public final void w(boolean z) {
        nz0 nz0Var = this.d;
        bqd bqdVar = nz0Var.J;
        FrameLayout frameLayout = nz0Var.u0;
        TLRPC.User b2 = wp7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M));
        byte b = 1;
        if (z) {
            ea7 ea7Var = new ea7((byte) 10);
            oo6.M0(2131743334, null);
            ea7Var.b = new gz0(this, b);
            p51 V = new w51(frameLayout, bqdVar).V(Arrays.asList(b2), an.X2(oo6.a0(null, null, 2131753000, nee.r(b2))), null, ea7Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        cz6.u(null, null, 2131753002, new Object[]{nee.r(b2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) an.I2(an.m2(oo6.M0(2131753001, null), new gz0(this, (byte) 2)), true));
        p51 P = new w51(frameLayout, bqdVar).P(R.raw.error, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override // kx0
    public final void x(int i) {
        r(i);
    }

    @Override // kx0
    public final void y(boolean z) {
        ez0 ez0Var = this.d.x;
        if (ez0Var != null) {
            ez0Var.setAllowSwipes(z);
        }
    }

    @Override // kx0
    public final void z() {
        this.d.m(false);
    }

    @Override // kx0
    public final void o(int i, boolean z) {
    }
}
