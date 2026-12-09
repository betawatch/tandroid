// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o33 extends gf9 {
    public final /* synthetic */ p33 c;

    public o33(p33 p33Var) {
        this.c = p33Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 3;
    }

    @Override // mf9
    public final int b() {
        p33 p33Var = this.c;
        return p33Var.Q1 ? p33Var.P1.size() + 3 : p33Var.R1 ? 2 : 1;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        TLObject M0;
        String str;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((wtb) view).setText(bm.H2(bm.Q2(kh6.M0(2131743015, null), nwb.L6, 0, new ab2(this, (byte) 23), null), true, bm.M(1.0f), bm.M(1.0f)));
                    return;
                }
                return;
            } else {
                zk5 zk5Var = (zk5) view;
                zk5Var.setTextSize(15.0f);
                zk5Var.setPadding(0, 0, 0, bm.M(2.0f));
                zk5Var.setText(kh6.M0(2131743028, null).replace(":", ""));
                return;
            }
        }
        p33 p33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) p33Var.P1.get(i - 3);
        long C1 = pa7.C1(peer);
        int i3 = p33Var.a;
        if (C1 > 0) {
            M0 = xi7.s1(i3).X1(Long.valueOf(C1));
            str = kh6.M0(2131742934, null);
        } else {
            M0 = xi7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        ni5 ni5Var = (ni5) view;
        ni5Var.e(M0, null, str, i != b() - 1);
        ni5Var.c(peer == p33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        p33 p33Var = this.c;
        if (i == 1) {
            wtb wtbVar = new wtb(context);
            lxb.h(nwb.a7, p33Var.H0, wtbVar);
            wtbVar.setTopPadding(17);
            wtbVar.setBottomPadding(17);
            frameLayout = wtbVar;
        } else if (i == 2) {
            frameLayout = new zk5(context, 22);
        } else if (i != 3) {
            boolean z = p33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            la9 la9Var = new la9(context);
            la9Var.setAutoRepeat(true);
            la9Var.f(R.raw.utyan_schedule, dv7.w1, dv7.w1, null);
            la9Var.d();
            u1Var.addView(la9Var, k1f.t(dv7.w1, dv7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setText(z ? kh6.a0(null, null, 2131744493, new Object[0]) : kh6.a0(null, null, 2131744490, new Object[0]));
            textView.setTextSize(1, 20.0f);
            lxb.X(textView, nwb.G6, null);
            u1Var.addView(textView, k1f.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            lxb.X(textView2, nwb.j5, null);
            textView2.setText(z ? kh6.a0(null, null, 2131743043, new Object[0]) : kh6.a0(null, null, 2131742918, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, k1f.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new ni5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new uf9(-1, -2));
        return new re9(frameLayout);
    }
}
