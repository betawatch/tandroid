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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r1b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final nvb g;
    public final wd h;
    public final im5 i;
    public final TextView j;
    public yt0 k;
    public lf0 l;
    public TextView m;
    public FrameLayout n;
    public p11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public dk t;
    public uk5 u;

    public r1b(Context context, nvb nvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, p1b p1bVar, int i, long j, String str, boolean z, fkc fkcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        dk dkVar = p1bVar.a;
        this.t = dkVar;
        hashMap.put(dkVar, p1bVar);
        this.g = nvbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? qh7.s1(i).X1(Long.valueOf(j)) : qh7.s1(i).M0(Long.valueOf(-j));
        LinearLayout j2 = to9.j(context, 1);
        q1b q1bVar = new q1b(this, context);
        q1bVar.addView(j2, n0f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            qwb.X(textView, svb.y6, nvbVar);
            gu2.q(14.0f, 1, 2131750229, textView, null);
            textView.setGravity(17);
            j2.addView(textView, n0f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            im5 im5Var = new im5(context, nvbVar);
            this.i = im5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(fg6.M0(2131750231, null));
            arrayList.add(fg6.M0(2131750230, null));
            im5Var.b(arrayList, new gg1(this, (byte) 6));
            j2.addView(im5Var, n0f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new n1b(context, tL_starGiftUnique, X1), n0f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        qwb.X(textView2, svb.j5, nvbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, n0f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            zqb zqbVar = new zqb(context, nvbVar);
            m2b.U0(zqbVar, x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            m2b.U0(zqbVar, x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            m2b.U0(zqbVar, x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                gj0.h();
                zqbVar.g(fg6.M0(2131749355, null), f10.i("~", gj0.f(tL_starGiftUnique.value_currency, gj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(zqbVar, n0f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        alertDialog$Builder.n(q1bVar);
        alertDialog$Builder.j("_", new sg(this, context, i, nvbVar, fkcVar));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        uk5 uk5Var;
        dk dkVar = this.t;
        yt0 yt0Var = this.k;
        dk dkVar2 = dk.b;
        byte b = 1;
        boolean z2 = yt0Var != null && dkVar == dkVar2;
        p1b p1bVar = z2 ? null : (p1b) this.r.get(dkVar);
        TextView textView = this.j;
        textView.animate().alpha((p1bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(p1bVar != null || z2);
        this.m.setEnabled(p1bVar != null || z2);
        lf0 lf0Var = this.l;
        boolean z3 = this.k != null;
        if (lf0Var.n != z3) {
            lf0Var.n = z3;
            lf0Var.b();
        }
        lf0 lf0Var2 = this.l;
        if (lf0Var2.e != dkVar) {
            lf0Var2.e = dkVar;
            lf0Var2.b();
        }
        im5 im5Var = this.i;
        if (im5Var != null) {
            im5Var.a(dkVar == dkVar2 ? 1 : 0, z);
        }
        if (dkVar == dkVar2 && (uk5Var = this.u) != null && uk5Var.W) {
            uk5Var.f(true);
        }
        lf0 lf0Var3 = this.l;
        byte b2 = 3;
        dk dkVar3 = dk.a;
        if (lf0Var3 != null) {
            if (dkVar == dkVar3) {
                lf0Var3.setOnClickListener(new mya(this, b2));
            } else {
                lf0Var3.setOnClickListener(new b20(b));
            }
        }
        p11 p11Var = this.o;
        if (p11Var != null) {
            p11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(dkVar2).d();
            boolean z4 = j == uic.h(i).e();
            this.m.setText(c7b.V0(fg6.a0(null, null, 2131750234, d), true));
            textView.setText(ul.U2(z4 ? fg6.a0(null, null, 2131750226, d, str) : fg6.a0(null, null, 2131750222, d, str, ai3.s(j))));
            return;
        }
        if (p1bVar == null) {
            p11 j2 = this.h.j(-1, false, false);
            this.o = j2;
            j2.d();
            if (this.s.add(dkVar)) {
                x4b.u(i, dkVar).E(this.a, this.d, this.p, this.q, new iy9(this, dkVar, (byte) 12));
                return;
            }
            return;
        }
        dk dkVar4 = p1bVar.a;
        ck ckVar = p1bVar.c;
        boolean z5 = j == uic.h(i).e();
        if (dkVar4 == dkVar3) {
            this.m.setText(c7b.T0(fg6.H(',', "Gift2BuyDoPrice2", (int) ckVar.a())));
            textView.setText(ul.U2(z5 ? fg6.K("Gift2BuyPriceSelfText", (int) ckVar.a(), ',', str) : fg6.K("Gift2BuyPriceText", (int) ckVar.a(), ',', str, ai3.s(j))));
        }
        if (dkVar4 == dkVar2) {
            this.m.setText(c7b.V0(fg6.a0(null, null, 2131750234, ckVar.d()), true));
            textView.setText(ul.U2(z5 ? fg6.a0(null, null, 2131750226, ckVar.d(), str) : fg6.a0(null, null, 2131750222, ckVar.d(), str, ai3.s(j))));
        }
    }

    public final void b() {
        wd wdVar = this.h;
        wdVar.V0 = true;
        wdVar.show();
        this.m = (TextView) wdVar.f(-1);
        this.l = wdVar.X0;
        this.n = wdVar.W0;
        im5 im5Var = this.i;
        if (im5Var != null && this.k == null) {
            im5Var.setVisibility(8);
            this.t = dk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            uk5 uk5Var = new uk5(this.b, 3);
            uk5Var.q(true);
            uk5Var.L = Layout.Alignment.ALIGN_NORMAL;
            uk5Var.d = 5000L;
            uk5Var.u(fg6.M0(2131750228, null));
            uk5Var.w();
            this.u = uk5Var;
            uk5Var.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
            this.n.addView(this.u, n0f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
