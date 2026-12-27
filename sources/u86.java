// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u86 extends no9 {
    public final Context c;
    public final /* synthetic */ v86 d;

    public u86(v86 v86Var, Context context) {
        this.d = v86Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        return this.d.r1.size();
    }

    @Override // to9
    public final int d(int i) {
        return 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        TLObject O0;
        String str;
        v86 v86Var = this.d;
        long F1 = vh7.F1((TLRPC.Peer) v86Var.r1.get(i));
        int i2 = v86Var.a;
        if (F1 > 0) {
            O0 = kq7.w1(i2).b2(Long.valueOf(F1));
            str = qo6.M0(2131742794, null);
        } else {
            O0 = kq7.w1(i2).O0(Long.valueOf(-F1));
            str = null;
        }
        int i3 = v86Var.u1;
        View view = pp9Var.a;
        if (i3 == 0) {
            ((exa) view).c(F1, F1 == vh7.F1(v86Var.v1), null);
        } else {
            ((dp5) view).e(O0, null, str, i != b() - 1);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View dp5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            dp5Var = new exa(2, null, this.c);
            dp5Var.setLayoutParams(new bp9(an.M(80.0f), an.M(100.0f)));
        } else {
            dp5Var = new dp5(2, 0, null, this.c, false, i2 == 2);
        }
        return new yn9(dp5Var);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        pp9Var.b();
        long F1 = vh7.F1(this.d.v1);
        View view = pp9Var.a;
        if (!(view instanceof dp5)) {
            exa exaVar = (exa) view;
            exaVar.b(F1 == exaVar.getCurrentDialog(), false);
        } else {
            dp5 dp5Var = (dp5) view;
            Object object = dp5Var.getObject();
            dp5Var.c(F1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
