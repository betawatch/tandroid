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
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hsa {
    public final kxc a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final ave g;
    public final bf h;
    public final mj5 i;
    public final TextView j;
    public yt0 k;
    public ag0 l;
    public TextView m;
    public FrameLayout n;
    public o11 o;
    public h1d p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public xk t;
    public yh5 u;

    public hsa(Context context, ave aveVar, kxc kxcVar, gsa gsaVar, int i, long j, String str, boolean z, qjf qjfVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = kxcVar;
        this.d = j;
        this.c = i;
        xk xkVar = gsaVar.a;
        this.t = xkVar;
        hashMap.put(xkVar, gsaVar);
        this.g = aveVar;
        this.e = str;
        boolean z2 = kxcVar.resale_ton_only;
        this.f = !z2;
        TLObject b2 = j >= 0 ? rd7.w1(i).b2(Long.valueOf(j)) : rd7.w1(i).O0(Long.valueOf(-j));
        LinearLayout j2 = s98.j(context, 1);
        nia niaVar = new nia((byte) 2, context, this);
        niaVar.addView(j2, f2i.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            fwe.X(textView, eve.s6, aveVar);
            s98.l(14.0f, 1, 2131750155, textView, null);
            textView.setGravity(17);
            j2.addView(textView, f2i.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            mj5 mj5Var = new mj5(context, aveVar);
            this.i = mj5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(md6.M0(2131750157, null));
            arrayList.add(md6.M0(2131750156, null));
            mj5Var.b(arrayList, new vf1(this, (byte) 6));
            j2.addView(mj5Var, f2i.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new esa(context, kxcVar, b2), f2i.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        fwe.X(textView2, eve.d5, aveVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, f2i.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            rqe rqeVar = new rqe(context, aveVar);
            bta.X0(rqeVar, nva.i(kxcVar.attributes, swc.class));
            bta.X0(rqeVar, nva.i(kxcVar.attributes, qwc.class));
            bta.X0(rqeVar, nva.i(kxcVar.attributes, wwc.class));
            if (!TextUtils.isEmpty(kxcVar.slug) && (kxcVar.flags & 256) != 0) {
                vj0.h();
                rqeVar.g(md6.M0(2131749251, null), b50.i("~", vj0.f(kxcVar.value_amount, kxcVar.value_currency, vj0.h().g(kxcVar.value_currency), true)), null, null);
            }
            j2.addView(rqeVar, f2i.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        alertDialog$Builder.n(niaVar);
        alertDialog$Builder.j("_", new zh(this, context, i, aveVar, qjfVar));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        yh5 yh5Var;
        xk xkVar = this.t;
        yt0 yt0Var = this.k;
        xk xkVar2 = xk.b;
        byte b = 1;
        boolean z2 = yt0Var != null && xkVar == xkVar2;
        gsa gsaVar = z2 ? null : (gsa) this.r.get(xkVar);
        TextView textView = this.j;
        textView.animate().alpha((gsaVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(gsaVar != null || z2);
        this.m.setEnabled(gsaVar != null || z2);
        ag0 ag0Var = this.l;
        boolean z3 = this.k != null;
        if (ag0Var.n != z3) {
            ag0Var.n = z3;
            ag0Var.b();
        }
        ag0 ag0Var2 = this.l;
        if (ag0Var2.e != xkVar) {
            ag0Var2.e = xkVar;
            ag0Var2.b();
        }
        mj5 mj5Var = this.i;
        if (mj5Var != null) {
            mj5Var.a(xkVar == xkVar2 ? 1 : 0, z);
        }
        if (xkVar == xkVar2 && (yh5Var = this.u) != null && yh5Var.c0) {
            yh5Var.f(true);
        }
        ag0 ag0Var3 = this.l;
        xk xkVar3 = xk.a;
        if (ag0Var3 != null) {
            if (xkVar == xkVar3) {
                ag0Var3.setOnClickListener(new baa(this, (byte) 11));
            } else {
                ag0Var3.setOnClickListener(new t20(b));
            }
        }
        o11 o11Var = this.o;
        if (o11Var != null) {
            o11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = vci.c(this.a, xkVar2).d();
            boolean z4 = j == yhf.h(i).e();
            this.m.setText(oxa.e1(md6.a0(null, null, 2131750160, d), true));
            textView.setText(pm.X2(z4 ? md6.a0(null, null, 2131750152, d, str) : md6.a0(null, null, 2131750148, d, str, pth.s(j))));
            return;
        }
        if (gsaVar == null) {
            o11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(xkVar)) {
                nva.u(i, xkVar).E(this.a, this.d, this.p, this.q, new qe9(this, xkVar, (byte) 19));
                return;
            }
            return;
        }
        xk xkVar4 = gsaVar.a;
        wk wkVar = gsaVar.c;
        boolean z5 = j == yhf.h(i).e();
        if (xkVar4 == xkVar3) {
            this.m.setText(oxa.c1(md6.H(',', "Gift2BuyDoPrice2", (int) wkVar.a())));
            textView.setText(pm.X2(z5 ? md6.K("Gift2BuyPriceSelfText", (int) wkVar.a(), ',', str) : md6.K("Gift2BuyPriceText", (int) wkVar.a(), ',', str, pth.s(j))));
        }
        if (xkVar4 == xkVar2) {
            this.m.setText(oxa.e1(md6.a0(null, null, 2131750160, wkVar.d()), true));
            textView.setText(pm.X2(z5 ? md6.a0(null, null, 2131750152, wkVar.d(), str) : md6.a0(null, null, 2131750148, wkVar.d(), str, pth.s(j))));
        }
    }

    public final void b() {
        bf bfVar = this.h;
        bfVar.Y0 = true;
        bfVar.show();
        this.m = (TextView) bfVar.d(-1);
        this.l = bfVar.a1;
        this.n = bfVar.Z0;
        mj5 mj5Var = this.i;
        if (mj5Var != null && this.k == null) {
            mj5Var.setVisibility(8);
            this.t = xk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            yh5 yh5Var = new yh5(this.b, 3);
            yh5Var.r(true);
            yh5Var.O = Layout.Alignment.ALIGN_NORMAL;
            yh5Var.d = 5000L;
            yh5Var.v(md6.M0(2131750154, null));
            yh5Var.y();
            this.u = yh5Var;
            yh5Var.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
            this.n.addView(this.u, f2i.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
