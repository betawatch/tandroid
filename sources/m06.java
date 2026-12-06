// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m06 extends be9 {
    public final Context c;
    public final /* synthetic */ n06 d;

    public m06(n06 n06Var, Context context) {
        this.d = n06Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // ie9
    public final int d(int i) {
        return 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        TLObject M0;
        String str;
        n06 n06Var = this.d;
        long C1 = k97.C1((TLRPC.Peer) n06Var.o1.get(i));
        int i2 = n06Var.a;
        if (C1 > 0) {
            M0 = qh7.s1(i2).X1(Long.valueOf(C1));
            str = fg6.M0(2131742943, null);
        } else {
            M0 = qh7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = n06Var.r1;
        View view = ef9Var.a;
        if (i3 == 0) {
            ((tla) view).c(C1, C1 == k97.C1(n06Var.s1), null);
        } else {
            ((jh5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View jh5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            jh5Var = new tla(2, null, this.c);
            jh5Var.setLayoutParams(new qe9(ul.M(80.0f), ul.M(100.0f)));
        } else {
            jh5Var = new jh5(2, 0, null, this.c, false, i2 == 2);
        }
        return new md9(jh5Var);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        ef9Var.b();
        long C1 = k97.C1(this.d.s1);
        View view = ef9Var.a;
        if (!(view instanceof jh5)) {
            tla tlaVar = (tla) view;
            tlaVar.b(C1 == tlaVar.getCurrentDialog(), false);
        } else {
            jh5 jh5Var = (jh5) view;
            Object object = jh5Var.getObject();
            jh5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
