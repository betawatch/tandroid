// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e63 extends tn9 {
    public final /* synthetic */ f63 c;

    public e63(f63 f63Var) {
        this.c = f63Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 3;
    }

    @Override // zn9
    public final int b() {
        f63 f63Var = this.c;
        return f63Var.T1 ? f63Var.S1.size() + 3 : f63Var.U1 ? 2 : 1;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        TLObject O0;
        String str;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((m4c) view).setText(cn.I2(cn.R2(uo6.M0(2131742875, null), d7c.F6, 0, new dd2(this, (byte) 23), null), true, cn.M(1.0f), cn.M(1.0f)));
                    return;
                }
                return;
            } else {
                tr5 tr5Var = (tr5) view;
                tr5Var.setTextSize(15.0f);
                tr5Var.setPadding(0, 0, 0, cn.M(2.0f));
                tr5Var.setText(uo6.M0(2131742888, null).replace(":", ""));
                return;
            }
        }
        f63 f63Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) f63Var.S1.get(i - 3);
        long F1 = qh7.F1(peer);
        int i3 = f63Var.a;
        if (F1 > 0) {
            O0 = cq7.w1(i3).b2(Long.valueOf(F1));
            str = uo6.M0(2131742794, null);
        } else {
            O0 = cq7.w1(i3).O0(Long.valueOf(-F1));
            str = null;
        }
        ip5 ip5Var = (ip5) view;
        ip5Var.e(O0, null, str, i != b() - 1);
        ip5Var.c(peer == f63Var.X1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        f63 f63Var = this.c;
        if (i == 1) {
            m4c m4cVar = new m4c(context);
            f8c.h(d7c.U6, f63Var.K0, m4cVar);
            m4cVar.setTopPadding(17);
            m4cVar.setBottomPadding(17);
            frameLayout = m4cVar;
        } else if (i == 2) {
            frameLayout = new tr5(context, 22);
        } else if (i != 3) {
            boolean z = f63Var.V1;
            ?? t1Var = new t1((byte) 5, context, false);
            t1Var.setOrientation(1);
            yi9 yi9Var = new yi9(context);
            yi9Var.setAutoRepeat(true);
            yi9Var.f(R.raw.utyan_schedule, v28.w1, v28.w1, null);
            yi9Var.d();
            t1Var.addView(yi9Var, eff.t(v28.w1, v28.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setText(z ? uo6.a0(null, null, 2131744356, new Object[0]) : uo6.a0(null, null, 2131744353, new Object[0]));
            textView.setTextSize(1, 20.0f);
            f8c.X(textView, d7c.A6, null);
            t1Var.addView(textView, eff.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            f8c.X(textView2, d7c.d5, null);
            textView2.setText(z ? uo6.a0(null, null, 2131742903, new Object[0]) : uo6.a0(null, null, 2131742778, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            t1Var.addView(textView2, eff.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = t1Var;
        } else {
            frameLayout = new ip5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new ho9(-1, -2));
        return new en9(frameLayout);
    }
}
