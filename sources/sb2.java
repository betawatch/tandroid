// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sb2 extends cg9 {
    public final /* synthetic */ tb2 c;

    public sb2(tb2 tb2Var) {
        this.c = tb2Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 1;
    }

    @Override // ig9
    public final int b() {
        return this.c.j3.O.size() + 2;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.j3.O.size() ? 1 : 2;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        tb2 tb2Var = this.c;
        ub2 ub2Var = tb2Var.j3;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            vl5 vl5Var = (vl5) view;
            ezb.h(cyb.X5, tb2Var.o2, vl5Var);
            vl5Var.setText(hi6.M0(2131743202, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((mvb) view).setText(hi6.M0(2131743201, null));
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

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        tb2 tb2Var = this.c;
        yxb yxbVar = tb2Var.o2;
        if (i == 0) {
            return new nf9(new vl5(tb2Var.getContext(), yxbVar));
        }
        if (i == 1) {
            return new nf9(new ag1(this, tb2Var.getContext(), yxbVar));
        }
        if (i != 2) {
            return null;
        }
        return new nf9(new mvb(12, yxbVar, tb2Var.getContext()));
    }
}
