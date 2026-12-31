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
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class exa {
    public final nxc a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final wue g;
    public final bf h;
    public final kl5 i;
    public final TextView j;
    public bu0 k;
    public bg0 l;
    public TextView m;
    public FrameLayout n;
    public t11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public xk t;
    public wj5 u;

    public exa(Context context, wue wueVar, nxc nxcVar, dxa dxaVar, int i, long j, String str, boolean z, rjf rjfVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = nxcVar;
        this.d = j;
        this.c = i;
        xk xkVar = dxaVar.a;
        this.t = xkVar;
        hashMap.put(xkVar, dxaVar);
        this.g = wueVar;
        this.e = str;
        boolean z2 = nxcVar.resale_ton_only;
        this.f = !z2;
        TLObject b2 = j >= 0 ? gg7.w1(i).b2(Long.valueOf(j)) : gg7.w1(i).O0(Long.valueOf(-j));
        LinearLayout j2 = dd8.j(context, 1);
        kna knaVar = new kna((byte) 2, context, this);
        knaVar.addView(j2, g2i.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            bwe.X(textView, ave.s6, wueVar);
            os2.q(14.0f, 1, 2131750155, textView, null);
            textView.setGravity(17);
            j2.addView(textView, g2i.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            kl5 kl5Var = new kl5(context, wueVar);
            this.i = kl5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(rf6.M0(2131750157, null));
            arrayList.add(rf6.M0(2131750156, null));
            kl5Var.b(arrayList, new bg1(this, (byte) 6));
            j2.addView(kl5Var, g2i.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new bxa(context, nxcVar, b2), g2i.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        bwe.X(textView2, ave.d5, wueVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, g2i.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            mqe mqeVar = new mqe(context, wueVar);
            zxa.X0(mqeVar, l0b.i(nxcVar.attributes, vwc.class));
            zxa.X0(mqeVar, l0b.i(nxcVar.attributes, twc.class));
            zxa.X0(mqeVar, l0b.i(nxcVar.attributes, zwc.class));
            if (!TextUtils.isEmpty(nxcVar.slug) && (nxcVar.flags & 256) != 0) {
                wj0.h();
                mqeVar.g(rf6.M0(2131749251, null), c50.i("~", wj0.f(nxcVar.value_currency, wj0.h().g(nxcVar.value_currency), nxcVar.value_amount, true)), null, null);
            }
            j2.addView(mqeVar, g2i.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        alertDialog$Builder.n(knaVar);
        alertDialog$Builder.j("_", new yh(this, context, i, wueVar, rjfVar));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        wj5 wj5Var;
        xk xkVar = this.t;
        bu0 bu0Var = this.k;
        xk xkVar2 = xk.b;
        byte b = 1;
        boolean z2 = bu0Var != null && xkVar == xkVar2;
        dxa dxaVar = z2 ? null : (dxa) this.r.get(xkVar);
        TextView textView = this.j;
        textView.animate().alpha((dxaVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(dxaVar != null || z2);
        this.m.setEnabled(dxaVar != null || z2);
        bg0 bg0Var = this.l;
        boolean z3 = this.k != null;
        if (bg0Var.n != z3) {
            bg0Var.n = z3;
            bg0Var.b();
        }
        bg0 bg0Var2 = this.l;
        if (bg0Var2.e != xkVar) {
            bg0Var2.e = xkVar;
            bg0Var2.b();
        }
        kl5 kl5Var = this.i;
        if (kl5Var != null) {
            kl5Var.a(xkVar == xkVar2 ? 1 : 0, z);
        }
        if (xkVar == xkVar2 && (wj5Var = this.u) != null && wj5Var.c0) {
            wj5Var.f(true);
        }
        bg0 bg0Var3 = this.l;
        xk xkVar3 = xk.a;
        if (bg0Var3 != null) {
            if (xkVar == xkVar3) {
                bg0Var3.setOnClickListener(new nea(this, (byte) 11));
            } else {
                bg0Var3.setOnClickListener(new u20(b));
            }
        }
        t11 t11Var = this.o;
        if (t11Var != null) {
            t11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = roe.c(this.a, xkVar2).d();
            boolean z4 = j == zhf.h(i).e();
            this.m.setText(n2b.e1(rf6.a0(null, null, 2131750160, d), true));
            textView.setText(pm.X2(z4 ? rf6.a0(null, null, 2131750152, d, str) : rf6.a0(null, null, 2131750148, d, str, nth.s(j))));
            return;
        }
        if (dxaVar == null) {
            t11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(xkVar)) {
                l0b.u(i, xkVar).E(this.a, this.d, this.p, this.q, new li9(this, xkVar, (byte) 19));
                return;
            }
            return;
        }
        xk xkVar4 = dxaVar.a;
        wk wkVar = dxaVar.c;
        boolean z5 = j == zhf.h(i).e();
        if (xkVar4 == xkVar3) {
            this.m.setText(n2b.c1(rf6.H(',', "Gift2BuyDoPrice2", (int) wkVar.a())));
            textView.setText(pm.X2(z5 ? rf6.K("Gift2BuyPriceSelfText", (int) wkVar.a(), ',', str) : rf6.K("Gift2BuyPriceText", (int) wkVar.a(), ',', str, nth.s(j))));
        }
        if (xkVar4 == xkVar2) {
            this.m.setText(n2b.e1(rf6.a0(null, null, 2131750160, wkVar.d()), true));
            textView.setText(pm.X2(z5 ? rf6.a0(null, null, 2131750152, wkVar.d(), str) : rf6.a0(null, null, 2131750148, wkVar.d(), str, nth.s(j))));
        }
    }

    public final void b() {
        bf bfVar = this.h;
        bfVar.Y0 = true;
        bfVar.show();
        this.m = (TextView) bfVar.d(-1);
        this.l = bfVar.a1;
        this.n = bfVar.Z0;
        kl5 kl5Var = this.i;
        if (kl5Var != null && this.k == null) {
            kl5Var.setVisibility(8);
            this.t = xk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            wj5 wj5Var = new wj5(this.b, 3);
            wj5Var.r(true);
            wj5Var.O = Layout.Alignment.ALIGN_NORMAL;
            wj5Var.d = 5000L;
            wj5Var.v(rf6.M0(2131750154, null));
            wj5Var.y();
            this.u = wj5Var;
            wj5Var.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
            this.n.addView(this.u, g2i.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
