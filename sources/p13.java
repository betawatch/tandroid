// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p13 extends k99 {
    public final /* synthetic */ q13 c;

    public p13(q13 q13Var) {
        this.c = q13Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 3;
    }

    @Override // r99
    public final int b() {
        q13 q13Var = this.c;
        return q13Var.U1 ? q13Var.T1.size() + 3 : q13Var.V1 ? 2 : 1;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        TLObject M0;
        String str;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((xnb) view).setText(gl.F2(gl.O2(sc6.M0(2131743074, null), pqb.L6, 0, new ee2(this, (byte) 19), null), true, gl.M(1.0f), gl.M(1.0f)));
                    return;
                }
                return;
            } else {
                kg5 kg5Var = (kg5) view;
                kg5Var.setTextSize(15.0f);
                kg5Var.setPadding(0, 0, 0, gl.M(2.0f));
                kg5Var.setText(sc6.M0(2131743087, null).replace(":", ""));
                return;
            }
        }
        q13 q13Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) q13Var.T1.get(i - 3);
        long B1 = y57.B1(peer);
        int i3 = q13Var.a;
        if (B1 > 0) {
            M0 = ce7.s1(i3).X1(Long.valueOf(B1));
            str = sc6.M0(2131742993, null);
        } else {
            M0 = ce7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        zd5 zd5Var = (zd5) view;
        zd5Var.e(M0, null, str, i != b() - 1);
        zd5Var.c(peer == q13Var.Y1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        q13 q13Var = this.c;
        if (i == 1) {
            xnb xnbVar = new xnb(context);
            nrb.h(pqb.a7, q13Var.J0, xnbVar);
            xnbVar.setTopPadding(17);
            xnbVar.setBottomPadding(17);
            frameLayout = xnbVar;
        } else if (i == 2) {
            frameLayout = new kg5(context, 22);
        } else if (i != 3) {
            boolean z = q13Var.W1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            m49 m49Var = new m49(context);
            m49Var.setAutoRepeat(true);
            m49Var.f(R.raw.utyan_schedule, ep7.w1, ep7.w1, null);
            m49Var.d();
            u1Var.addView(m49Var, que.t(ep7.w1, ep7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setText(z ? sc6.a0(null, null, 2131744552, new Object[0]) : sc6.a0(null, null, 2131744549, new Object[0]));
            textView.setTextSize(1, 20.0f);
            nrb.X(textView, pqb.G6, null);
            u1Var.addView(textView, que.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            nrb.X(textView2, pqb.j5, null);
            textView2.setText(z ? sc6.a0(null, null, 2131743102, new Object[0]) : sc6.a0(null, null, 2131742977, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, que.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new zd5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new z99(-1, -2));
        return new v89(frameLayout);
    }
}
