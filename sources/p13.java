// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p13 extends sz0 {
    public final nz5 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public bnc X1;
    public h4c Y1;
    public final e Z1;
    public final long a2;

    public p13(e eVar, ArrayList arrayList, long j, nz5 nz5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = nz5Var;
        boolean W = gd2.W(O0);
        this.V1 = W;
        this.X1 = (bnc) arrayList2.get(0);
        final byte b = 1;
        this.T1 = arrayList2.size() > 1;
        this.U1 = gd2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 11, context, this), g2i.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(W ? rf6.a0(null, null, 2131742863, new Object[0]) : rf6.a0(null, null, 2131742732, new Object[0]));
        bwe.X(textView, ave.Bi, null);
        int M = pm.M(8.0f);
        int i = ave.xi;
        int v0 = ave.v0(null, i, false);
        int i2 = ave.X5;
        int p = en2.p(ave.v0(null, i2, false), ws7.E1);
        rq9 h0 = ave.h0(M, M, M, M, v0, p, p);
        xve M2 = bwe.M(i);
        xve g = bwe.g(i2, ws7.E1);
        textView.setBackground(h0);
        bwe.j(textView, h0, M2, g, null);
        this.b.addView(textView, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        if (W) {
            z = false;
            a0 = rf6.a0(null, null, 2131742870, new Object[0]);
        } else {
            z = false;
            a0 = rf6.a0(null, null, 2131742749, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        bwe.X(textView2, i, null);
        int M3 = pm.M(8.0f);
        int p2 = en2.p(ave.v0(null, i, z), ws7.E1);
        rq9 h02 = ave.h0(M3, M3, M3, M3, 0, p2, p2);
        xve g2 = bwe.g(i, ws7.E1);
        textView2.setBackground(h02);
        bwe.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: o13
            public final /* synthetic */ p13 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                p13 p13Var = this.b;
                switch (b3) {
                    case 0:
                        p13Var.Y1 = gg7.w1(p13Var.a).n1(z77.G1(p13Var.X1));
                        p13Var.dismiss();
                        break;
                    default:
                        p13Var.Y1 = gg7.w1(p13Var.a).n1(z77.G1(p13Var.X1));
                        p13Var.W1 = true;
                        p13Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: o13
            public final /* synthetic */ p13 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                p13 p13Var = this.b;
                switch (b3) {
                    case 0:
                        p13Var.Y1 = gg7.w1(p13Var.a).n1(z77.G1(p13Var.X1));
                        p13Var.dismiss();
                        break;
                    default:
                        p13Var.Y1 = gg7.w1(p13Var.a).n1(z77.G1(p13Var.X1));
                        p13Var.W1 = true;
                        p13Var.dismiss();
                        break;
                }
            }
        });
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        D();
        S0();
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        return new xc(this, (byte) 4);
    }

    @Override // sy0
    public final void C() {
        super.C();
        h4c h4cVar = this.Y1;
        if (h4cVar != null) {
            this.R1.a(h4cVar, this.S1.size() > 1, this.W1, false);
        }
    }

    @Override // sz0
    public final CharSequence E0() {
        return this.V1 ? rf6.M0(2131744321, null) : rf6.M0(2131744318, null);
    }
}
