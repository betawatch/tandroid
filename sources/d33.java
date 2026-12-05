// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d33 extends sd9 {
    public final /* synthetic */ e33 c;

    public d33(e33 e33Var) {
        this.c = e33Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 3;
    }

    @Override // yd9
    public final int b() {
        e33 e33Var = this.c;
        return e33Var.Q1 ? e33Var.P1.size() + 3 : e33Var.R1 ? 2 : 1;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        TLObject M0;
        String str;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((tsb) view).setText(pl.G2(pl.P2(ag6.M0(2131743023, null), lvb.L6, 0, new be2(this, (byte) 21), null), true, pl.M(1.0f), pl.M(1.0f)));
                    return;
                }
                return;
            } else {
                pj5 pj5Var = (pj5) view;
                pj5Var.setTextSize(15.0f);
                pj5Var.setPadding(0, 0, 0, pl.M(2.0f));
                pj5Var.setText(ag6.M0(2131743036, null).replace(":", ""));
                return;
            }
        }
        e33 e33Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) e33Var.P1.get(i - 3);
        long C1 = e97.C1(peer);
        int i3 = e33Var.a;
        if (C1 > 0) {
            M0 = kh7.s1(i3).X1(Long.valueOf(C1));
            str = ag6.M0(2131742942, null);
        } else {
            M0 = kh7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        dh5 dh5Var = (dh5) view;
        dh5Var.e(M0, null, str, i != b() - 1);
        dh5Var.c(peer == e33Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        e33 e33Var = this.c;
        if (i == 1) {
            tsb tsbVar = new tsb(context);
            jwb.h(lvb.a7, e33Var.H0, tsbVar);
            tsbVar.setTopPadding(17);
            tsbVar.setBottomPadding(17);
            frameLayout = tsbVar;
        } else if (i == 2) {
            frameLayout = new pj5(context, 22);
        } else if (i != 3) {
            boolean z = e33Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            x89 x89Var = new x89(context);
            x89Var.setAutoRepeat(true);
            x89Var.f(R.raw.utyan_schedule, rt7.w1, rt7.w1, null);
            x89Var.d();
            u1Var.addView(x89Var, j0f.t(rt7.w1, rt7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(pl.o());
            textView.setText(z ? ag6.a0(null, null, 2131744501, new Object[0]) : ag6.a0(null, null, 2131744498, new Object[0]));
            textView.setTextSize(1, 20.0f);
            jwb.X(textView, lvb.G6, null);
            u1Var.addView(textView, j0f.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            jwb.X(textView2, lvb.j5, null);
            textView2.setText(z ? ag6.a0(null, null, 2131743051, new Object[0]) : ag6.a0(null, null, 2131742926, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, j0f.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new dh5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new ge9(-1, -2));
        return new dd9(frameLayout);
    }
}
