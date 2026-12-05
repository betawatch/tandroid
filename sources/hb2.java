// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hb2 extends sd9 {
    public final /* synthetic */ ib2 c;

    public hb2(ib2 ib2Var) {
        this.c = ib2Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 1;
    }

    @Override // yd9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        ib2 ib2Var = this.c;
        jb2 jb2Var = ib2Var.i3;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            pj5 pj5Var = (pj5) view;
            jwb.h(lvb.d6, ib2Var.o2, pj5Var);
            pj5Var.setText(ag6.M0(2131743240, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((tsb) view).setText(ag6.M0(2131743239, null));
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

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        ib2 ib2Var = this.c;
        hvb hvbVar = ib2Var.o2;
        if (i == 0) {
            return new dd9(new pj5(ib2Var.getContext(), hvbVar));
        }
        if (i == 1) {
            return new dd9(new of1(this, ib2Var.getContext(), hvbVar));
        }
        if (i != 2) {
            return null;
        }
        return new dd9(new tsb(12, hvbVar, ib2Var.getContext()));
    }
}
