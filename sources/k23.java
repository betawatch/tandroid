// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class k23 extends tb9 {
    public final /* synthetic */ l23 c;

    public k23(l23 l23Var) {
        this.c = l23Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 3;
    }

    @Override // cc9
    public final int b() {
        l23 l23Var = this.c;
        return l23Var.Q1 ? l23Var.P1.size() + 3 : l23Var.R1 ? 2 : 1;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        TLObject M0;
        String str;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((nqb) view).setText(gl.F2(gl.O2(ue6.M0(2131743069, null), etb.L6, 0, new od2(this, (byte) 21), null), true, gl.M(1.0f), gl.M(1.0f)));
                    return;
                }
                return;
            } else {
                li5 li5Var = (li5) view;
                li5Var.setTextSize(15.0f);
                li5Var.setPadding(0, 0, 0, gl.M(2.0f));
                li5Var.setText(ue6.M0(2131743082, null).replace(":", ""));
                return;
            }
        }
        l23 l23Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) l23Var.P1.get(i - 3);
        long B1 = z77.B1(peer);
        int i3 = l23Var.a;
        if (B1 > 0) {
            M0 = fg7.s1(i3).X1(Long.valueOf(B1));
            str = ue6.M0(2131742988, null);
        } else {
            M0 = fg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        ag5 ag5Var = (ag5) view;
        ag5Var.e(M0, null, str, i != b() - 1);
        ag5Var.c(peer == l23Var.U1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, u1] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        l23 l23Var = this.c;
        if (i == 1) {
            nqb nqbVar = new nqb(context);
            cub.h(etb.a7, l23Var.H0, nqbVar);
            nqbVar.setTopPadding(17);
            nqbVar.setBottomPadding(17);
            frameLayout = nqbVar;
        } else if (i == 2) {
            frameLayout = new li5(context, 22);
        } else if (i != 3) {
            boolean z = l23Var.S1;
            ?? u1Var = new u1((byte) 5, context, false);
            u1Var.setOrientation(1);
            w69 w69Var = new w69(context);
            w69Var.setAutoRepeat(true);
            w69Var.f(R.raw.utyan_schedule, or7.w1, or7.w1, null);
            w69Var.d();
            u1Var.addView(w69Var, vxe.t(or7.w1, or7.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setText(z ? ue6.a0(null, null, 2131744547, new Object[0]) : ue6.a0(null, null, 2131744544, new Object[0]));
            textView.setTextSize(1, 20.0f);
            cub.X(textView, etb.G6, null);
            u1Var.addView(textView, vxe.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            cub.X(textView2, etb.j5, null);
            textView2.setText(z ? ue6.a0(null, null, 2131743097, new Object[0]) : ue6.a0(null, null, 2131742972, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            u1Var.addView(textView2, vxe.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = u1Var;
        } else {
            frameLayout = new ag5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new lc9(-1, -2));
        return new eb9(frameLayout);
    }
}
