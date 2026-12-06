// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mb2 extends be9 {
    public final /* synthetic */ nb2 c;

    public mb2(nb2 nb2Var) {
        this.c = nb2Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 1;
    }

    @Override // ie9
    public final int b() {
        return this.c.j3.O.size() + 2;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.j3.O.size() ? 1 : 2;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        nb2 nb2Var = this.c;
        ob2 ob2Var = nb2Var.j3;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            vj5 vj5Var = (vj5) view;
            qwb.h(svb.d6, nb2Var.o2, vj5Var);
            vj5Var.setText(fg6.M0(2131743241, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((atb) view).setText(fg6.M0(2131743240, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) ob2Var.O.get(i - 1);
        yf1 yf1Var = (yf1) view;
        if (yf1Var.I) {
            ob2Var.P = null;
        }
        yf1Var.a(tL_username, i < ob2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        ob2Var.P = yf1Var;
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        nb2 nb2Var = this.c;
        nvb nvbVar = nb2Var.o2;
        if (i == 0) {
            return new md9(new vj5(nb2Var.getContext(), nvbVar));
        }
        if (i == 1) {
            return new md9(new uf1(this, nb2Var.getContext(), nvbVar));
        }
        if (i != 2) {
            return null;
        }
        return new md9(new atb(12, nvbVar, nb2Var.getContext()));
    }
}
