// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d33 extends lc9 {
    public final /* synthetic */ e33 c;

    public d33(e33 e33Var) {
        this.c = e33Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 3;
    }

    @Override // sc9
    public final int b() {
        e33 e33Var = this.c;
        return e33Var.Q1 ? e33Var.P1.size() + 3 : e33Var.R1 ? 2 : 1;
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
                    ((grb) view).setText(ol.F2(ol.O2(pf6.M0(2131743068, null), xtb.L6, 0, new be2(this, (byte) 21), null), true, ol.M(1.0f), ol.M(1.0f)));
                    return;
                }
                return;
            } else {
                gj5 gj5Var = (gj5) view;
                gj5Var.setTextSize(15.0f);
                gj5Var.setPadding(0, 0, 0, ol.M(2.0f));
                gj5Var.setText(pf6.M0(2131743081, null).replace(":", ""));
                return;
            }
        }
        e33 e33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) e33Var.P1.get(i - 3);
        long B1 = t87.B1(peer);
        int i3 = e33Var.a;
        if (B1 > 0) {
            M0 = zg7.s1(i3).X1(Long.valueOf(B1));
            str = pf6.M0(2131742987, null);
        } else {
            M0 = zg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        vg5 vg5Var = (vg5) view;
        vg5Var.e(M0, null, str, i != b() - 1);
        vg5Var.c(peer == e33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        e33 e33Var = this.c;
        if (i == 1) {
            grb grbVar = new grb(context);
            vub.h(xtb.a7, e33Var.H0, grbVar);
            grbVar.setTopPadding(17);
            grbVar.setBottomPadding(17);
            frameLayout = grbVar;
        } else if (i == 2) {
            frameLayout = new gj5(context, 22);
        } else if (i != 3) {
            boolean z = e33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            o79 o79Var = new o79(context);
            o79Var.setAutoRepeat(true);
            o79Var.f(R.raw.utyan_schedule, es7.w1, es7.w1, null);
            o79Var.d();
            u1Var.addView(o79Var, tye.t(es7.w1, es7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(ol.o());
            textView.setText(z ? pf6.a0(null, null, 2131744546, new Object[0]) : pf6.a0(null, null, 2131744543, new Object[0]));
            textView.setTextSize(1, 20.0f);
            vub.X(textView, xtb.G6, null);
            u1Var.addView(textView, tye.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            vub.X(textView2, xtb.j5, null);
            textView2.setText(z ? pf6.a0(null, null, 2131743096, new Object[0]) : pf6.a0(null, null, 2131742971, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, tye.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new vg5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new bd9(-1, -2));
        return new wb9(frameLayout);
    }
}
