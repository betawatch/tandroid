// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j33 extends rz0 {
    public final l06 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public j33(e eVar, ArrayList arrayList, long j, l06 l06Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = l06Var;
        boolean W = se2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.Q1 = arrayList2.size() > 1;
        this.R1 = se2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new vb((byte) 10, context, this), n0f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setText(W ? fg6.a0(null, null, 2131743049, new Object[0]) : fg6.a0(null, null, 2131742918, new Object[0]));
        qwb.X(textView, svb.Hi, null);
        int M = ul.M(8.0f);
        int i = svb.Di;
        int x0 = svb.x0(null, i, false);
        int i2 = svb.d6;
        int o = qo2.o(svb.x0(null, i2, false), yt7.E1);
        kg0 i0 = svb.i0(M, M, M, M, x0, o, o);
        mwb M2 = qwb.M(i);
        mwb g = qwb.g(i2, yt7.E1);
        textView.setBackground(i0);
        qwb.j(textView, i0, M2, g, null);
        this.b.addView(textView, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        if (W) {
            z = false;
            a0 = fg6.a0(null, null, 2131743056, new Object[0]);
        } else {
            z = false;
            a0 = fg6.a0(null, null, 2131742935, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        qwb.X(textView2, i, null);
        int M3 = ul.M(8.0f);
        int o2 = qo2.o(svb.x0(null, i, z), yt7.E1);
        kg0 i02 = svb.i0(M3, M3, M3, M3, 0, o2, o2);
        mwb g2 = qwb.g(i, yt7.E1);
        textView2.setBackground(i02);
        qwb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: h33
            public final /* synthetic */ j33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                j33 j33Var = this.b;
                switch (b3) {
                    case 0:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.dismiss();
                        break;
                    default:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.T1 = true;
                        j33Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: h33
            public final /* synthetic */ j33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                j33 j33Var = this.b;
                switch (b3) {
                    case 0:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.dismiss();
                        break;
                    default:
                        j33Var.V1 = qh7.s1(j33Var.a).j1(k97.C1(j33Var.U1));
                        j33Var.T1 = true;
                        j33Var.dismiss();
                        break;
                }
            }
        });
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        R0();
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        return new i33(this);
    }

    @Override // qy0
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            this.O1.a(inputPeer, this.P1.size() > 1, this.T1, false);
        }
    }

    @Override // rz0
    public final CharSequence E0() {
        return this.S1 ? fg6.M0(2131744502, null) : fg6.M0(2131744499, null);
    }
}
