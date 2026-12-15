// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a43 extends wz0 {
    public final j26 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public a43(e eVar, ArrayList arrayList, long j, j26 j26Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat M0 = ij7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = j26Var;
        boolean W = bf2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.Q1 = arrayList2.size() > 1;
        this.R1 = bf2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), x2f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(W ? fi6.a0(null, null, 2131743009, new Object[0]) : fi6.a0(null, null, 2131742878, new Object[0]));
        xyb.X(textView, vxb.Bi, null);
        int M = bm.M(8.0f);
        int i = vxb.xi;
        int v0 = vxb.v0(null, i, false);
        int i2 = vxb.X5;
        int o = hp2.o(vxb.v0(null, i2, false), ov7.E1);
        tv9 g0 = vxb.g0(M, M, M, M, v0, o, o);
        tyb M2 = xyb.M(i);
        tyb g = xyb.g(i2, ov7.E1);
        textView.setBackground(g0);
        xyb.j(textView, g0, M2, g, null);
        this.b.addView(textView, x2f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        if (W) {
            z = false;
            a0 = fi6.a0(null, null, 2131743016, new Object[0]);
        } else {
            z = false;
            a0 = fi6.a0(null, null, 2131742895, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        xyb.X(textView2, i, null);
        int M3 = bm.M(8.0f);
        int o2 = hp2.o(vxb.v0(null, i, z), ov7.E1);
        tv9 g02 = vxb.g0(M3, M3, M3, M3, 0, o2, o2);
        tyb g2 = xyb.g(i, ov7.E1);
        textView2.setBackground(g02);
        xyb.j(textView2, g02, null, g2, null);
        this.b.addView(textView2, x2f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: y33
            public final /* synthetic */ a43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a43 a43Var = this.b;
                switch (b3) {
                    case 0:
                        a43Var.V1 = ij7.s1(a43Var.a).j1(xa7.C1(a43Var.U1));
                        a43Var.dismiss();
                        break;
                    default:
                        a43Var.V1 = ij7.s1(a43Var.a).j1(xa7.C1(a43Var.U1));
                        a43Var.T1 = true;
                        a43Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: y33
            public final /* synthetic */ a43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a43 a43Var = this.b;
                switch (b3) {
                    case 0:
                        a43Var.V1 = ij7.s1(a43Var.a).j1(xa7.C1(a43Var.U1));
                        a43Var.dismiss();
                        break;
                    default:
                        a43Var.V1 = ij7.s1(a43Var.a).j1(xa7.C1(a43Var.U1));
                        a43Var.T1 = true;
                        a43Var.dismiss();
                        break;
                }
            }
        });
        ag9 ag9Var = this.j1;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, bm.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        G();
        R0();
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        return new z33(this);
    }

    @Override // vy0
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            this.O1.a(inputPeer, this.P1.size() > 1, this.T1, false);
        }
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.S1 ? fi6.M0(2131744463, null) : fi6.M0(2131744460, null);
    }
}
