// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f33 extends mz0 {
    public final xz5 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public f33(e eVar, ArrayList arrayList, long j, xz5 xz5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = xz5Var;
        boolean W = oe2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.Q1 = arrayList2.size() > 1;
        this.R1 = oe2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new tb((byte) 10, context, this), sye.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setText(W ? qf6.a0(null, null, 2131743090, new Object[0]) : qf6.a0(null, null, 2131742959, new Object[0]));
        uub.X(textView, wtb.Ji, null);
        int M = pl.M(8.0f);
        int i = wtb.Fi;
        int w0 = wtb.w0(null, i, false);
        int i2 = wtb.d6;
        int o = mo2.o(wtb.w0(null, i2, false), es7.E1);
        fg0 i0 = wtb.i0(M, M, M, M, w0, o, o);
        qub M2 = uub.M(i);
        qub g = uub.g(i2, es7.E1);
        textView.setBackground(i0);
        uub.j(textView, i0, M2, g, null);
        this.b.addView(textView, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        if (W) {
            z = false;
            a0 = qf6.a0(null, null, 2131743097, new Object[0]);
        } else {
            z = false;
            a0 = qf6.a0(null, null, 2131742976, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        uub.X(textView2, i, null);
        int M3 = pl.M(8.0f);
        int o2 = mo2.o(wtb.w0(null, i, z), es7.E1);
        fg0 i02 = wtb.i0(M3, M3, M3, M3, 0, o2, o2);
        qub g2 = uub.g(i, es7.E1);
        textView2.setBackground(i02);
        uub.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: d33
            public final /* synthetic */ f33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                f33 f33Var = this.b;
                switch (b3) {
                    case 0:
                        f33Var.V1 = ah7.s1(f33Var.a).j1(u87.C1(f33Var.U1));
                        f33Var.dismiss();
                        break;
                    default:
                        f33Var.V1 = ah7.s1(f33Var.a).j1(u87.C1(f33Var.U1));
                        f33Var.T1 = true;
                        f33Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: d33
            public final /* synthetic */ f33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                f33 f33Var = this.b;
                switch (b3) {
                    case 0:
                        f33Var.V1 = ah7.s1(f33Var.a).j1(u87.C1(f33Var.U1));
                        f33Var.dismiss();
                        break;
                    default:
                        f33Var.V1 = ah7.s1(f33Var.a).j1(u87.C1(f33Var.U1));
                        f33Var.T1 = true;
                        f33Var.dismiss();
                        break;
                }
            }
        });
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, pl.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        R0();
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        return new e33(this);
    }

    @Override // ly0
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            this.O1.a(inputPeer, this.P1.size() > 1, this.T1, false);
        }
    }

    @Override // mz0
    public final CharSequence E0() {
        return this.S1 ? qf6.M0(2131744543, null) : qf6.M0(2131744540, null);
    }
}
