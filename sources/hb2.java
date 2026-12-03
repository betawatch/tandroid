// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hb2 extends kc9 {
    public final /* synthetic */ ib2 c;

    public hb2(ib2 ib2Var) {
        this.c = ib2Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 1;
    }

    @Override // rc9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        ib2 ib2Var = this.c;
        jb2 jb2Var = ib2Var.i3;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            fj5 fj5Var = (fj5) view;
            uub.h(wtb.d6, ib2Var.o2, fj5Var);
            fj5Var.setText(of6.M0(2131743285, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((frb) view).setText(of6.M0(2131743284, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) jb2Var.O.get(i - 1);
        sf1 sf1Var = (sf1) view;
        if (sf1Var.I) {
            jb2Var.P = null;
        }
        sf1Var.a(tL_username, i < jb2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        jb2Var.P = sf1Var;
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        ib2 ib2Var = this.c;
        rtb rtbVar = ib2Var.o2;
        if (i == 0) {
            return new vb9(new fj5(ib2Var.getContext(), rtbVar));
        }
        if (i == 1) {
            return new vb9(new of1(this, ib2Var.getContext(), rtbVar));
        }
        if (i != 2) {
            return null;
        }
        return new vb9(new frb(12, rtbVar, ib2Var.getContext()));
    }
}
