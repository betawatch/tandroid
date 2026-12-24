// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v33 extends ai9 {
    public final /* synthetic */ w33 c;

    public v33(w33 w33Var) {
        this.c = w33Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 3;
    }

    @Override // gi9
    public final int b() {
        w33 w33Var = this.c;
        return w33Var.Q1 ? w33Var.P1.size() + 3 : w33Var.R1 ? 2 : 1;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLObject M0;
        String str;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((wxb) view).setText(bm.I2(bm.R2(wi6.M0(2131742903, null), p0c.F6, 0, new pe2(this, (byte) 21), null), true, bm.M(1.0f), bm.M(1.0f)));
                    return;
                }
                return;
            } else {
                jm5 jm5Var = (jm5) view;
                jm5Var.setTextSize(15.0f);
                jm5Var.setPadding(0, 0, 0, bm.M(2.0f));
                jm5Var.setText(wi6.M0(2131742916, null).replace(":", ""));
                return;
            }
        }
        w33 w33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) w33Var.P1.get(i - 3);
        long F1 = fc7.F1(peer);
        int i3 = w33Var.a;
        if (F1 > 0) {
            M0 = pk7.u1(i3).Z1(Long.valueOf(F1));
            str = wi6.M0(2131742822, null);
        } else {
            M0 = pk7.u1(i3).M0(Long.valueOf(-F1));
            str = null;
        }
        xj5 xj5Var = (xj5) view;
        xj5Var.e(M0, null, str, i != b() - 1);
        xj5Var.c(peer == w33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        w33 w33Var = this.c;
        if (i == 1) {
            wxb wxbVar = new wxb(context);
            r1c.h(p0c.U6, w33Var.H0, wxbVar);
            wxbVar.setTopPadding(17);
            wxbVar.setBottomPadding(17);
            frameLayout = wxbVar;
        } else if (i == 2) {
            frameLayout = new jm5(context, 22);
        } else if (i != 3) {
            boolean z = w33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            fd9 fd9Var = new fd9(context);
            fd9Var.setAutoRepeat(true);
            fd9Var.f(R.raw.utyan_schedule, xw7.w1, xw7.w1, null);
            fd9Var.d();
            u1Var.addView(fd9Var, n6f.t(xw7.w1, xw7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setText(z ? wi6.a0(null, null, 2131744384, new Object[0]) : wi6.a0(null, null, 2131744381, new Object[0]));
            textView.setTextSize(1, 20.0f);
            r1c.X(textView, p0c.A6, null);
            u1Var.addView(textView, n6f.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            r1c.X(textView2, p0c.d5, null);
            textView2.setText(z ? wi6.a0(null, null, 2131742931, new Object[0]) : wi6.a0(null, null, 2131742806, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, n6f.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new xj5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new oi9(-1, -2));
        return new lh9(frameLayout);
    }
}
