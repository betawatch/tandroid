// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class aa2 extends qa9 {
    public final /* synthetic */ ba2 c;

    public aa2(ba2 ba2Var) {
        this.c = ba2Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 1;
    }

    @Override // xa9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        ba2 ba2Var = this.c;
        ca2 ca2Var = ba2Var.i3;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            oh5 oh5Var = (oh5) view;
            vsb.h(xrb.d6, ba2Var.o2, oh5Var);
            oh5Var.setText(xd6.M0(2131743291, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((fpb) view).setText(xd6.M0(2131743290, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) ca2Var.O.get(i - 1);
        te1 te1Var = (te1) view;
        if (te1Var.I) {
            ca2Var.P = null;
        }
        te1Var.a(tL_username, i < ca2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        ca2Var.P = te1Var;
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ba2 ba2Var = this.c;
        trb trbVar = ba2Var.o2;
        if (i == 0) {
            return new ba9(new oh5(ba2Var.getContext(), trbVar));
        }
        if (i == 1) {
            return new ba9(new pe1(this, ba2Var.getContext(), trbVar));
        }
        if (i != 2) {
            return null;
        }
        return new ba9(new fpb(12, trbVar, ba2Var.getContext()));
    }
}
