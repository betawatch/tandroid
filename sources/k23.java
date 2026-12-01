// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k23 extends sb9 {
    public final /* synthetic */ l23 c;

    public k23(l23 l23Var) {
        this.c = l23Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 3;
    }

    @Override // bc9
    public final int b() {
        l23 l23Var = this.c;
        return l23Var.Q1 ? l23Var.P1.size() + 3 : l23Var.R1 ? 2 : 1;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        TLObject M0;
        String str;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((lqb) view).setText(gl.F2(gl.O2(ve6.M0(2131743074, null), ctb.L6, 0, new od2(this, (byte) 21), null), true, gl.M(1.0f), gl.M(1.0f)));
                    return;
                }
                return;
            } else {
                mi5 mi5Var = (mi5) view;
                mi5Var.setTextSize(15.0f);
                mi5Var.setPadding(0, 0, 0, gl.M(2.0f));
                mi5Var.setText(ve6.M0(2131743087, null).replace(":", ""));
                return;
            }
        }
        l23 l23Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) l23Var.P1.get(i - 3);
        long B1 = a87.B1(peer);
        int i3 = l23Var.a;
        if (B1 > 0) {
            M0 = fg7.s1(i3).X1(Long.valueOf(B1));
            str = ve6.M0(2131742993, null);
        } else {
            M0 = fg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        bg5 bg5Var = (bg5) view;
        bg5Var.e(M0, null, str, i != b() - 1);
        bg5Var.c(peer == l23Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        l23 l23Var = this.c;
        if (i == 1) {
            lqb lqbVar = new lqb(context);
            aub.h(ctb.a7, l23Var.H0, lqbVar);
            lqbVar.setTopPadding(17);
            lqbVar.setBottomPadding(17);
            frameLayout = lqbVar;
        } else if (i == 2) {
            frameLayout = new mi5(context, 22);
        } else if (i != 3) {
            boolean z = l23Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            u69 u69Var = new u69(context);
            u69Var.setAutoRepeat(true);
            u69Var.f(R.raw.utyan_schedule, nr7.w1, nr7.w1, null);
            u69Var.d();
            u1Var.addView(u69Var, uxe.t(nr7.w1, nr7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setText(z ? ve6.a0(null, null, 2131744552, new Object[0]) : ve6.a0(null, null, 2131744549, new Object[0]));
            textView.setTextSize(1, 20.0f);
            aub.X(textView, ctb.G6, null);
            u1Var.addView(textView, uxe.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            aub.X(textView2, ctb.j5, null);
            textView2.setText(z ? ve6.a0(null, null, 2131743102, new Object[0]) : ve6.a0(null, null, 2131742977, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, uxe.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new bg5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new kc9(-1, -2));
        return new db9(frameLayout);
    }
}
