// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e33 extends lz0 {
    public final vz5 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public e33(e eVar, ArrayList arrayList, long j, vz5 vz5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat M0 = yg7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = vz5Var;
        boolean W = ne2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.Q1 = arrayList2.size() > 1;
        this.R1 = ne2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new tb((byte) 10, context, this), sye.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setText(W ? of6.a0(null, null, 2131743093, new Object[0]) : of6.a0(null, null, 2131742962, new Object[0]));
        uub.X(textView, wtb.Ji, null);
        int M = ol.M(8.0f);
        int i = wtb.Fi;
        int w0 = wtb.w0(null, i, false);
        int i2 = wtb.d6;
        int o = lo2.o(wtb.w0(null, i2, false), ds7.E1);
        eg0 i0 = wtb.i0(M, M, M, M, w0, o, o);
        qub M2 = uub.M(i);
        qub g = uub.g(i2, ds7.E1);
        textView.setBackground(i0);
        uub.j(textView, i0, M2, g, null);
        this.b.addView(textView, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        if (W) {
            z = false;
            a0 = of6.a0(null, null, 2131743100, new Object[0]);
        } else {
            z = false;
            a0 = of6.a0(null, null, 2131742979, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        uub.X(textView2, i, null);
        int M3 = ol.M(8.0f);
        int o2 = lo2.o(wtb.w0(null, i, z), ds7.E1);
        eg0 i02 = wtb.i0(M3, M3, M3, M3, 0, o2, o2);
        qub g2 = uub.g(i, ds7.E1);
        textView2.setBackground(i02);
        uub.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: c33
            public final /* synthetic */ e33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                e33 e33Var = this.b;
                switch (b3) {
                    case 0:
                        e33Var.V1 = yg7.s1(e33Var.a).j1(s87.B1(e33Var.U1));
                        e33Var.dismiss();
                        break;
                    default:
                        e33Var.V1 = yg7.s1(e33Var.a).j1(s87.B1(e33Var.U1));
                        e33Var.T1 = true;
                        e33Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: c33
            public final /* synthetic */ e33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                e33 e33Var = this.b;
                switch (b3) {
                    case 0:
                        e33Var.V1 = yg7.s1(e33Var.a).j1(s87.B1(e33Var.U1));
                        e33Var.dismiss();
                        break;
                    default:
                        e33Var.V1 = yg7.s1(e33Var.a).j1(s87.B1(e33Var.U1));
                        e33Var.T1 = true;
                        e33Var.dismiss();
                        break;
                }
            }
        });
        lc9 lc9Var = this.j1;
        int i3 = this.s0;
        lc9Var.setPadding(i3, 0, i3, ol.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        R0();
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        return new d33(this);
    }

    @Override // ky0
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            this.O1.a(inputPeer, this.P1.size() > 1, this.T1, false);
        }
    }

    @Override // lz0
    public final CharSequence E0() {
        return this.S1 ? of6.M0(2131744546, null) : of6.M0(2131744543, null);
    }
}
