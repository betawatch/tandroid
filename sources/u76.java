// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u76 extends an9 {
    public final Context c;
    public final /* synthetic */ v76 d;

    public u76(v76 v76Var, Context context) {
        this.d = v76Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        return this.d.r1.size();
    }

    @Override // gn9
    public final int d(int i) {
        return 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        TLObject M0;
        String str;
        v76 v76Var = this.d;
        long C1 = ug7.C1((TLRPC.Peer) v76Var.r1.get(i));
        int i2 = v76Var.a;
        if (C1 > 0) {
            M0 = ep7.s1(i2).X1(Long.valueOf(C1));
            str = on6.M0(2131742867, null);
        } else {
            M0 = ep7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = v76Var.u1;
        View view = co9Var.a;
        if (i3 == 0) {
            ((xva) view).c(C1, C1 == ug7.C1(v76Var.v1), null);
        } else {
            ((fo5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View fo5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            fo5Var = new xva(2, null, this.c);
            fo5Var.setLayoutParams(new on9(cm.M(80.0f), cm.M(100.0f)));
        } else {
            fo5Var = new fo5(2, 0, null, this.c, false, i2 == 2);
        }
        return new lm9(fo5Var);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        co9Var.b();
        long C1 = ug7.C1(this.d.v1);
        View view = co9Var.a;
        if (!(view instanceof fo5)) {
            xva xvaVar = (xva) view;
            xvaVar.b(C1 == xvaVar.getCurrentDialog(), false);
        } else {
            fo5 fo5Var = (fo5) view;
            Object object = fo5Var.getObject();
            fo5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
