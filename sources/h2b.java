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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h2b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final ewb g;
    public final ce h;
    public final ln5 i;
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
    public ik t;
    public xl5 u;

    public h2b(Context context, ewb ewbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, f2b f2bVar, int i, long j, String str, boolean z, qkc qkcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        ik ikVar = f2bVar.a;
        this.t = ikVar;
        hashMap.put(ikVar, f2bVar);
        this.g = ewbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? li7.s1(i).X1(Long.valueOf(j)) : li7.s1(i).M0(Long.valueOf(-j));
        LinearLayout j2 = gp9.j(context, 1);
        g2b g2bVar = new g2b(this, context);
        g2bVar.addView(j2, b1f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            hxb.X(textView, jwb.y6, ewbVar);
            ku2.q(14.0f, 1, 2131750230, textView, null);
            textView.setGravity(17);
            j2.addView(textView, b1f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            ln5 ln5Var = new ln5(context, ewbVar);
            this.i = ln5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(jh6.M0(2131750232, null));
            arrayList.add(jh6.M0(2131750231, null));
            ln5Var.b(arrayList, new ig1(this, (byte) 6));
            j2.addView(ln5Var, b1f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new d2b(context, tL_starGiftUnique, X1), b1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        hxb.X(textView2, jwb.j5, ewbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, b1f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            qrb qrbVar = new qrb(context, ewbVar);
            d3b.U0(qrbVar, o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            d3b.U0(qrbVar, o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            d3b.U0(qrbVar, o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                mj0.h();
                qrbVar.g(jh6.M0(2131749338, null), j10.i("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(qrbVar, b1f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        alertDialog$Builder.n(g2bVar);
        alertDialog$Builder.j("_", new xg(this, context, i, ewbVar, qkcVar));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        xl5 xl5Var;
        ik ikVar = this.t;
        du0 du0Var = this.k;
        ik ikVar2 = ik.b;
        byte b = 1;
        boolean z2 = du0Var != null && ikVar == ikVar2;
        f2b f2bVar = z2 ? null : (f2b) this.r.get(ikVar);
        TextView textView = this.j;
        textView.animate().alpha((f2bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(f2bVar != null || z2);
        this.m.setEnabled(f2bVar != null || z2);
        qf0 qf0Var = this.l;
        boolean z3 = this.k != null;
        if (qf0Var.n != z3) {
            qf0Var.n = z3;
            qf0Var.b();
        }
        qf0 qf0Var2 = this.l;
        if (qf0Var2.e != ikVar) {
            qf0Var2.e = ikVar;
            qf0Var2.b();
        }
        ln5 ln5Var = this.i;
        if (ln5Var != null) {
            ln5Var.a(ikVar == ikVar2 ? 1 : 0, z);
        }
        if (ikVar == ikVar2 && (xl5Var = this.u) != null && xl5Var.W) {
            xl5Var.f(true);
        }
        qf0 qf0Var3 = this.l;
        ik ikVar3 = ik.a;
        if (qf0Var3 != null) {
            if (ikVar == ikVar3) {
                qf0Var3.setOnClickListener(new opa(this, (byte) 8));
            } else {
                qf0Var3.setOnClickListener(new f20(b));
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
            String d = this.a.getResellAmount(ikVar2).d();
            boolean z4 = j == djc.h(i).e();
            this.m.setText(t7b.W0(jh6.a0(null, null, 2131750235, d), true));
            textView.setText(am.V2(z4 ? jh6.a0(null, null, 2131750227, d, str) : jh6.a0(null, null, 2131750223, d, str, fi3.s(j))));
            return;
        }
        if (f2bVar == null) {
            u11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(ikVar)) {
                o5b.u(i, ikVar).E(this.a, this.d, this.p, this.q, new yn9(this, ikVar, (byte) 13));
                return;
            }
            return;
        }
        ik ikVar4 = f2bVar.a;
        hk hkVar = f2bVar.c;
        boolean z5 = j == djc.h(i).e();
        if (ikVar4 == ikVar3) {
            this.m.setText(t7b.U0(jh6.H(',', "Gift2BuyDoPrice2", (int) hkVar.a())));
            textView.setText(am.V2(z5 ? jh6.K("Gift2BuyPriceSelfText", (int) hkVar.a(), ',', str) : jh6.K("Gift2BuyPriceText", (int) hkVar.a(), ',', str, fi3.s(j))));
        }
        if (ikVar4 == ikVar2) {
            this.m.setText(t7b.W0(jh6.a0(null, null, 2131750235, hkVar.d()), true));
            textView.setText(am.V2(z5 ? jh6.a0(null, null, 2131750227, hkVar.d(), str) : jh6.a0(null, null, 2131750223, hkVar.d(), str, fi3.s(j))));
        }
    }

    public final void b() {
        ce ceVar = this.h;
        ceVar.V0 = true;
        ceVar.show();
        this.m = (TextView) ceVar.d(-1);
        this.l = ceVar.X0;
        this.n = ceVar.W0;
        ln5 ln5Var = this.i;
        if (ln5Var != null && this.k == null) {
            ln5Var.setVisibility(8);
            this.t = ik.a;
        }
        if (this.n != null && this.f && this.k != null) {
            xl5 xl5Var = new xl5(this.b, 3);
            xl5Var.q(true);
            xl5Var.L = Layout.Alignment.ALIGN_NORMAL;
            xl5Var.d = 5000L;
            xl5Var.u(jh6.M0(2131750229, null));
            xl5Var.w();
            this.u = xl5Var;
            xl5Var.setPadding(am.M(7.33f), 0, am.M(7.33f), 0);
            this.n.addView(this.u, b1f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
