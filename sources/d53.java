// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d53 extends an9 {
    public final /* synthetic */ e53 c;

    public d53(e53 e53Var) {
        this.c = e53Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 3;
    }

    @Override // gn9
    public final int b() {
        e53 e53Var = this.c;
        return e53Var.T1 ? e53Var.S1.size() + 3 : e53Var.U1 ? 2 : 1;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        TLObject M0;
        String str;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((r3c) view).setText(cm.H2(cm.Q2(on6.M0(2131742948, null), j6c.F6, 0, new og2(this, (byte) 20), null), true, cm.M(1.0f), cm.M(1.0f)));
                    return;
                }
                return;
            } else {
                qq5 qq5Var = (qq5) view;
                qq5Var.setTextSize(15.0f);
                qq5Var.setPadding(0, 0, 0, cm.M(2.0f));
                qq5Var.setText(on6.M0(2131742961, null).replace(":", ""));
                return;
            }
        }
        e53 e53Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) e53Var.S1.get(i - 3);
        long C1 = ug7.C1(peer);
        int i3 = e53Var.a;
        if (C1 > 0) {
            M0 = ep7.s1(i3).X1(Long.valueOf(C1));
            str = on6.M0(2131742867, null);
        } else {
            M0 = ep7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        fo5 fo5Var = (fo5) view;
        fo5Var.e(M0, null, str, i != b() - 1);
        fo5Var.c(peer == e53Var.X1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        e53 e53Var = this.c;
        if (i == 1) {
            r3c r3cVar = new r3c(context);
            m7c.h(j6c.U6, e53Var.K0, r3cVar);
            r3cVar.setTopPadding(17);
            r3cVar.setBottomPadding(17);
            frameLayout = r3cVar;
        } else if (i == 2) {
            frameLayout = new qq5(context, 22);
        } else if (i != 3) {
            boolean z = e53Var.V1;
            ?? t1Var = new t1((byte) 5, context, false);
            t1Var.setOrientation(1);
            ei9 ei9Var = new ei9(context);
            ei9Var.setAutoRepeat(true);
            ei9Var.f(R.raw.utyan_schedule, v18.w1, v18.w1, null);
            ei9Var.d();
            t1Var.addView(ei9Var, zdf.t(v18.w1, v18.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(cm.o());
            textView.setText(z ? on6.a0(null, null, 2131744427, new Object[0]) : on6.a0(null, null, 2131744424, new Object[0]));
            textView.setTextSize(1, 20.0f);
            m7c.X(textView, j6c.A6, null);
            t1Var.addView(textView, zdf.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            m7c.X(textView2, j6c.d5, null);
            textView2.setText(z ? on6.a0(null, null, 2131742976, new Object[0]) : on6.a0(null, null, 2131742851, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            t1Var.addView(textView2, zdf.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = t1Var;
        } else {
            frameLayout = new fo5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new on9(-1, -2));
        return new lm9(frameLayout);
    }
}
