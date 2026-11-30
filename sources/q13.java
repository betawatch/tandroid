// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q13 extends qa9 {
    public final /* synthetic */ r13 c;

    public q13(r13 r13Var) {
        this.c = r13Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 3;
    }

    @Override // xa9
    public final int b() {
        r13 r13Var = this.c;
        return r13Var.U1 ? r13Var.T1.size() + 3 : r13Var.V1 ? 2 : 1;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        TLObject M0;
        String str;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((fpb) view).setText(hl.F2(hl.O2(xd6.M0(2131743074, null), xrb.L6, 0, new fe2(this, (byte) 19), null), true, hl.M(1.0f), hl.M(1.0f)));
                    return;
                }
                return;
            } else {
                oh5 oh5Var = (oh5) view;
                oh5Var.setTextSize(15.0f);
                oh5Var.setPadding(0, 0, 0, hl.M(2.0f));
                oh5Var.setText(xd6.M0(2131743087, null).replace(":", ""));
                return;
            }
        }
        r13 r13Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) r13Var.T1.get(i - 3);
        long B1 = a77.B1(peer);
        int i3 = r13Var.a;
        if (B1 > 0) {
            M0 = ef7.s1(i3).X1(Long.valueOf(B1));
            str = xd6.M0(2131742993, null);
        } else {
            M0 = ef7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        df5 df5Var = (df5) view;
        df5Var.e(M0, null, str, i != b() - 1);
        df5Var.c(peer == r13Var.Y1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        r13 r13Var = this.c;
        if (i == 1) {
            fpb fpbVar = new fpb(context);
            vsb.h(xrb.a7, r13Var.J0, fpbVar);
            fpbVar.setTopPadding(17);
            fpbVar.setBottomPadding(17);
            frameLayout = fpbVar;
        } else if (i == 2) {
            frameLayout = new oh5(context, 22);
        } else if (i != 3) {
            boolean z = r13Var.W1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            s59 s59Var = new s59(context);
            s59Var.setAutoRepeat(true);
            s59Var.f(R.raw.utyan_schedule, lq7.w1, lq7.w1, null);
            s59Var.d();
            u1Var.addView(s59Var, rwe.t(lq7.w1, lq7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(hl.o());
            textView.setText(z ? xd6.a0(null, null, 2131744552, new Object[0]) : xd6.a0(null, null, 2131744549, new Object[0]));
            textView.setTextSize(1, 20.0f);
            vsb.X(textView, xrb.G6, null);
            u1Var.addView(textView, rwe.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            vsb.X(textView2, xrb.j5, null);
            textView2.setText(z ? xd6.a0(null, null, 2131743102, new Object[0]) : xd6.a0(null, null, 2131742977, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, rwe.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new df5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new gb9(-1, -2));
        return new ba9(frameLayout);
    }
}
