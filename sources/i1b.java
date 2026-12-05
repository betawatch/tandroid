// default package

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i1b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final hvb g;
    public final qd h;
    public final cm5 i;
    public final TextView j;
    public tt0 k;
    public gf0 l;
    public TextView m;
    public FrameLayout n;
    public k11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public xj t;
    public ok5 u;

    public i1b(Context context, hvb hvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, g1b g1bVar, int i, long j, String str, boolean z, yjc yjcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        xj xjVar = g1bVar.a;
        this.t = xjVar;
        hashMap.put(xjVar, g1bVar);
        this.g = hvbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? kh7.s1(i).X1(Long.valueOf(j)) : kh7.s1(i).M0(Long.valueOf(-j));
        LinearLayout i2 = io9.i(context, 1);
        h1b h1bVar = new h1b(this, context);
        h1bVar.addView(i2, j0f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            jwb.X(textView, lvb.y6, hvbVar);
            zt2.q(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            i2.addView(textView, j0f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            cm5 cm5Var = new cm5(context, hvbVar);
            this.i = cm5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ag6.M0(2131750230, null));
            arrayList.add(ag6.M0(2131750229, null));
            cm5Var.b(arrayList, new ag1(this, (byte) 6));
            i2.addView(cm5Var, j0f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        i2.addView(new e1b(context, tL_starGiftUnique, X1), j0f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        jwb.X(textView2, lvb.j5, hvbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, j0f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            rqb rqbVar = new rqb(context, hvbVar);
            d2b.U0(rqbVar, o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            d2b.U0(rqbVar, o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            d2b.U0(rqbVar, o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                bj0.h();
                rqbVar.g(ag6.M0(2131749354, null), a10.i("~", bj0.f(tL_starGiftUnique.value_currency, bj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(rqbVar, j0f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        alertDialog$Builder.n(h1bVar);
        alertDialog$Builder.j("_", new mg(this, context, i, hvbVar, yjcVar));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        ok5 ok5Var;
        xj xjVar = this.t;
        tt0 tt0Var = this.k;
        xj xjVar2 = xj.b;
        byte b = 1;
        boolean z2 = tt0Var != null && xjVar == xjVar2;
        g1b g1bVar = z2 ? null : (g1b) this.r.get(xjVar);
        TextView textView = this.j;
        textView.animate().alpha((g1bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(g1bVar != null || z2);
        this.m.setEnabled(g1bVar != null || z2);
        gf0 gf0Var = this.l;
        boolean z3 = this.k != null;
        if (gf0Var.n != z3) {
            gf0Var.n = z3;
            gf0Var.b();
        }
        gf0 gf0Var2 = this.l;
        if (gf0Var2.e != xjVar) {
            gf0Var2.e = xjVar;
            gf0Var2.b();
        }
        cm5 cm5Var = this.i;
        if (cm5Var != null) {
            cm5Var.a(xjVar == xjVar2 ? 1 : 0, z);
        }
        if (xjVar == xjVar2 && (ok5Var = this.u) != null && ok5Var.W) {
            ok5Var.f(true);
        }
        gf0 gf0Var3 = this.l;
        byte b2 = 3;
        xj xjVar3 = xj.a;
        if (gf0Var3 != null) {
            if (xjVar == xjVar3) {
                gf0Var3.setOnClickListener(new dya(this, b2));
            } else {
                gf0Var3.setOnClickListener(new w10(b));
            }
        }
        k11 k11Var = this.o;
        if (k11Var != null) {
            k11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(xjVar2).d();
            boolean z4 = j == nic.h(i).e();
            this.m.setText(t6b.V0(ag6.a0(null, null, 2131750233, d), true));
            textView.setText(pl.U2(z4 ? ag6.a0(null, null, 2131750225, d, str) : ag6.a0(null, null, 2131750221, d, str, uh3.s(j))));
            return;
        }
        if (g1bVar == null) {
            k11 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(xjVar)) {
                o4b.u(i, xjVar).E(this.a, this.d, this.p, this.q, new xx9(this, xjVar, (byte) 12));
                return;
            }
            return;
        }
        xj xjVar4 = g1bVar.a;
        wj wjVar = g1bVar.c;
        boolean z5 = j == nic.h(i).e();
        if (xjVar4 == xjVar3) {
            this.m.setText(t6b.T0(ag6.H(',', "Gift2BuyDoPrice2", (int) wjVar.a())));
            textView.setText(pl.U2(z5 ? ag6.K("Gift2BuyPriceSelfText", (int) wjVar.a(), ',', str) : ag6.K("Gift2BuyPriceText", (int) wjVar.a(), ',', str, uh3.s(j))));
        }
        if (xjVar4 == xjVar2) {
            this.m.setText(t6b.V0(ag6.a0(null, null, 2131750233, wjVar.d()), true));
            textView.setText(pl.U2(z5 ? ag6.a0(null, null, 2131750225, wjVar.d(), str) : ag6.a0(null, null, 2131750221, wjVar.d(), str, uh3.s(j))));
        }
    }

    public final void b() {
        qd qdVar = this.h;
        qdVar.Y0 = true;
        qdVar.show();
        this.m = (TextView) qdVar.c(-1);
        this.l = qdVar.a1;
        this.n = qdVar.Z0;
        cm5 cm5Var = this.i;
        if (cm5Var != null && this.k == null) {
            cm5Var.setVisibility(8);
            this.t = xj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ok5 ok5Var = new ok5(this.b, 3);
            ok5Var.q(true);
            ok5Var.L = Layout.Alignment.ALIGN_NORMAL;
            ok5Var.d = 5000L;
            ok5Var.u(ag6.M0(2131750227, null));
            ok5Var.w();
            this.u = ok5Var;
            ok5Var.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
            this.n.addView(this.u, j0f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
