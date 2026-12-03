// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e33 extends lc9 {
    public final /* synthetic */ f33 c;

    public e33(f33 f33Var) {
        this.c = f33Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 3;
    }

    @Override // sc9
    public final int b() {
        f33 f33Var = this.c;
        return f33Var.Q1 ? f33Var.P1.size() + 3 : f33Var.R1 ? 2 : 1;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLObject M0;
        String str;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((grb) view).setText(pl.G2(pl.P2(qf6.M0(2131743066, null), wtb.L6, 0, new ce2(this, (byte) 21), null), true, pl.M(1.0f), pl.M(1.0f)));
                    return;
                }
                return;
            } else {
                hj5 hj5Var = (hj5) view;
                hj5Var.setTextSize(15.0f);
                hj5Var.setPadding(0, 0, 0, pl.M(2.0f));
                hj5Var.setText(qf6.M0(2131743079, null).replace(":", ""));
                return;
            }
        }
        f33 f33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) f33Var.P1.get(i - 3);
        long C1 = u87.C1(peer);
        int i3 = f33Var.a;
        if (C1 > 0) {
            M0 = ah7.s1(i3).X1(Long.valueOf(C1));
            str = qf6.M0(2131742985, null);
        } else {
            M0 = ah7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        wg5 wg5Var = (wg5) view;
        wg5Var.e(M0, null, str, i != b() - 1);
        wg5Var.c(peer == f33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        f33 f33Var = this.c;
        if (i == 1) {
            grb grbVar = new grb(context);
            uub.h(wtb.a7, f33Var.H0, grbVar);
            grbVar.setTopPadding(17);
            grbVar.setBottomPadding(17);
            frameLayout = grbVar;
        } else if (i == 2) {
            frameLayout = new hj5(context, 22);
        } else if (i != 3) {
            boolean z = f33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            o79 o79Var = new o79(context);
            o79Var.setAutoRepeat(true);
            o79Var.f(R.raw.utyan_schedule, es7.w1, es7.w1, null);
            o79Var.d();
            u1Var.addView(o79Var, sye.t(es7.w1, es7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(pl.o());
            textView.setText(z ? qf6.a0(null, null, 2131744544, new Object[0]) : qf6.a0(null, null, 2131744541, new Object[0]));
            textView.setTextSize(1, 20.0f);
            uub.X(textView, wtb.G6, null);
            u1Var.addView(textView, sye.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            uub.X(textView2, wtb.j5, null);
            textView2.setText(z ? qf6.a0(null, null, 2131743094, new Object[0]) : qf6.a0(null, null, 2131742969, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, sye.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new wg5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new bd9(-1, -2));
        return new wb9(frameLayout);
    }
}
