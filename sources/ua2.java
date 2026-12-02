// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ua2 extends tb9 {
    public final /* synthetic */ va2 c;

    public ua2(va2 va2Var) {
        this.c = va2Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 1;
    }

    @Override // cc9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        va2 va2Var = this.c;
        wa2 wa2Var = va2Var.i3;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            li5 li5Var = (li5) view;
            cub.h(etb.d6, va2Var.o2, li5Var);
            li5Var.setText(ue6.M0(2131743286, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((nqb) view).setText(ue6.M0(2131743285, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) wa2Var.O.get(i - 1);
        ff1 ff1Var = (ff1) view;
        if (ff1Var.I) {
            wa2Var.P = null;
        }
        ff1Var.a(tL_username, i < wa2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        wa2Var.P = ff1Var;
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        va2 va2Var = this.c;
        atb atbVar = va2Var.o2;
        if (i == 0) {
            return new eb9(new li5(va2Var.getContext(), atbVar));
        }
        if (i == 1) {
            return new eb9(new bf1(this, va2Var.getContext(), atbVar));
        }
        if (i != 2) {
            return null;
        }
        return new eb9(new nqb(12, atbVar, va2Var.getContext()));
    }
}
