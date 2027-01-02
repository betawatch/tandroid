// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m03 extends nz0 {
    public final lx5 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public ylc X1;
    public r2c Y1;
    public final e Z1;
    public final long a2;

    public m03(e eVar, ArrayList arrayList, long j, lx5 lx5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = lx5Var;
        boolean W = lc2.W(O0);
        this.V1 = W;
        this.X1 = (ylc) arrayList2.get(0);
        final byte b = 1;
        this.T1 = arrayList2.size() > 1;
        this.U1 = lc2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 11, context, this), f2i.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(W ? md6.a0(null, null, 2131742801, new Object[0]) : md6.a0(null, null, 2131742670, new Object[0]));
        fwe.X(textView, eve.Bi, null);
        int M = pm.M(8.0f);
        int i = eve.xi;
        int v0 = eve.v0(null, i, false);
        int i2 = eve.X5;
        int p = im2.p(eve.v0(null, i2, false), jq7.E1);
        km9 h0 = eve.h0(M, M, M, M, v0, p, p);
        bwe M2 = fwe.M(i);
        bwe g = fwe.g(i2, jq7.E1);
        textView.setBackground(h0);
        fwe.j(textView, h0, M2, g, null);
        this.b.addView(textView, f2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        if (W) {
            z = false;
            a0 = md6.a0(null, null, 2131742808, new Object[0]);
        } else {
            z = false;
            a0 = md6.a0(null, null, 2131742687, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        fwe.X(textView2, i, null);
        int M3 = pm.M(8.0f);
        int p2 = im2.p(eve.v0(null, i, z), jq7.E1);
        km9 h02 = eve.h0(M3, M3, M3, M3, 0, p2, p2);
        bwe g2 = fwe.g(i, jq7.E1);
        textView2.setBackground(h02);
        fwe.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, f2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: l03
            public final /* synthetic */ m03 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                m03 m03Var = this.b;
                switch (b3) {
                    case 0:
                        m03Var.Y1 = rd7.w1(m03Var.a).n1(n57.G1(m03Var.X1));
                        m03Var.dismiss();
                        break;
                    default:
                        m03Var.Y1 = rd7.w1(m03Var.a).n1(n57.G1(m03Var.X1));
                        m03Var.W1 = true;
                        m03Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: l03
            public final /* synthetic */ m03 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m03 m03Var = this.b;
                switch (b3) {
                    case 0:
                        m03Var.Y1 = rd7.w1(m03Var.a).n1(n57.G1(m03Var.X1));
                        m03Var.dismiss();
                        break;
                    default:
                        m03Var.Y1 = rd7.w1(m03Var.a).n1(n57.G1(m03Var.X1));
                        m03Var.W1 = true;
                        m03Var.dismiss();
                        break;
                }
            }
        });
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, pm.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        D();
        S0();
    }

    @Override // ny0
    public final void C() {
        super.C();
        r2c r2cVar = this.Y1;
        if (r2cVar != null) {
            this.R1.a(r2cVar, this.S1.size() > 1, this.W1, false);
        }
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        return new xc(this, (byte) 5);
    }

    @Override // nz0
    public final CharSequence F0() {
        return this.V1 ? md6.M0(2131744311, null) : md6.M0(2131744308, null);
    }
}
