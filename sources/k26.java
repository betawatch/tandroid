// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k26 extends zf9 {
    public final Context c;
    public final /* synthetic */ l26 d;

    public k26(l26 l26Var, Context context) {
        this.d = l26Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // fg9
    public final int d(int i) {
        return 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        TLObject M0;
        String str;
        l26 l26Var = this.d;
        long C1 = xa7.C1((TLRPC.Peer) l26Var.o1.get(i));
        int i2 = l26Var.a;
        if (C1 > 0) {
            M0 = ij7.s1(i2).X1(Long.valueOf(C1));
            str = fi6.M0(2131742903, null);
        } else {
            M0 = ij7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = l26Var.r1;
        View view = bh9Var.a;
        if (i3 == 0) {
            ((tna) view).c(C1, C1 == xa7.C1(l26Var.s1), null);
        } else {
            ((hj5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View hj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            hj5Var = new tna(2, null, this.c);
            hj5Var.setLayoutParams(new ng9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            hj5Var = new hj5(2, 0, null, this.c, false, i2 == 2);
        }
        return new kf9(hj5Var);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        bh9Var.b();
        long C1 = xa7.C1(this.d.s1);
        View view = bh9Var.a;
        if (!(view instanceof hj5)) {
            tna tnaVar = (tna) view;
            tnaVar.b(C1 == tnaVar.getCurrentDialog(), false);
        } else {
            hj5 hj5Var = (hj5) view;
            Object object = hj5Var.getObject();
            hj5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
