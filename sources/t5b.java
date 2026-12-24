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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class t5b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final k0c g;
    public final de h;
    public final wo5 i;
    public final TextView j;
    public zt0 k;
    public rf0 l;
    public TextView m;
    public FrameLayout n;
    public r11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public jk t;
    public in5 u;

    public t5b(Context context, k0c k0cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, r5b r5bVar, int i, long j, String str, boolean z, vpc vpcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        jk jkVar = r5bVar.a;
        this.t = jkVar;
        hashMap.put(jkVar, r5bVar);
        this.g = k0cVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject Z1 = j >= 0 ? pk7.u1(i).Z1(Long.valueOf(j)) : pk7.u1(i).M0(Long.valueOf(-j));
        LinearLayout i2 = nu9.i(context, 1);
        s5b s5bVar = new s5b(this, context);
        s5bVar.addView(i2, o6f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            r1c.X(textView, p0c.s6, k0cVar);
            xu2.p(14.0f, 1, 2131750189, textView, null);
            textView.setGravity(17);
            i2.addView(textView, o6f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            wo5 wo5Var = new wo5(context, k0cVar);
            this.i = wo5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(wi6.M0(2131750191, null));
            arrayList.add(wi6.M0(2131750190, null));
            wo5Var.b(arrayList, new jg1(this, (byte) 6));
            i2.addView(wo5Var, o6f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        i2.addView(new p5b(context, tL_starGiftUnique, Z1), o6f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        r1c.X(textView2, p0c.d5, k0cVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, o6f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            vvb vvbVar = new vvb(context, k0cVar);
            o6b.W0(vvbVar, a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            o6b.W0(vvbVar, a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            o6b.W0(vvbVar, a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                mj0.h();
                vvbVar.g(wi6.M0(2131749281, null), o40.j("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(vvbVar, o6f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        alertDialog$Builder.n(s5bVar);
        alertDialog$Builder.j("_", new yg(this, context, i, k0cVar, vpcVar));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        in5 in5Var;
        jk jkVar = this.t;
        zt0 zt0Var = this.k;
        jk jkVar2 = jk.b;
        byte b = 1;
        boolean z2 = zt0Var != null && jkVar == jkVar2;
        r5b r5bVar = z2 ? null : (r5b) this.r.get(jkVar);
        TextView textView = this.j;
        textView.animate().alpha((r5bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(r5bVar != null || z2);
        this.m.setEnabled(r5bVar != null || z2);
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
        wo5 wo5Var = this.i;
        if (wo5Var != null) {
            wo5Var.a(jkVar == jkVar2 ? 1 : 0, z);
        }
        if (jkVar == jkVar2 && (in5Var = this.u) != null && in5Var.W) {
            in5Var.f(true);
        }
        rf0 rf0Var3 = this.l;
        jk jkVar3 = jk.a;
        if (rf0Var3 != null) {
            if (jkVar == jkVar3) {
                rf0Var3.setOnClickListener(new wsa(this, (byte) 9));
            } else {
                rf0Var3.setOnClickListener(new f20(b));
            }
        }
        r11 r11Var = this.o;
        if (r11Var != null) {
            r11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(jkVar2).d();
            boolean z4 = j == znc.h(i).e();
            this.m.setText(fbb.W0(wi6.a0(null, null, 2131750194, d), true));
            textView.setText(bm.W2(z4 ? wi6.a0(null, null, 2131750186, d, str) : wi6.a0(null, null, 2131750182, d, str, qi3.s(j))));
            return;
        }
        if (r5bVar == null) {
            r11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(jkVar)) {
                a9b.u(i, jkVar).E(this.a, this.d, this.p, this.q, new co9(this, jkVar, (byte) 20));
                return;
            }
            return;
        }
        jk jkVar4 = r5bVar.a;
        ik ikVar = r5bVar.c;
        boolean z5 = j == znc.h(i).e();
        if (jkVar4 == jkVar3) {
            this.m.setText(fbb.U0(wi6.H(',', "Gift2BuyDoPrice2", (int) ikVar.a())));
            textView.setText(bm.W2(z5 ? wi6.K("Gift2BuyPriceSelfText", (int) ikVar.a(), ',', str) : wi6.K("Gift2BuyPriceText", (int) ikVar.a(), ',', str, qi3.s(j))));
        }
        if (jkVar4 == jkVar2) {
            this.m.setText(fbb.W0(wi6.a0(null, null, 2131750194, ikVar.d()), true));
            textView.setText(bm.W2(z5 ? wi6.a0(null, null, 2131750186, ikVar.d(), str) : wi6.a0(null, null, 2131750182, ikVar.d(), str, qi3.s(j))));
        }
    }

    public final void b() {
        de deVar = this.h;
        deVar.V0 = true;
        deVar.show();
        this.m = (TextView) deVar.d(-1);
        this.l = deVar.X0;
        this.n = deVar.W0;
        wo5 wo5Var = this.i;
        if (wo5Var != null && this.k == null) {
            wo5Var.setVisibility(8);
            this.t = jk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            in5 in5Var = new in5(this.b, 3);
            in5Var.q(true);
            in5Var.L = Layout.Alignment.ALIGN_NORMAL;
            in5Var.d = 5000L;
            in5Var.u(wi6.M0(2131750188, null));
            in5Var.x();
            this.u = in5Var;
            in5Var.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
            this.n.addView(this.u, o6f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
