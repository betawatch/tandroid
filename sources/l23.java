// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l23 extends zy0 {
    public final cz5 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public l23(e eVar, ArrayList arrayList, long j, cz5 cz5Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = cz5Var;
        boolean W = ae2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.Q1 = arrayList2.size() > 1;
        this.R1 = ae2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new sb((byte) 10, context, this), uxe.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setText(W ? ve6.a0(null, null, 2131743099, new Object[0]) : ve6.a0(null, null, 2131742968, new Object[0]));
        aub.X(textView, ctb.Ji, null);
        int M = gl.M(8.0f);
        int i = ctb.Fi;
        int w0 = ctb.w0(null, i, false);
        int i2 = ctb.d6;
        int o = yn2.o(ctb.w0(null, i2, false), nr7.E1);
        rf0 i0 = ctb.i0(M, M, M, M, w0, o, o);
        wtb M2 = aub.M(i);
        wtb g = aub.g(i2, nr7.E1);
        textView.setBackground(i0);
        aub.j(textView, i0, M2, g, null);
        this.b.addView(textView, uxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        if (W) {
            z = false;
            a0 = ve6.a0(null, null, 2131743106, new Object[0]);
        } else {
            z = false;
            a0 = ve6.a0(null, null, 2131742985, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        aub.X(textView2, i, null);
        int M3 = gl.M(8.0f);
        int o2 = yn2.o(ctb.w0(null, i, z), nr7.E1);
        rf0 i02 = ctb.i0(M3, M3, M3, M3, 0, o2, o2);
        wtb g2 = aub.g(i, nr7.E1);
        textView2.setBackground(i02);
        aub.j(textView2, i02, null, g2, null);
        this.b.addView(textView2, uxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: j23
            public final /* synthetic */ l23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                l23 l23Var = this.b;
                switch (b3) {
                    case 0:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(a87.B1(l23Var.U1));
                        l23Var.dismiss();
                        break;
                    default:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(a87.B1(l23Var.U1));
                        l23Var.T1 = true;
                        l23Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: j23
            public final /* synthetic */ l23 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                l23 l23Var = this.b;
                switch (b3) {
                    case 0:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(a87.B1(l23Var.U1));
                        l23Var.dismiss();
                        break;
                    default:
                        l23Var.V1 = fg7.s1(l23Var.a).j1(a87.B1(l23Var.U1));
                        l23Var.T1 = true;
                        l23Var.dismiss();
                        break;
                }
            }
        });
        tb9 tb9Var = this.j1;
        int i3 = this.s0;
        tb9Var.setPadding(i3, 0, i3, gl.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        G();
        R0();
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        return new k23(this);
    }

    @Override // zy0
    public final CharSequence E0() {
        return this.S1 ? ve6.M0(2131744552, null) : ve6.M0(2131744549, null);
    }

    @Override // yx0
    public final void F() {
        super.F();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            this.O1.a(inputPeer, this.P1.size() > 1, this.T1, false);
        }
    }
}
