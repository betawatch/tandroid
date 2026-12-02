// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hb2 extends lc9 {
    public final /* synthetic */ ib2 c;

    public hb2(ib2 ib2Var) {
        this.c = ib2Var;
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
        ib2 ib2Var = this.c;
        jb2 jb2Var = ib2Var.i3;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            gj5 gj5Var = (gj5) view;
            vub.h(xtb.d6, ib2Var.o2, gj5Var);
            gj5Var.setText(pf6.M0(2131743285, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((grb) view).setText(pf6.M0(2131743284, null));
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

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ib2 ib2Var = this.c;
        stb stbVar = ib2Var.o2;
        if (i == 0) {
            return new wb9(new gj5(ib2Var.getContext(), stbVar));
        }
        if (i == 1) {
            return new wb9(new of1(this, ib2Var.getContext(), stbVar));
        }
        if (i != 2) {
            return null;
        }
        return new wb9(new grb(12, stbVar, ib2Var.getContext()));
    }
}
