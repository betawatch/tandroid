// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s86 extends on9 {
    public final Context c;
    public final /* synthetic */ t86 d;

    public s86(t86 t86Var, Context context) {
        this.d = t86Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        return this.d.r1.size();
    }

    @Override // un9
    public final int d(int i) {
        return 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLObject O0;
        String str;
        t86 t86Var = this.d;
        long F1 = hh7.F1((TLRPC.Peer) t86Var.r1.get(i));
        int i2 = t86Var.a;
        if (F1 > 0) {
            O0 = wp7.w1(i2).b2(Long.valueOf(F1));
            str = oo6.M0(2131742794, null);
        } else {
            O0 = wp7.w1(i2).O0(Long.valueOf(-F1));
            str = null;
        }
        int i3 = t86Var.u1;
        View view = qo9Var.a;
        if (i3 == 0) {
            ((ewa) view).c(F1, F1 == hh7.F1(t86Var.v1), null);
        } else {
            ((bp5) view).e(O0, null, str, i != b() - 1);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View bp5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            bp5Var = new ewa(2, null, this.c);
            bp5Var.setLayoutParams(new co9(an.M(80.0f), an.M(100.0f)));
        } else {
            bp5Var = new bp5(2, 0, null, this.c, false, i2 == 2);
        }
        return new zm9(bp5Var);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        qo9Var.b();
        long F1 = hh7.F1(this.d.v1);
        View view = qo9Var.a;
        if (!(view instanceof bp5)) {
            ewa ewaVar = (ewa) view;
            ewaVar.b(F1 == ewaVar.getCurrentDialog(), false);
        } else {
            bp5 bp5Var = (bp5) view;
            Object object = bp5Var.getObject();
            bp5Var.c(F1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
