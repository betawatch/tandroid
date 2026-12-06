// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i33 extends be9 {
    public final /* synthetic */ j33 c;

    public i33(j33 j33Var) {
        this.c = j33Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 3;
    }

    @Override // ie9
    public final int b() {
        j33 j33Var = this.c;
        return j33Var.Q1 ? j33Var.P1.size() + 3 : j33Var.R1 ? 2 : 1;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        TLObject M0;
        String str;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((atb) view).setText(ul.G2(ul.P2(fg6.M0(2131743024, null), svb.L6, 0, new ge2(this, (byte) 21), null), true, ul.M(1.0f), ul.M(1.0f)));
                    return;
                }
                return;
            } else {
                vj5 vj5Var = (vj5) view;
                vj5Var.setTextSize(15.0f);
                vj5Var.setPadding(0, 0, 0, ul.M(2.0f));
                vj5Var.setText(fg6.M0(2131743037, null).replace(":", ""));
                return;
            }
        }
        j33 j33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) j33Var.P1.get(i - 3);
        long C1 = k97.C1(peer);
        int i3 = j33Var.a;
        if (C1 > 0) {
            M0 = qh7.s1(i3).X1(Long.valueOf(C1));
            str = fg6.M0(2131742943, null);
        } else {
            M0 = qh7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        jh5 jh5Var = (jh5) view;
        jh5Var.e(M0, null, str, i != b() - 1);
        jh5Var.c(peer == j33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        j33 j33Var = this.c;
        if (i == 1) {
            atb atbVar = new atb(context);
            qwb.h(svb.a7, j33Var.H0, atbVar);
            atbVar.setTopPadding(17);
            atbVar.setBottomPadding(17);
            frameLayout = atbVar;
        } else if (i == 2) {
            frameLayout = new vj5(context, 22);
        } else if (i != 3) {
            boolean z = j33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            g99 g99Var = new g99(context);
            g99Var.setAutoRepeat(true);
            g99Var.f(R.raw.utyan_schedule, yt7.w1, yt7.w1, null);
            g99Var.d();
            u1Var.addView(g99Var, n0f.t(yt7.w1, yt7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(ul.o());
            textView.setText(z ? fg6.a0(null, null, 2131744502, new Object[0]) : fg6.a0(null, null, 2131744499, new Object[0]));
            textView.setTextSize(1, 20.0f);
            qwb.X(textView, svb.G6, null);
            u1Var.addView(textView, n0f.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            qwb.X(textView2, svb.j5, null);
            textView2.setText(z ? fg6.a0(null, null, 2131743052, new Object[0]) : fg6.a0(null, null, 2131742927, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, n0f.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new jh5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new qe9(-1, -2));
        return new md9(frameLayout);
    }
}
