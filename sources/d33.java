// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d33 extends kc9 {
    public final /* synthetic */ e33 c;

    public d33(e33 e33Var) {
        this.c = e33Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 3;
    }

    @Override // rc9
    public final int b() {
        e33 e33Var = this.c;
        return e33Var.Q1 ? e33Var.P1.size() + 3 : e33Var.R1 ? 2 : 1;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        TLObject M0;
        String str;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((frb) view).setText(ol.F2(ol.O2(of6.M0(2131743068, null), wtb.L6, 0, new be2(this, (byte) 21), null), true, ol.M(1.0f), ol.M(1.0f)));
                    return;
                }
                return;
            } else {
                fj5 fj5Var = (fj5) view;
                fj5Var.setTextSize(15.0f);
                fj5Var.setPadding(0, 0, 0, ol.M(2.0f));
                fj5Var.setText(of6.M0(2131743081, null).replace(":", ""));
                return;
            }
        }
        e33 e33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) e33Var.P1.get(i - 3);
        long B1 = s87.B1(peer);
        int i3 = e33Var.a;
        if (B1 > 0) {
            M0 = yg7.s1(i3).X1(Long.valueOf(B1));
            str = of6.M0(2131742987, null);
        } else {
            M0 = yg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        ug5 ug5Var = (ug5) view;
        ug5Var.e(M0, null, str, i != b() - 1);
        ug5Var.c(peer == e33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        e33 e33Var = this.c;
        if (i == 1) {
            frb frbVar = new frb(context);
            uub.h(wtb.a7, e33Var.H0, frbVar);
            frbVar.setTopPadding(17);
            frbVar.setBottomPadding(17);
            frameLayout = frbVar;
        } else if (i == 2) {
            frameLayout = new fj5(context, 22);
        } else if (i != 3) {
            boolean z = e33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            n79 n79Var = new n79(context);
            n79Var.setAutoRepeat(true);
            n79Var.f(R.raw.utyan_schedule, ds7.w1, ds7.w1, null);
            n79Var.d();
            u1Var.addView(n79Var, sye.t(ds7.w1, ds7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(ol.o());
            textView.setText(z ? of6.a0(null, null, 2131744546, new Object[0]) : of6.a0(null, null, 2131744543, new Object[0]));
            textView.setTextSize(1, 20.0f);
            uub.X(textView, wtb.G6, null);
            u1Var.addView(textView, sye.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            uub.X(textView2, wtb.j5, null);
            textView2.setText(z ? of6.a0(null, null, 2131743096, new Object[0]) : of6.a0(null, null, 2131742971, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, sye.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new ug5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new ad9(-1, -2));
        return new vb9(frameLayout);
    }
}
