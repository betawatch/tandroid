// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p33 extends wz0 {
    public final p16 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public p33(e eVar, ArrayList arrayList, long j, p16 p16Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = p16Var;
        boolean W = we2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.Q1 = arrayList2.size() > 1;
        this.R1 = we2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), k1f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(W ? kh6.a0(null, null, 2131743040, new Object[0]) : kh6.a0(null, null, 2131742909, new Object[0]));
        lxb.X(textView, nwb.Hi, null);
        int M = bm.M(8.0f);
        int i = nwb.Di;
        int x0 = nwb.x0(null, i, false);
        int i2 = nwb.d6;
        int o = vo2.o(nwb.x0(null, i2, false), dv7.E1);
        pg0 i0 = nwb.i0(M, M, M, M, x0, o, o);
        hxb M2 = lxb.M(i);
        hxb g = lxb.g(i2, dv7.E1);
        textView.setBackground(i0);
        lxb.j(textView, i0, M2, g, null);
        this.b.addView(textView, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        if (W) {
            z = false;
            a0 = kh6.a0(null, null, 2131743047, new Object[0]);
        } else {
            z = false;
            a0 = kh6.a0(null, null, 2131742926, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        lxb.X(textView2, i, null);
        int M3 = bm.M(8.0f);
        int o2 = vo2.o(nwb.x0(null, i, z), dv7.E1);
        pg0 i02 = nwb.i0(M3, M3, M3, M3, 0, o2, o2);
        hxb g2 = lxb.g(i, dv7.E1);
        textView2.setBackground(i02);
        lxb.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: n33
            public final /* synthetic */ p33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                p33 p33Var = this.b;
                switch (b3) {
                    case 0:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.dismiss();
                        break;
                    default:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.T1 = true;
                        p33Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n33
            public final /* synthetic */ p33 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                p33 p33Var = this.b;
                switch (b3) {
                    case 0:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.dismiss();
                        break;
                    default:
                        p33Var.V1 = xi7.s1(p33Var.a).j1(pa7.C1(p33Var.U1));
                        p33Var.T1 = true;
                        p33Var.dismiss();
                        break;
                }
            }
        });
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, bm.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        G();
        R0();
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        return new o33(this);
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.S1 ? kh6.M0(2131744493, null) : kh6.M0(2131744490, null);
    }

    @Override // vy0
    public final void F() {
        super.F();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            this.O1.a(inputPeer, this.P1.size() > 1, this.T1, false);
        }
    }
}
