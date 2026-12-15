// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m26 extends cg9 {
    public final Context c;
    public final /* synthetic */ n26 d;

    public m26(n26 n26Var, Context context) {
        this.d = n26Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // ig9
    public final int d(int i) {
        return 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        TLObject M0;
        String str;
        n26 n26Var = this.d;
        long C1 = ab7.C1((TLRPC.Peer) n26Var.o1.get(i));
        int i2 = n26Var.a;
        if (C1 > 0) {
            M0 = lj7.s1(i2).X1(Long.valueOf(C1));
            str = hi6.M0(2131742903, null);
        } else {
            M0 = lj7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = n26Var.r1;
        View view = eh9Var.a;
        if (i3 == 0) {
            ((wna) view).c(C1, C1 == ab7.C1(n26Var.s1), null);
        } else {
            ((jj5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View jj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            jj5Var = new wna(2, null, this.c);
            jj5Var.setLayoutParams(new qg9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            jj5Var = new jj5(2, 0, null, this.c, false, i2 == 2);
        }
        return new nf9(jj5Var);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        eh9Var.b();
        long C1 = ab7.C1(this.d.s1);
        View view = eh9Var.a;
        if (!(view instanceof jj5)) {
            wna wnaVar = (wna) view;
            wnaVar.b(C1 == wnaVar.getCurrentDialog(), false);
        } else {
            jj5 jj5Var = (jj5) view;
            Object object = jj5Var.getObject();
            jj5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
