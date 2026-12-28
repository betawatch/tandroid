// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c33 extends d01 {
    public final x26 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public cic X1;
    public p5c Y1;
    public final e Z1;
    public final long a2;

    public c33(e eVar, ArrayList arrayList, long j, x26 x26Var) {
        super(eVar, false);
        boolean z;
        String a0;
        tub O0 = gj7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = x26Var;
        boolean W = pe2.W(O0);
        this.V1 = W;
        this.X1 = (cic) arrayList2.get(0);
        final byte b = 1;
        this.T1 = arrayList2.size() > 1;
        this.U1 = pe2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new ub((byte) 10, context, this), nqh.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setText(W ? ki6.a0(null, null, 2131742900, new Object[0]) : ki6.a0(null, null, 2131742769, new Object[0]));
        cke.X(textView, aje.Bi, null);
        int M = nm.M(8.0f);
        int i = aje.xi;
        int v0 = aje.v0(null, i, false);
        int i2 = aje.X5;
        int p = ro2.p(aje.v0(null, i2, false), yv7.E1);
        wu9 h0 = aje.h0(M, M, M, M, v0, p, p);
        yje M2 = cke.M(i);
        yje g = cke.g(i2, yv7.E1);
        textView.setBackground(h0);
        cke.j(textView, h0, M2, g, null);
        this.b.addView(textView, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        if (W) {
            z = false;
            a0 = ki6.a0(null, null, 2131742907, new Object[0]);
        } else {
            z = false;
            a0 = ki6.a0(null, null, 2131742786, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        cke.X(textView2, i, null);
        int M3 = nm.M(8.0f);
        int p2 = ro2.p(aje.v0(null, i, z), yv7.E1);
        wu9 h02 = aje.h0(M3, M3, M3, M3, 0, p2, p2);
        yje g2 = cke.g(i, yv7.E1);
        textView2.setBackground(h02);
        cke.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: b33
            public final /* synthetic */ c33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                c33 c33Var = this.b;
                switch (b3) {
                    case 0:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.dismiss();
                        break;
                    default:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.W1 = true;
                        c33Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: b33
            public final /* synthetic */ c33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                c33 c33Var = this.b;
                switch (b3) {
                    case 0:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.dismiss();
                        break;
                    default:
                        c33Var.Y1 = gj7.w1(c33Var.a).n1(xa7.G1(c33Var.X1));
                        c33Var.W1 = true;
                        c33Var.dismiss();
                        break;
                }
            }
        });
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        D();
        S0();
    }

    @Override // dz0
    public final void C() {
        super.C();
        p5c p5cVar = this.Y1;
        if (p5cVar != null) {
            this.R1.a(p5cVar, this.S1.size() > 1, this.W1, false);
        }
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 4);
    }

    @Override // d01
    public final CharSequence F0() {
        return this.V1 ? ki6.M0(2131744356, null) : ki6.M0(2131744353, null);
    }
}
