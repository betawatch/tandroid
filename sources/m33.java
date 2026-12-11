// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m33 extends xe9 {
    public final /* synthetic */ n33 c;

    public m33(n33 n33Var) {
        this.c = n33Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 3;
    }

    @Override // df9
    public final int b() {
        n33 n33Var = this.c;
        return n33Var.Q1 ? n33Var.P1.size() + 3 : n33Var.R1 ? 2 : 1;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TLObject M0;
        String str;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((rtb) view).setText(am.H2(am.Q2(jh6.M0(2131743001, null), jwb.L6, 0, new je2(this, (byte) 21), null), true, am.M(1.0f), am.M(1.0f)));
                    return;
                }
                return;
            } else {
                yk5 yk5Var = (yk5) view;
                yk5Var.setTextSize(15.0f);
                yk5Var.setPadding(0, 0, 0, am.M(2.0f));
                yk5Var.setText(jh6.M0(2131743014, null).replace(":", ""));
                return;
            }
        }
        n33 n33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) n33Var.P1.get(i - 3);
        long C1 = ca7.C1(peer);
        int i3 = n33Var.a;
        if (C1 > 0) {
            M0 = li7.s1(i3).X1(Long.valueOf(C1));
            str = jh6.M0(2131742920, null);
        } else {
            M0 = li7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        mi5 mi5Var = (mi5) view;
        mi5Var.e(M0, null, str, i != b() - 1);
        mi5Var.c(peer == n33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        n33 n33Var = this.c;
        if (i == 1) {
            rtb rtbVar = new rtb(context);
            hxb.h(jwb.a7, n33Var.H0, rtbVar);
            rtbVar.setTopPadding(17);
            rtbVar.setBottomPadding(17);
            frameLayout = rtbVar;
        } else if (i == 2) {
            frameLayout = new yk5(context, 22);
        } else if (i != 3) {
            boolean z = n33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            ca9 ca9Var = new ca9(context);
            ca9Var.setAutoRepeat(true);
            ca9Var.f(R.raw.utyan_schedule, ru7.w1, ru7.w1, null);
            ca9Var.d();
            u1Var.addView(ca9Var, b1f.t(ru7.w1, ru7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(am.o());
            textView.setText(z ? jh6.a0(null, null, 2131744479, new Object[0]) : jh6.a0(null, null, 2131744476, new Object[0]));
            textView.setTextSize(1, 20.0f);
            hxb.X(textView, jwb.G6, null);
            u1Var.addView(textView, b1f.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            hxb.X(textView2, jwb.j5, null);
            textView2.setText(z ? jh6.a0(null, null, 2131743029, new Object[0]) : jh6.a0(null, null, 2131742904, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, b1f.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new mi5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new lf9(-1, -2));
        return new ie9(frameLayout);
    }
}
