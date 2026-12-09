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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m2b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final iwb g;
    public final de h;
    public final mn5 i;
    public final TextView j;
    public du0 k;
    public qf0 l;
    public TextView m;
    public FrameLayout n;
    public u11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public jk t;
    public yl5 u;

    public m2b(Context context, iwb iwbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, k2b k2bVar, int i, long j, String str, boolean z, zkc zkcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        jk jkVar = k2bVar.a;
        this.t = jkVar;
        hashMap.put(jkVar, k2bVar);
        this.g = iwbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? xi7.s1(i).X1(Long.valueOf(j)) : xi7.s1(i).M0(Long.valueOf(-j));
        LinearLayout j2 = op9.j(context, 1);
        l2b l2bVar = new l2b(this, context);
        l2bVar.addView(j2, k1f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            lxb.X(textView, nwb.y6, iwbVar);
            lu2.q(14.0f, 1, 2131750229, textView, null);
            textView.setGravity(17);
            j2.addView(textView, k1f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            mn5 mn5Var = new mn5(context, iwbVar);
            this.i = mn5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(kh6.M0(2131750231, null));
            arrayList.add(kh6.M0(2131750230, null));
            mn5Var.b(arrayList, new kg1(this, (byte) 6));
            j2.addView(mn5Var, k1f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new i2b(context, tL_starGiftUnique, X1), k1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        lxb.X(textView2, nwb.j5, iwbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, k1f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            urb urbVar = new urb(context, iwbVar);
            h3b.U0(urbVar, s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            h3b.U0(urbVar, s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            h3b.U0(urbVar, s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                lj0.h();
                urbVar.g(kh6.M0(2131749346, null), k10.i("~", lj0.f(tL_starGiftUnique.value_currency, lj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(urbVar, k1f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        alertDialog$Builder.n(l2bVar);
        alertDialog$Builder.j("_", new yg(this, context, i, iwbVar, zkcVar));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        yl5 yl5Var;
        jk jkVar = this.t;
        du0 du0Var = this.k;
        jk jkVar2 = jk.b;
        byte b = 1;
        boolean z2 = du0Var != null && jkVar == jkVar2;
        k2b k2bVar = z2 ? null : (k2b) this.r.get(jkVar);
        TextView textView = this.j;
        textView.animate().alpha((k2bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(k2bVar != null || z2);
        this.m.setEnabled(k2bVar != null || z2);
        qf0 qf0Var = this.l;
        boolean z3 = this.k != null;
        if (qf0Var.n != z3) {
            qf0Var.n = z3;
            qf0Var.b();
        }
        qf0 qf0Var2 = this.l;
        if (qf0Var2.e != jkVar) {
            qf0Var2.e = jkVar;
            qf0Var2.b();
        }
        mn5 mn5Var = this.i;
        if (mn5Var != null) {
            mn5Var.a(jkVar == jkVar2 ? 1 : 0, z);
        }
        if (jkVar == jkVar2 && (yl5Var = this.u) != null && yl5Var.W) {
            yl5Var.f(true);
        }
        qf0 qf0Var3 = this.l;
        jk jkVar3 = jk.a;
        if (qf0Var3 != null) {
            if (jkVar == jkVar3) {
                qf0Var3.setOnClickListener(new lra(this, (byte) 6));
            } else {
                qf0Var3.setOnClickListener(new g20(b));
            }
        }
        u11 u11Var = this.o;
        if (u11Var != null) {
            u11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(jkVar2).d();
            boolean z4 = j == njc.h(i).e();
            this.m.setText(y7b.V0(kh6.a0(null, null, 2131750234, d), true));
            textView.setText(bm.V2(z4 ? kh6.a0(null, null, 2131750226, d, str) : kh6.a0(null, null, 2131750222, d, str, gi3.s(j))));
            return;
        }
        if (k2bVar == null) {
            u11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(jkVar)) {
                s5b.u(i, jkVar).E(this.a, this.d, this.p, this.q, new jp9(this, jkVar, (byte) 13));
                return;
            }
            return;
        }
        jk jkVar4 = k2bVar.a;
        ik ikVar = k2bVar.c;
        boolean z5 = j == njc.h(i).e();
        if (jkVar4 == jkVar3) {
            this.m.setText(y7b.T0(kh6.H(',', "Gift2BuyDoPrice2", (int) ikVar.a())));
            textView.setText(bm.V2(z5 ? kh6.K("Gift2BuyPriceSelfText", (int) ikVar.a(), ',', str) : kh6.K("Gift2BuyPriceText", (int) ikVar.a(), ',', str, gi3.s(j))));
        }
        if (jkVar4 == jkVar2) {
            this.m.setText(y7b.V0(kh6.a0(null, null, 2131750234, ikVar.d()), true));
            textView.setText(bm.V2(z5 ? kh6.a0(null, null, 2131750226, ikVar.d(), str) : kh6.a0(null, null, 2131750222, ikVar.d(), str, gi3.s(j))));
        }
    }

    public final void b() {
        de deVar = this.h;
        deVar.V0 = true;
        deVar.show();
        this.m = (TextView) deVar.d(-1);
        this.l = deVar.X0;
        this.n = deVar.W0;
        mn5 mn5Var = this.i;
        if (mn5Var != null && this.k == null) {
            mn5Var.setVisibility(8);
            this.t = jk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            yl5 yl5Var = new yl5(this.b, 3);
            yl5Var.q(true);
            yl5Var.L = Layout.Alignment.ALIGN_NORMAL;
            yl5Var.d = 5000L;
            yl5Var.u(kh6.M0(2131750228, null));
            yl5Var.w();
            this.u = yl5Var;
            yl5Var.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
            this.n.addView(this.u, k1f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
