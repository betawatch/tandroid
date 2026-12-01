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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cza {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final atb g;
    public final hd h;
    public final zk5 i;
    public final TextView j;
    public gt0 k;
    public se0 l;
    public TextView m;
    public FrameLayout n;
    public x01 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public oj t;
    public kj5 u;

    public cza(Context context, atb atbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, aza azaVar, int i, long j, String str, boolean z, ohc ohcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        oj ojVar = azaVar.a;
        this.t = ojVar;
        hashMap.put(ojVar, azaVar);
        this.g = atbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? fg7.s1(i).X1(Long.valueOf(j)) : fg7.s1(i).M0(Long.valueOf(-j));
        LinearLayout i2 = nm9.i(context, 1);
        bza bzaVar = new bza(this, context);
        bzaVar.addView(i2, vxe.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            cub.X(textView, etb.y6, atbVar);
            et2.q(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            i2.addView(textView, vxe.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            zk5 zk5Var = new zk5(context, atbVar);
            this.i = zk5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ue6.M0(2131750230, null));
            arrayList.add(ue6.M0(2131750229, null));
            zk5Var.b(arrayList, new nf1(this, (byte) 6));
            i2.addView(zk5Var, vxe.t(-2, -2, 1, 18, 0, 18, 12));
        }
        i2.addView(new yya(context, tL_starGiftUnique, X1), vxe.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        cub.X(textView2, etb.j5, atbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, vxe.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            lob lobVar = new lob(context, atbVar);
            xza.U0(lobVar, j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            xza.U0(lobVar, j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            xza.U0(lobVar, j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                ni0.h();
                lobVar.g(ue6.M0(2131749354, null), m00.i("~", ni0.f(tL_starGiftUnique.value_currency, ni0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(lobVar, vxe.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        alertDialog$Builder.n(bzaVar);
        alertDialog$Builder.j("_", new dg(this, context, i, atbVar, ohcVar));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        kj5 kj5Var;
        oj ojVar = this.t;
        gt0 gt0Var = this.k;
        oj ojVar2 = oj.b;
        byte b = 1;
        boolean z3 = gt0Var != null && ojVar == ojVar2;
        aza azaVar = z3 ? null : (aza) this.r.get(ojVar);
        TextView textView = this.j;
        textView.animate().alpha((azaVar != null || z3) ? 1.0f : 0.25f).start();
        textView.setEnabled(azaVar != null || z3);
        this.m.setEnabled(azaVar != null || z3);
        se0 se0Var = this.l;
        boolean z4 = this.k != null;
        if (se0Var.n != z4) {
            se0Var.n = z4;
            se0Var.b();
        }
        se0 se0Var2 = this.l;
        if (se0Var2.e != ojVar) {
            se0Var2.e = ojVar;
            se0Var2.b();
        }
        zk5 zk5Var = this.i;
        if (zk5Var != null) {
            zk5Var.a(ojVar == ojVar2 ? 1 : 0, z);
        }
        if (ojVar == ojVar2 && (kj5Var = this.u) != null && kj5Var.W) {
            kj5Var.f(true);
        }
        se0 se0Var3 = this.l;
        byte b2 = 2;
        oj ojVar3 = oj.a;
        if (se0Var3 != null) {
            if (ojVar == ojVar3) {
                se0Var3.setOnClickListener(new nxa(this, b2));
            } else {
                se0Var3.setOnClickListener(new i10(b));
            }
        }
        x01 x01Var = this.o;
        if (x01Var != null) {
            x01Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z3) {
            String d = this.a.getResellAmount(ojVar2).d();
            boolean z5 = j == dgc.h(i).e();
            this.m.setText(m4b.V0(ue6.a0(null, null, 2131750233, d), true));
            textView.setText(gl.T2(z5 ? ue6.a0(null, null, 2131750225, d, str) : ue6.a0(null, null, 2131750221, d, str, bh3.s(j))));
            return;
        }
        if (azaVar == null) {
            x01 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(ojVar)) {
                j2b.u(i, ojVar).E(this.a, this.d, this.p, this.q, new zv9(this, ojVar, (byte) 12));
                return;
            }
            return;
        }
        oj ojVar4 = azaVar.a;
        nj njVar = azaVar.c;
        boolean z6 = j == dgc.h(i).e();
        if (ojVar4 == ojVar3) {
            boolean z7 = z6;
            this.m.setText(m4b.T0(ue6.H(',', "Gift2BuyDoPrice2", (int) njVar.a())));
            z2 = z7;
            textView.setText(gl.T2(z7 ? ue6.K("Gift2BuyPriceSelfText", (int) njVar.a(), ',', str) : ue6.K("Gift2BuyPriceText", (int) njVar.a(), ',', str, bh3.s(j))));
        } else {
            z2 = z6;
        }
        if (ojVar4 == ojVar2) {
            this.m.setText(m4b.V0(ue6.a0(null, null, 2131750233, njVar.d()), true));
            textView.setText(gl.T2(z2 ? ue6.a0(null, null, 2131750225, njVar.d(), str) : ue6.a0(null, null, 2131750221, njVar.d(), str, bh3.s(j))));
        }
    }

    public final void b() {
        hd hdVar = this.h;
        hdVar.Y0 = true;
        hdVar.show();
        this.m = (TextView) hdVar.c(-1);
        this.l = hdVar.a1;
        this.n = hdVar.Z0;
        zk5 zk5Var = this.i;
        if (zk5Var != null && this.k == null) {
            zk5Var.setVisibility(8);
            this.t = oj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            kj5 kj5Var = new kj5(this.b, 3);
            kj5Var.q(true);
            kj5Var.L = Layout.Alignment.ALIGN_NORMAL;
            kj5Var.d = 5000L;
            kj5Var.u(ue6.M0(2131750227, null));
            kj5Var.w();
            this.u = kj5Var;
            kj5Var.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
            this.n.addView(this.u, vxe.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
