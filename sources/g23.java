// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g23 extends sz0 {
    public final boolean R1;
    public final nz5 S1;
    public h4c T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public kgf Y1;
    public final boolean Z1;
    public t1 a2;

    public g23(e eVar, bnc bncVar, long j, boolean z, nz5 nz5Var) {
        super(eVar, false);
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = nz5Var;
        this.U1 = z;
        Context context = this.b.getContext();
        iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-j));
        boolean z2 = O0 != null && O0.creator;
        this.Z1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131742864, null));
        bwe.X(textView, ave.Bi, this.K0);
        int M = pm.M(8.0f);
        int i = ave.xi;
        int u0 = ave.u0(i, this.K0);
        int i2 = ave.X5;
        int p = en2.p(ave.v0(null, i2, false), ws7.E1);
        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
        xve M2 = bwe.M(i);
        xve g = bwe.g(i2, ws7.E1);
        wue wueVar = this.K0;
        textView.setBackground(h0);
        bwe.j(textView, h0, M2, g, wueVar);
        this.b.addView(textView, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z2 ? 52 : 0) + 12));
        textView.setOnClickListener(new sc1((Object) this, (Object) bncVar, (byte) 25));
        if (z2) {
            k61 k61Var = new k61(this.K0, context, false);
            k61Var.setColor(ave.v0(null, ave.l7, false));
            k61Var.d.x(pm.o());
            k61Var.i(rf6.M0(2131748436, null), false, true);
            k61Var.setOnClickListener(new pp0(this, context, k61Var, j, (byte) 1));
            this.b.addView(k61Var, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M((z2 ? 52 : 0) + 72));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        D();
        S0();
        bke bkeVar = new bke();
        bkeVar.peer = gg7.w1(this.a).n1(j);
        bkeVar.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(bkeVar, new hg(this, (byte) 16));
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new z82(this, (byte) 15), this.K0);
        this.Y1 = kgfVar;
        return kgfVar;
    }

    @Override // sy0
    public final void C() {
        h4c h4cVar;
        super.C();
        nz5 nz5Var = this.S1;
        if (nz5Var == null || (h4cVar = this.T1) == null) {
            return;
        }
        nz5Var.a(h4cVar, this.U1, false, true);
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(2131743851, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [g23, sy0, sz0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [sy0] */
    public g23(Context context, int i, bke bkeVar, fsd fsdVar, li9 li9Var, j63 j63Var) {
        int i2;
        iqb O0;
        g23 sz0Var = new sz0(context, (e) null, false, false, (wue) j63Var);
        sz0Var.R1 = true;
        sz0Var.t1 = 0.126f;
        sz0Var.S1 = null;
        sz0Var.U1 = false;
        long m = nth.m(bkeVar.peer);
        boolean z = li9Var != null && (m >= 0 || ((O0 = gg7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (li9Var != null) {
            sz0Var.Z1 = true;
            k61 k61Var = new k61(j63Var, context, true);
            k61Var.i(rf6.M0(2131748438, null), false, true);
            sz0Var.b.addView(k61Var, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            k61Var.setOnClickListener(new d81(sz0Var, li9Var, k61Var));
            if (z) {
                k61 k61Var2 = new k61(j63Var, context, false);
                k61Var2.setColor(ave.v0(null, ave.l7, false));
                k61Var2.d.x(pm.o());
                k61Var2.i(rf6.M0(2131748436, null), false, true);
                sz0Var = this;
                k61Var2.setOnClickListener(new bg(this, context, i, j63Var, k61Var2, bkeVar, (byte) 3));
                sz0Var.b.addView(k61Var2, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        sz0Var.m1.setItemAnimator(ad3Var);
        rb9 rb9Var = sz0Var.m1;
        int i3 = sz0Var.v0;
        if (sz0Var.Z1) {
            i2 = pm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        rb9Var.setPadding(i3, 0, i3, i2);
        sz0Var.D();
        sz0Var.S0();
        sz0Var.V1 = fsdVar.url;
        sz0Var.W1 = fsdVar.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sz0Var.W1);
        sz0Var.X1 = spannableStringBuilder;
        qte qteVar = new qte();
        qteVar.a |= 256;
        qteVar.b = 0;
        qteVar.c = spannableStringBuilder.length();
        sz0Var.X1.setSpan(new rte(qteVar, 0), 0, sz0Var.X1.length(), 0);
        sz0Var.Y1.O(false);
    }
}
