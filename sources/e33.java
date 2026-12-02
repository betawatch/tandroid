// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e33 extends lz0 {
    public final wz5 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public e33(e eVar, ArrayList arrayList, long j, wz5 wz5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat M0 = zg7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = wz5Var;
        boolean W = ne2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.Q1 = arrayList2.size() > 1;
        this.R1 = ne2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new tb((byte) 10, context, this), tye.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setText(W ? pf6.a0(null, null, 2131743093, new Object[0]) : pf6.a0(null, null, 2131742962, new Object[0]));
        vub.X(textView, xtb.Ji, null);
        int M = ol.M(8.0f);
        int i = xtb.Fi;
        int w0 = xtb.w0(null, i, false);
        int i2 = xtb.d6;
        int o = lo2.o(xtb.w0(null, i2, false), es7.E1);
        eg0 i0 = xtb.i0(M, M, M, M, w0, o, o);
        rub M2 = vub.M(i);
        rub g = vub.g(i2, es7.E1);
        textView.setBackground(i0);
        vub.j(textView, i0, M2, g, null);
        this.b.addView(textView, tye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        if (W) {
            z = false;
            a0 = pf6.a0(null, null, 2131743100, new Object[0]);
        } else {
            z = false;
            a0 = pf6.a0(null, null, 2131742979, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        vub.X(textView2, i, null);
        int M3 = ol.M(8.0f);
        int o2 = lo2.o(xtb.w0(null, i, z), es7.E1);
        eg0 i02 = xtb.i0(M3, M3, M3, M3, 0, o2, o2);
        rub g2 = vub.g(i, es7.E1);
        textView2.setBackground(i02);
        vub.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, tye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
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
                        e33Var.V1 = zg7.s1(e33Var.a).j1(t87.B1(e33Var.U1));
                        e33Var.dismiss();
                        break;
                    default:
                        e33Var.V1 = zg7.s1(e33Var.a).j1(t87.B1(e33Var.U1));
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
                        e33Var.V1 = zg7.s1(e33Var.a).j1(t87.B1(e33Var.U1));
                        e33Var.dismiss();
                        break;
                    default:
                        e33Var.V1 = zg7.s1(e33Var.a).j1(t87.B1(e33Var.U1));
                        e33Var.T1 = true;
                        e33Var.dismiss();
                        break;
                }
            }
        });
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, ol.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        R0();
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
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
        return this.S1 ? pf6.M0(2131744546, null) : pf6.M0(2131744543, null);
    }
}
