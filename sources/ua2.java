// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ua2 extends sb9 {
    public final /* synthetic */ va2 c;

    public ua2(va2 va2Var) {
        this.c = va2Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 1;
    }

    @Override // bc9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        va2 va2Var = this.c;
        wa2 wa2Var = va2Var.i3;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            mi5 mi5Var = (mi5) view;
            aub.h(ctb.d6, va2Var.o2, mi5Var);
            mi5Var.setText(ve6.M0(2131743291, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((lqb) view).setText(ve6.M0(2131743290, null));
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

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        va2 va2Var = this.c;
        ysb ysbVar = va2Var.o2;
        if (i == 0) {
            return new db9(new mi5(va2Var.getContext(), ysbVar));
        }
        if (i == 1) {
            return new db9(new bf1(this, va2Var.getContext(), ysbVar));
        }
        if (i != 2) {
            return null;
        }
        return new db9(new lqb(12, ysbVar, va2Var.getContext()));
    }
}
