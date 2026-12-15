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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t3b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final rxb g;
    public final de h;
    public final go5 i;
    public final TextView j;
    public du0 k;
    public rf0 l;
    public TextView m;
    public FrameLayout n;
    public u11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public jk t;
    public sm5 u;

    public t3b(Context context, rxb rxbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, r3b r3bVar, int i, long j, String str, boolean z, jmc jmcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        jk jkVar = r3bVar.a;
        this.t = jkVar;
        hashMap.put(jkVar, r3bVar);
        this.g = rxbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? ij7.s1(i).X1(Long.valueOf(j)) : ij7.s1(i).M0(Long.valueOf(-j));
        LinearLayout i2 = ms9.i(context, 1);
        s3b s3bVar = new s3b(this, context);
        s3bVar.addView(i2, x2f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            xyb.X(textView, vxb.s6, rxbVar);
            zu2.p(14.0f, 1, 2131750226, textView, null);
            textView.setGravity(17);
            i2.addView(textView, x2f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            go5 go5Var = new go5(context, rxbVar);
            this.i = go5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(fi6.M0(2131750228, null));
            arrayList.add(fi6.M0(2131750227, null));
            go5Var.b(arrayList, new mg1(this, (byte) 6));
            i2.addView(go5Var, x2f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        i2.addView(new p3b(context, tL_starGiftUnique, X1), x2f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        xyb.X(textView2, vxb.d5, rxbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, x2f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            ctb ctbVar = new ctb(context, rxbVar);
            p4b.U0(ctbVar, a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            p4b.U0(ctbVar, a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            p4b.U0(ctbVar, a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                mj0.h();
                ctbVar.g(fi6.M0(2131749329, null), o40.j("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(ctbVar, x2f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        alertDialog$Builder.n(s3bVar);
        alertDialog$Builder.j("_", new yg(this, context, i, rxbVar, jmcVar));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        sm5 sm5Var;
        jk jkVar = this.t;
        du0 du0Var = this.k;
        jk jkVar2 = jk.b;
        byte b = 1;
        boolean z2 = du0Var != null && jkVar == jkVar2;
        r3b r3bVar = z2 ? null : (r3b) this.r.get(jkVar);
        TextView textView = this.j;
        textView.animate().alpha((r3bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(r3bVar != null || z2);
        this.m.setEnabled(r3bVar != null || z2);
        rf0 rf0Var = this.l;
        boolean z3 = this.k != null;
        if (rf0Var.n != z3) {
            rf0Var.n = z3;
            rf0Var.b();
        }
        rf0 rf0Var2 = this.l;
        if (rf0Var2.e != jkVar) {
            rf0Var2.e = jkVar;
            rf0Var2.b();
        }
        go5 go5Var = this.i;
        if (go5Var != null) {
            go5Var.a(jkVar == jkVar2 ? 1 : 0, z);
        }
        if (jkVar == jkVar2 && (sm5Var = this.u) != null && sm5Var.W) {
            sm5Var.f(true);
        }
        rf0 rf0Var3 = this.l;
        jk jkVar3 = jk.a;
        if (rf0Var3 != null) {
            if (jkVar == jkVar3) {
                rf0Var3.setOnClickListener(new jra(this, (byte) 7));
            } else {
                rf0Var3.setOnClickListener(new f20(b));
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
            boolean z4 = j == wkc.h(i).e();
            this.m.setText(g9b.W0(fi6.a0(null, null, 2131750231, d), true));
            textView.setText(bm.V2(z4 ? fi6.a0(null, null, 2131750223, d, str) : fi6.a0(null, null, 2131750219, d, str, ri3.s(j))));
            return;
        }
        if (r3bVar == null) {
            u11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(jkVar)) {
                a7b.u(i, jkVar).E(this.a, this.d, this.p, this.q, new qo9(this, jkVar, (byte) 15));
                return;
            }
            return;
        }
        jk jkVar4 = r3bVar.a;
        ik ikVar = r3bVar.c;
        boolean z5 = j == wkc.h(i).e();
        if (jkVar4 == jkVar3) {
            this.m.setText(g9b.U0(fi6.H(',', "Gift2BuyDoPrice2", (int) ikVar.a())));
            textView.setText(bm.V2(z5 ? fi6.K("Gift2BuyPriceSelfText", (int) ikVar.a(), ',', str) : fi6.K("Gift2BuyPriceText", (int) ikVar.a(), ',', str, ri3.s(j))));
        }
        if (jkVar4 == jkVar2) {
            this.m.setText(g9b.W0(fi6.a0(null, null, 2131750231, ikVar.d()), true));
            textView.setText(bm.V2(z5 ? fi6.a0(null, null, 2131750223, ikVar.d(), str) : fi6.a0(null, null, 2131750219, ikVar.d(), str, ri3.s(j))));
        }
    }

    public final void b() {
        de deVar = this.h;
        deVar.V0 = true;
        deVar.show();
        this.m = (TextView) deVar.d(-1);
        this.l = deVar.X0;
        this.n = deVar.W0;
        go5 go5Var = this.i;
        if (go5Var != null && this.k == null) {
            go5Var.setVisibility(8);
            this.t = jk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            sm5 sm5Var = new sm5(this.b, 3);
            sm5Var.q(true);
            sm5Var.L = Layout.Alignment.ALIGN_NORMAL;
            sm5Var.d = 5000L;
            sm5Var.u(fi6.M0(2131750225, null));
            sm5Var.w();
            this.u = sm5Var;
            sm5Var.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
            this.n.addView(this.u, x2f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
