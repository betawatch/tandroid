// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m23 extends t99 {
    public final /* synthetic */ n23 c;

    public m23(n23 n23Var) {
        this.c = n23Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 3;
    }

    @Override // aa9
    public final int b() {
        n23 n23Var = this.c;
        return n23Var.U1 ? n23Var.T1.size() + 3 : n23Var.V1 ? 2 : 1;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        TLObject N0;
        String str;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((job) view).setText(hm.E2(hm.N2(nd6.M0(2131743050, null), brb.L6, 0, new rd2(this, (byte) 21), null), true, hm.L(1.0f), hm.L(1.0f)));
                    return;
                }
                return;
            } else {
                fh5 fh5Var = (fh5) view;
                fh5Var.setTextSize(15.0f);
                fh5Var.setPadding(0, 0, 0, hm.L(2.0f));
                fh5Var.setText(nd6.M0(2131743063, null).replace(":", ""));
                return;
            }
        }
        n23 n23Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) n23Var.T1.get(i - 3);
        long B1 = s67.B1(peer);
        int i3 = n23Var.a;
        if (B1 > 0) {
            N0 = ye7.t1(i3).Y1(Long.valueOf(B1));
            str = nd6.M0(2131742969, null);
        } else {
            N0 = ye7.t1(i3).N0(Long.valueOf(-B1));
            str = null;
        }
        ue5 ue5Var = (ue5) view;
        ue5Var.e(N0, null, str, i != b() - 1);
        ue5Var.c(peer == n23Var.Y1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        n23 n23Var = this.c;
        if (i == 1) {
            job jobVar = new job(context);
            asb.h(brb.a7, n23Var.J0, jobVar);
            jobVar.setTopPadding(17);
            jobVar.setBottomPadding(17);
            frameLayout = jobVar;
        } else if (i == 2) {
            frameLayout = new fh5(context, 22);
        } else if (i != 3) {
            boolean z = n23Var.W1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            t49 t49Var = new t49(context);
            t49Var.setAutoRepeat(true);
            t49Var.f(R.raw.utyan_schedule, op7.w1, op7.w1, null);
            t49Var.d();
            u1Var.addView(t49Var, dve.t(op7.w1, op7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(hm.o());
            textView.setText(z ? nd6.a0(null, null, 2131744528, new Object[0]) : nd6.a0(null, null, 2131744525, new Object[0]));
            textView.setTextSize(1, 20.0f);
            asb.X(textView, brb.G6, null);
            u1Var.addView(textView, dve.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            asb.X(textView2, brb.j5, null);
            textView2.setText(z ? nd6.a0(null, null, 2131743078, new Object[0]) : nd6.a0(null, null, 2131742953, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, dve.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new ue5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new ja9(-1, -2));
        return new e99(frameLayout);
    }
}
