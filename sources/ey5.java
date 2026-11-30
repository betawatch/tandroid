// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ey5 extends qa9 {
    public final Context c;
    public final /* synthetic */ fy5 d;

    public ey5(fy5 fy5Var, Context context) {
        this.d = fy5Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.d.s1.size();
    }

    @Override // xa9
    public final int d(int i) {
        return 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        TLObject M0;
        String str;
        fy5 fy5Var = this.d;
        long B1 = a77.B1((TLRPC.Peer) fy5Var.s1.get(i));
        int i2 = fy5Var.a;
        if (B1 > 0) {
            M0 = ef7.s1(i2).X1(Long.valueOf(B1));
            str = xd6.M0(2131742993, null);
        } else {
            M0 = ef7.s1(i2).M0(Long.valueOf(-B1));
            str = null;
        }
        int i3 = fy5Var.v1;
        View view = ub9Var.a;
        if (i3 == 0) {
            ((gia) view).c(B1, B1 == a77.B1(fy5Var.w1), null);
        } else {
            ((df5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View df5Var;
        int i2 = this.d.v1;
        if (i2 == 0) {
            df5Var = new gia(2, null, this.c);
            df5Var.setLayoutParams(new gb9(hl.M(80.0f), hl.M(100.0f)));
        } else {
            df5Var = new df5(2, 0, null, this.c, false, i2 == 2);
        }
        return new ba9(df5Var);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        ub9Var.b();
        long B1 = a77.B1(this.d.w1);
        View view = ub9Var.a;
        if (!(view instanceof df5)) {
            gia giaVar = (gia) view;
            giaVar.b(B1 == giaVar.getCurrentDialog(), false);
        } else {
            df5 df5Var = (df5) view;
            Object object = df5Var.getObject();
            df5Var.c(B1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
