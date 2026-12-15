// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sb2 extends fg9 {
    public final /* synthetic */ tb2 c;

    public sb2(tb2 tb2Var) {
        this.c = tb2Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 1;
    }

    @Override // lg9
    public final int b() {
        return this.c.j3.O.size() + 2;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.j3.O.size() ? 1 : 2;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        tb2 tb2Var = this.c;
        ub2 ub2Var = tb2Var.j3;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            yl5 yl5Var = (yl5) view;
            izb.h(gyb.X5, tb2Var.o2, yl5Var);
            yl5Var.setText(ki6.M0(2131743202, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((qvb) view).setText(ki6.M0(2131743201, null));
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

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        tb2 tb2Var = this.c;
        cyb cybVar = tb2Var.o2;
        if (i == 0) {
            return new qf9(new yl5(tb2Var.getContext(), cybVar));
        }
        if (i == 1) {
            return new qf9(new ag1(this, tb2Var.getContext(), cybVar));
        }
        if (i != 2) {
            return null;
        }
        return new qf9(new qvb(12, cybVar, tb2Var.getContext()));
    }
}
