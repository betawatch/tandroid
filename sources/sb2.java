// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sb2 extends zf9 {
    public final /* synthetic */ tb2 c;

    public sb2(tb2 tb2Var) {
        this.c = tb2Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 1;
    }

    @Override // fg9
    public final int b() {
        return this.c.j3.O.size() + 2;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.j3.O.size() ? 1 : 2;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        tb2 tb2Var = this.c;
        ub2 ub2Var = tb2Var.j3;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            tl5 tl5Var = (tl5) view;
            xyb.h(vxb.X5, tb2Var.o2, tl5Var);
            tl5Var.setText(fi6.M0(2131743202, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((fvb) view).setText(fi6.M0(2131743201, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) ub2Var.O.get(i - 1);
        eg1 eg1Var = (eg1) view;
        if (eg1Var.I) {
            ub2Var.P = null;
        }
        eg1Var.a(tL_username, i < ub2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        ub2Var.P = eg1Var;
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        tb2 tb2Var = this.c;
        rxb rxbVar = tb2Var.o2;
        if (i == 0) {
            return new kf9(new tl5(tb2Var.getContext(), rxbVar));
        }
        if (i == 1) {
            return new kf9(new ag1(this, tb2Var.getContext(), rxbVar));
        }
        if (i != 2) {
            return null;
        }
        return new kf9(new fvb(12, rxbVar, tb2Var.getContext()));
    }
}
