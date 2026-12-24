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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rdb {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final h8c g;
    public final ef h;
    public final ku5 i;
    public final TextView j;
    public rv0 k;
    public dh0 l;
    public TextView m;
    public FrameLayout n;
    public l31 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public kl t;
    public ws5 u;

    public rdb(Context context, h8c h8cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, pdb pdbVar, int i, long j, String str, boolean z, dyc dycVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        kl klVar = pdbVar.a;
        this.t = klVar;
        hashMap.put(klVar, pdbVar);
        this.g = h8cVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject a2 = j >= 0 ? pq7.v1(i).a2(Long.valueOf(j)) : pq7.v1(i).N0(Long.valueOf(-j));
        LinearLayout j2 = dg9.j(context, 1);
        qdb qdbVar = new qdb(this, context);
        qdbVar.addView(j2, mgf.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            n9c.X(textView, l8c.s6, h8cVar);
            ax2.q(14.0f, 1, 2131750156, textView, null);
            textView.setGravity(17);
            j2.addView(textView, mgf.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            ku5 ku5Var = new ku5(context, h8cVar);
            this.i = ku5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(xo6.M0(2131750158, null));
            arrayList.add(xo6.M0(2131750157, null));
            ku5Var.b(arrayList, new ei1(this, (byte) 6));
            j2.addView(ku5Var, mgf.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new ndb(context, tL_starGiftUnique, a2), mgf.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        n9c.X(textView2, l8c.d5, h8cVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, mgf.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            r3c r3cVar = new r3c(context, h8cVar);
            meb.W0(r3cVar, ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            meb.W0(r3cVar, ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            meb.W0(r3cVar, ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                yk0.h();
                r3cVar.g(xo6.M0(2131749248, null), y50.i("~", yk0.f(tL_starGiftUnique.value_currency, yk0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(r3cVar, mgf.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        alertDialog$Builder.n(qdbVar);
        alertDialog$Builder.j("_", new zh(this, context, i, h8cVar, dycVar));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        ws5 ws5Var;
        kl klVar = this.t;
        rv0 rv0Var = this.k;
        kl klVar2 = kl.b;
        byte b = 1;
        boolean z2 = rv0Var != null && klVar == klVar2;
        pdb pdbVar = z2 ? null : (pdb) this.r.get(klVar);
        TextView textView = this.j;
        textView.animate().alpha((pdbVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(pdbVar != null || z2);
        this.m.setEnabled(pdbVar != null || z2);
        dh0 dh0Var = this.l;
        boolean z3 = this.k != null;
        if (dh0Var.n != z3) {
            dh0Var.n = z3;
            dh0Var.b();
        }
        dh0 dh0Var2 = this.l;
        if (dh0Var2.e != klVar) {
            dh0Var2.e = klVar;
            dh0Var2.b();
        }
        ku5 ku5Var = this.i;
        if (ku5Var != null) {
            ku5Var.a(klVar == klVar2 ? 1 : 0, z);
        }
        if (klVar == klVar2 && (ws5Var = this.u) != null && ws5Var.c0) {
            ws5Var.f(true);
        }
        dh0 dh0Var3 = this.l;
        kl klVar3 = kl.a;
        if (dh0Var3 != null) {
            if (klVar == klVar3) {
                dh0Var3.setOnClickListener(new rxa(this, (byte) 10));
            } else {
                dh0Var3.setOnClickListener(new q30(b));
            }
        }
        l31 l31Var = this.o;
        if (l31Var != null) {
            l31Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(klVar2).d();
            boolean z4 = j == hwc.h(i).e();
            this.m.setText(djb.d1(xo6.a0(null, null, 2131750161, d), true));
            textView.setText(cn.W2(z4 ? xo6.a0(null, null, 2131750153, d, str) : xo6.a0(null, null, 2131750149, d, str, km3.s(j))));
            return;
        }
        if (pdbVar == null) {
            l31 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(klVar)) {
                ygb.u(i, klVar).E(this.a, this.d, this.p, this.q, new vh9(this, klVar, (byte) 21));
                return;
            }
            return;
        }
        kl klVar4 = pdbVar.a;
        jl jlVar = pdbVar.c;
        boolean z5 = j == hwc.h(i).e();
        if (klVar4 == klVar3) {
            this.m.setText(djb.b1(xo6.H(',', "Gift2BuyDoPrice2", (int) jlVar.a())));
            textView.setText(cn.W2(z5 ? xo6.K("Gift2BuyPriceSelfText", (int) jlVar.a(), ',', str) : xo6.K("Gift2BuyPriceText", (int) jlVar.a(), ',', str, km3.s(j))));
        }
        if (klVar4 == klVar2) {
            this.m.setText(djb.d1(xo6.a0(null, null, 2131750161, jlVar.d()), true));
            textView.setText(cn.W2(z5 ? xo6.a0(null, null, 2131750153, jlVar.d(), str) : xo6.a0(null, null, 2131750149, jlVar.d(), str, km3.s(j))));
        }
    }

    public final void b() {
        ef efVar = this.h;
        efVar.Y0 = true;
        efVar.show();
        this.m = (TextView) efVar.d(-1);
        this.l = efVar.a1;
        this.n = efVar.Z0;
        ku5 ku5Var = this.i;
        if (ku5Var != null && this.k == null) {
            ku5Var.setVisibility(8);
            this.t = kl.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ws5 ws5Var = new ws5(this.b, 3);
            ws5Var.r(true);
            ws5Var.O = Layout.Alignment.ALIGN_NORMAL;
            ws5Var.d = 5000L;
            ws5Var.v(xo6.M0(2131750155, null));
            ws5Var.y();
            this.u = ws5Var;
            ws5Var.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
            this.n.addView(this.u, mgf.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
