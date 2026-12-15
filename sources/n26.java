// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n26 extends dg9 {
    public final Context c;
    public final /* synthetic */ o26 d;

    public n26(o26 o26Var, Context context) {
        this.d = o26Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // jg9
    public final int d(int i) {
        return 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TLObject M0;
        String str;
        o26 o26Var = this.d;
        long C1 = bb7.C1((TLRPC.Peer) o26Var.o1.get(i));
        int i2 = o26Var.a;
        if (C1 > 0) {
            M0 = mj7.s1(i2).X1(Long.valueOf(C1));
            str = ii6.M0(2131742903, null);
        } else {
            M0 = mj7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = o26Var.r1;
        View view = fh9Var.a;
        if (i3 == 0) {
            ((xna) view).c(C1, C1 == bb7.C1(o26Var.s1), null);
        } else {
            ((kj5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View kj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            kj5Var = new xna(2, null, this.c);
            kj5Var.setLayoutParams(new rg9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            kj5Var = new kj5(2, 0, null, this.c, false, i2 == 2);
        }
        return new of9(kj5Var);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        fh9Var.b();
        long C1 = bb7.C1(this.d.s1);
        View view = fh9Var.a;
        if (!(view instanceof kj5)) {
            xna xnaVar = (xna) view;
            xnaVar.b(C1 == xnaVar.getCurrentDialog(), false);
        } else {
            kj5 kj5Var = (kj5) view;
            Object object = kj5Var.getObject();
            kj5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
