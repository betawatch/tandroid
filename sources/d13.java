// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d13 extends nz0 {
    public final boolean R1;
    public final lx5 S1;
    public r2c T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public jgf Y1;
    public final boolean Z1;
    public t1 a2;

    public d13(e eVar, ylc ylcVar, long j, boolean z, lx5 lx5Var) {
        super(eVar, false);
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = lx5Var;
        this.U1 = z;
        Context context = this.b.getContext();
        jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-j));
        boolean z2 = O0 != null && O0.creator;
        this.Z1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131742802, null));
        fwe.X(textView, eve.Bi, this.K0);
        int M = pm.M(8.0f);
        int i = eve.xi;
        int u0 = eve.u0(i, this.K0);
        int i2 = eve.X5;
        int p = im2.p(eve.v0(null, i2, false), jq7.E1);
        km9 h0 = eve.h0(M, M, M, M, u0, p, p);
        bwe M2 = fwe.M(i);
        bwe g = fwe.g(i2, jq7.E1);
        ave aveVar = this.K0;
        textView.setBackground(h0);
        fwe.j(textView, h0, M2, g, aveVar);
        this.b.addView(textView, f2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z2 ? 52 : 0) + 12));
        textView.setOnClickListener(new mc1((Object) this, (Object) ylcVar, (byte) 25));
        if (z2) {
            e61 e61Var = new e61(this.K0, context, false);
            e61Var.setColor(eve.v0(null, eve.l7, false));
            e61Var.d.x(pm.o());
            e61Var.i(md6.M0(2131748436, null), false, true);
            e61Var.setOnClickListener(new mp0(this, context, e61Var, j, (byte) 1));
            this.b.addView(e61Var, f2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, pm.M((z2 ? 52 : 0) + 72));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        D();
        S0();
        jke jkeVar = new jke();
        jkeVar.peer = rd7.w1(this.a).n1(j);
        jkeVar.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(jkeVar, new jg(this, (byte) 16));
    }

    @Override // ny0
    public final void C() {
        r2c r2cVar;
        super.C();
        lx5 lx5Var = this.S1;
        if (lx5Var == null || (r2cVar = this.T1) == null) {
            return;
        }
        lx5Var.a(r2cVar, this.U1, false, true);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new i82(this, (byte) 15), this.K0);
        this.Y1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131743789, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [d13, ny0, nz0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [ny0] */
    public d13(Context context, int i, jke jkeVar, lsd lsdVar, qe9 qe9Var, e53 e53Var) {
        int i2;
        jlb O0;
        d13 nz0Var = new nz0(context, (e) null, false, false, (ave) e53Var);
        nz0Var.R1 = true;
        nz0Var.t1 = 0.126f;
        nz0Var.S1 = null;
        nz0Var.U1 = false;
        long m = pth.m(jkeVar.peer);
        boolean z = qe9Var != null && (m >= 0 || ((O0 = rd7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (qe9Var != null) {
            nz0Var.Z1 = true;
            e61 e61Var = new e61(e53Var, context, true);
            e61Var.i(md6.M0(2131748438, null), false, true);
            nz0Var.b.addView(e61Var, f2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            e61Var.setOnClickListener(new x71(nz0Var, qe9Var, e61Var));
            if (z) {
                e61 e61Var2 = new e61(e53Var, context, false);
                e61Var2.setColor(eve.v0(null, eve.l7, false));
                e61Var2.d.x(pm.o());
                e61Var2.i(md6.M0(2131748436, null), false, true);
                nz0Var = this;
                e61Var2.setOnClickListener(new bg(this, context, i, e53Var, e61Var2, jkeVar, (byte) 3));
                nz0Var.b.addView(e61Var2, f2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        nz0Var.m1.setItemAnimator(wb3Var);
        a89 a89Var = nz0Var.m1;
        int i3 = nz0Var.v0;
        if (nz0Var.Z1) {
            i2 = pm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        a89Var.setPadding(i3, 0, i3, i2);
        nz0Var.D();
        nz0Var.S0();
        nz0Var.V1 = lsdVar.url;
        nz0Var.W1 = lsdVar.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nz0Var.W1);
        nz0Var.X1 = spannableStringBuilder;
        ute uteVar = new ute();
        uteVar.a |= 256;
        uteVar.b = 0;
        uteVar.c = spannableStringBuilder.length();
        nz0Var.X1.setSpan(new vte(uteVar, 0), 0, nz0Var.X1.length(), 0);
        nz0Var.Y1.O(false);
    }
}
