// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ib2 extends lc9 {
    public final /* synthetic */ jb2 c;

    public ib2(jb2 jb2Var) {
        this.c = jb2Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 1;
    }

    @Override // sc9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        jb2 jb2Var = this.c;
        kb2 kb2Var = jb2Var.i3;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            hj5 hj5Var = (hj5) view;
            uub.h(wtb.d6, jb2Var.o2, hj5Var);
            hj5Var.setText(qf6.M0(2131743282, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((grb) view).setText(qf6.M0(2131743281, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) kb2Var.O.get(i - 1);
        tf1 tf1Var = (tf1) view;
        if (tf1Var.I) {
            kb2Var.P = null;
        }
        tf1Var.a(tL_username, i < kb2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        kb2Var.P = tf1Var;
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        jb2 jb2Var = this.c;
        stb stbVar = jb2Var.o2;
        if (i == 0) {
            return new wb9(new hj5(jb2Var.getContext(), stbVar));
        }
        if (i == 1) {
            return new wb9(new pf1(this, jb2Var.getContext(), stbVar));
        }
        if (i != 2) {
            return null;
        }
        return new wb9(new grb(12, stbVar, jb2Var.getContext()));
    }
}
