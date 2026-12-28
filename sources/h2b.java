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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h2b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final wie g;
    public final ze h;
    public final mo5 i;
    public final TextView j;
    public mu0 k;
    public hg0 l;
    public TextView m;
    public FrameLayout n;
    public d21 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public vk t;
    public ym5 u;

    public h2b(Context context, wie wieVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, f2b f2bVar, int i, long j, String str, boolean z, w7f w7fVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        vk vkVar = f2bVar.a;
        this.t = vkVar;
        hashMap.put(vkVar, f2bVar);
        this.g = wieVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject b2 = j >= 0 ? gj7.w1(i).b2(Long.valueOf(j)) : gj7.w1(i).O0(Long.valueOf(-j));
        LinearLayout j2 = g59.j(context, 1);
        g2b g2bVar = new g2b(this, context);
        g2bVar.addView(j2, nqh.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            cke.X(textView, aje.s6, wieVar);
            du2.q(14.0f, 1, 2131750155, textView, null);
            textView.setGravity(17);
            j2.addView(textView, nqh.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            mo5 mo5Var = new mo5(context, wieVar);
            this.i = mo5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ki6.M0(2131750157, null));
            arrayList.add(ki6.M0(2131750156, null));
            mo5Var.b(arrayList, new qg1(this, (byte) 6));
            j2.addView(mo5Var, nqh.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new d2b(context, tL_starGiftUnique, b2), nqh.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        cke.X(textView2, aje.d5, wieVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, nqh.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            nee neeVar = new nee(context, wieVar);
            c3b.X0(neeVar, o5b.i(tL_starGiftUnique.attributes, tpc.class));
            c3b.X0(neeVar, o5b.i(tL_starGiftUnique.attributes, rpc.class));
            c3b.X0(neeVar, o5b.i(tL_starGiftUnique.attributes, xpc.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                ck0.h();
                neeVar.g(ki6.M0(2131749251, null), h50.i("~", ck0.f(tL_starGiftUnique.value_currency, ck0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(neeVar, nqh.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        alertDialog$Builder.n(g2bVar);
        alertDialog$Builder.j("_", new wh(this, context, i, wieVar, w7fVar));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        ym5 ym5Var;
        vk vkVar = this.t;
        mu0 mu0Var = this.k;
        vk vkVar2 = vk.b;
        byte b = 1;
        boolean z2 = mu0Var != null && vkVar == vkVar2;
        f2b f2bVar = z2 ? null : (f2b) this.r.get(vkVar);
        TextView textView = this.j;
        textView.animate().alpha((f2bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(f2bVar != null || z2);
        this.m.setEnabled(f2bVar != null || z2);
        hg0 hg0Var = this.l;
        boolean z3 = this.k != null;
        if (hg0Var.n != z3) {
            hg0Var.n = z3;
            hg0Var.b();
        }
        hg0 hg0Var2 = this.l;
        if (hg0Var2.e != vkVar) {
            hg0Var2.e = vkVar;
            hg0Var2.b();
        }
        mo5 mo5Var = this.i;
        if (mo5Var != null) {
            mo5Var.a(vkVar == vkVar2 ? 1 : 0, z);
        }
        if (vkVar == vkVar2 && (ym5Var = this.u) != null && ym5Var.c0) {
            ym5Var.f(true);
        }
        hg0 hg0Var3 = this.l;
        vk vkVar3 = vk.a;
        if (hg0Var3 != null) {
            if (vkVar == vkVar3) {
                hg0Var3.setOnClickListener(new dja(this, (byte) 11));
            } else {
                hg0Var3.setOnClickListener(new z20(b));
            }
        }
        d21 d21Var = this.o;
        if (d21Var != null) {
            d21Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(vkVar2).d();
            boolean z4 = j == b6f.h(i).e();
            this.m.setText(s7b.d1(ki6.a0(null, null, 2131750160, d), true));
            textView.setText(nm.X2(z4 ? ki6.a0(null, null, 2131750152, d, str) : ki6.a0(null, null, 2131750148, d, str, fj3.s(j))));
            return;
        }
        if (f2bVar == null) {
            d21 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(vkVar)) {
                o5b.u(i, vkVar).E(this.a, this.d, this.p, this.q, new jl9(this, vkVar, (byte) 20));
                return;
            }
            return;
        }
        vk vkVar4 = f2bVar.a;
        uk ukVar = f2bVar.c;
        boolean z5 = j == b6f.h(i).e();
        if (vkVar4 == vkVar3) {
            this.m.setText(s7b.b1(ki6.H(',', "Gift2BuyDoPrice2", (int) ukVar.a())));
            textView.setText(nm.X2(z5 ? ki6.K("Gift2BuyPriceSelfText", (int) ukVar.a(), ',', str) : ki6.K("Gift2BuyPriceText", (int) ukVar.a(), ',', str, fj3.s(j))));
        }
        if (vkVar4 == vkVar2) {
            this.m.setText(s7b.d1(ki6.a0(null, null, 2131750160, ukVar.d()), true));
            textView.setText(nm.X2(z5 ? ki6.a0(null, null, 2131750152, ukVar.d(), str) : ki6.a0(null, null, 2131750148, ukVar.d(), str, fj3.s(j))));
        }
    }

    public final void b() {
        ze zeVar = this.h;
        zeVar.Y0 = true;
        zeVar.show();
        this.m = (TextView) zeVar.d(-1);
        this.l = zeVar.a1;
        this.n = zeVar.Z0;
        mo5 mo5Var = this.i;
        if (mo5Var != null && this.k == null) {
            mo5Var.setVisibility(8);
            this.t = vk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ym5 ym5Var = new ym5(this.b, 3);
            ym5Var.r(true);
            ym5Var.O = Layout.Alignment.ALIGN_NORMAL;
            ym5Var.d = 5000L;
            ym5Var.v(ki6.M0(2131750154, null));
            ym5Var.y();
            this.u = ym5Var;
            ym5Var.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
            this.n.addView(this.u, nqh.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
