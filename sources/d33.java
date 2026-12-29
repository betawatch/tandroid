// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d33 extends d01 {
    public final y26 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public ukc X1;
    public g8c Y1;
    public final e Z1;
    public final long a2;

    public d33(e eVar, ArrayList arrayList, long j, y26 y26Var) {
        super(eVar, false);
        boolean z;
        String a0;
        bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = y26Var;
        boolean W = qe2.W(O0);
        this.V1 = W;
        this.X1 = (ukc) arrayList2.get(0);
        final byte b = 1;
        this.T1 = arrayList2.size() > 1;
        this.U1 = qe2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new ub((byte) 10, context, this), euh.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setText(W ? fj6.a0(null, null, 2131742865, new Object[0]) : fj6.a0(null, null, 2131742734, new Object[0]));
        ane.X(textView, yle.Bi, null);
        int M = nm.M(8.0f);
        int i = yle.xi;
        int v0 = yle.v0(null, i, false);
        int i2 = yle.X5;
        int p = so2.p(yle.v0(null, i2, false), ex7.E1);
        qw9 h0 = yle.h0(M, M, M, M, v0, p, p);
        wme M2 = ane.M(i);
        wme g = ane.g(i2, ex7.E1);
        textView.setBackground(h0);
        ane.j(textView, h0, M2, g, null);
        this.b.addView(textView, euh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        if (W) {
            z = false;
            a0 = fj6.a0(null, null, 2131742872, new Object[0]);
        } else {
            z = false;
            a0 = fj6.a0(null, null, 2131742751, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        ane.X(textView2, i, null);
        int M3 = nm.M(8.0f);
        int p2 = so2.p(yle.v0(null, i, z), ex7.E1);
        qw9 h02 = yle.h0(M3, M3, M3, M3, 0, p2, p2);
        wme g2 = ane.g(i, ex7.E1);
        textView2.setBackground(h02);
        ane.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, euh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: c33
            public final /* synthetic */ d33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                d33 d33Var = this.b;
                switch (b3) {
                    case 0:
                        d33Var.Y1 = mk7.w1(d33Var.a).n1(dc7.G1(d33Var.X1));
                        d33Var.dismiss();
                        break;
                    default:
                        d33Var.Y1 = mk7.w1(d33Var.a).n1(dc7.G1(d33Var.X1));
                        d33Var.W1 = true;
                        d33Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: c33
            public final /* synthetic */ d33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                d33 d33Var = this.b;
                switch (b3) {
                    case 0:
                        d33Var.Y1 = mk7.w1(d33Var.a).n1(dc7.G1(d33Var.X1));
                        d33Var.dismiss();
                        break;
                    default:
                        d33Var.Y1 = mk7.w1(d33Var.a).n1(dc7.G1(d33Var.X1));
                        d33Var.W1 = true;
                        d33Var.dismiss();
                        break;
                }
            }
        });
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, nm.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        D();
        S0();
    }

    @Override // dz0
    public final void C() {
        super.C();
        g8c g8cVar = this.Y1;
        if (g8cVar != null) {
            this.R1.a(g8cVar, this.S1.size() > 1, this.W1, false);
        }
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        return new vc(this, (byte) 4);
    }

    @Override // d01
    public final CharSequence F0() {
        return this.V1 ? fj6.M0(2131744323, null) : fj6.M0(2131744320, null);
    }
}
