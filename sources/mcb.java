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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mcb {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final bqd g;
    public final df h;
    public final zt5 i;
    public final TextView j;
    public mv0 k;
    public ah0 l;
    public TextView m;
    public FrameLayout n;
    public e31 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public il t;
    public ls5 u;

    public mcb(Context context, bqd bqdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, kcb kcbVar, int i, long j, String str, boolean z, xfe xfeVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        il ilVar = kcbVar.a;
        this.t = ilVar;
        hashMap.put(ilVar, kcbVar);
        this.g = bqdVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject b2 = j >= 0 ? wp7.w1(i).b2(Long.valueOf(j)) : wp7.w1(i).O0(Long.valueOf(-j));
        LinearLayout j2 = dd9.j(context, 1);
        lcb lcbVar = new lcb(this, context);
        lcbVar.addView(j2, hyg.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            hrd.X(textView, fqd.s6, bqdVar);
            rw2.q(14.0f, 1, 2131750155, textView, null);
            textView.setGravity(17);
            j2.addView(textView, hyg.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            zt5 zt5Var = new zt5(context, bqdVar);
            this.i = zt5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(oo6.M0(2131750157, null));
            arrayList.add(oo6.M0(2131750156, null));
            zt5Var.b(arrayList, new xh1(this, (byte) 6));
            j2.addView(zt5Var, hyg.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new icb(context, tL_starGiftUnique, b2), hyg.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        hrd.X(textView2, fqd.d5, bqdVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, hyg.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            nld nldVar = new nld(context, bqdVar);
            hdb.W0(nldVar, tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            hdb.W0(nldVar, tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            hdb.W0(nldVar, tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                vk0.h();
                nldVar.g(oo6.M0(2131749251, null), w50.i("~", vk0.f(tL_starGiftUnique.value_currency, vk0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(nldVar, hyg.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        alertDialog$Builder.n(lcbVar);
        alertDialog$Builder.j("_", new yh(this, context, i, bqdVar, xfeVar));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        ls5 ls5Var;
        il ilVar = this.t;
        mv0 mv0Var = this.k;
        il ilVar2 = il.b;
        byte b = 1;
        boolean z2 = mv0Var != null && ilVar == ilVar2;
        kcb kcbVar = z2 ? null : (kcb) this.r.get(ilVar);
        TextView textView = this.j;
        textView.animate().alpha((kcbVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(kcbVar != null || z2);
        this.m.setEnabled(kcbVar != null || z2);
        ah0 ah0Var = this.l;
        boolean z3 = this.k != null;
        if (ah0Var.n != z3) {
            ah0Var.n = z3;
            ah0Var.b();
        }
        ah0 ah0Var2 = this.l;
        if (ah0Var2.e != ilVar) {
            ah0Var2.e = ilVar;
            ah0Var2.b();
        }
        zt5 zt5Var = this.i;
        if (zt5Var != null) {
            zt5Var.a(ilVar == ilVar2 ? 1 : 0, z);
        }
        if (ilVar == ilVar2 && (ls5Var = this.u) != null && ls5Var.c0) {
            ls5Var.f(true);
        }
        ah0 ah0Var3 = this.l;
        il ilVar3 = il.a;
        if (ah0Var3 != null) {
            if (ilVar == ilVar3) {
                ah0Var3.setOnClickListener(new nsa(this, (byte) 11));
            } else {
                ah0Var3.setOnClickListener(new o30(b));
            }
        }
        e31 e31Var = this.o;
        if (e31Var != null) {
            e31Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(ilVar2).d();
            boolean z4 = j == aee.h(i).e();
            this.m.setText(xhb.d1(oo6.a0(null, null, 2131750160, d), true));
            textView.setText(an.X2(z4 ? oo6.a0(null, null, 2131750152, d, str) : oo6.a0(null, null, 2131750148, d, str, cm3.s(j))));
            return;
        }
        if (kcbVar == null) {
            e31 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(ilVar)) {
                tfb.u(i, ilVar).E(this.a, this.d, this.p, this.q, new qt9(this, ilVar, (byte) 20));
                return;
            }
            return;
        }
        il ilVar4 = kcbVar.a;
        hl hlVar = kcbVar.c;
        boolean z5 = j == aee.h(i).e();
        if (ilVar4 == ilVar3) {
            this.m.setText(xhb.b1(oo6.H(',', "Gift2BuyDoPrice2", (int) hlVar.a())));
            textView.setText(an.X2(z5 ? oo6.K("Gift2BuyPriceSelfText", (int) hlVar.a(), ',', str) : oo6.K("Gift2BuyPriceText", (int) hlVar.a(), ',', str, cm3.s(j))));
        }
        if (ilVar4 == ilVar2) {
            this.m.setText(xhb.d1(oo6.a0(null, null, 2131750160, hlVar.d()), true));
            textView.setText(an.X2(z5 ? oo6.a0(null, null, 2131750152, hlVar.d(), str) : oo6.a0(null, null, 2131750148, hlVar.d(), str, cm3.s(j))));
        }
    }

    public final void b() {
        df dfVar = this.h;
        dfVar.Y0 = true;
        dfVar.show();
        this.m = (TextView) dfVar.d(-1);
        this.l = dfVar.a1;
        this.n = dfVar.Z0;
        zt5 zt5Var = this.i;
        if (zt5Var != null && this.k == null) {
            zt5Var.setVisibility(8);
            this.t = il.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ls5 ls5Var = new ls5(this.b, 3);
            ls5Var.r(true);
            ls5Var.O = Layout.Alignment.ALIGN_NORMAL;
            ls5Var.d = 5000L;
            ls5Var.v(oo6.M0(2131750154, null));
            ls5Var.y();
            this.u = ls5Var;
            ls5Var.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
            this.n.addView(this.u, hyg.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
