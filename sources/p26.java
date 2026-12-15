// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p26 extends fg9 {
    public final Context c;
    public final /* synthetic */ q26 d;

    public p26(q26 q26Var, Context context) {
        this.d = q26Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // lg9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // lg9
    public final int d(int i) {
        return 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        TLObject M0;
        String str;
        q26 q26Var = this.d;
        long C1 = db7.C1((TLRPC.Peer) q26Var.o1.get(i));
        int i2 = q26Var.a;
        if (C1 > 0) {
            M0 = oj7.s1(i2).X1(Long.valueOf(C1));
            str = ki6.M0(2131742903, null);
        } else {
            M0 = oj7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = q26Var.r1;
        View view = hh9Var.a;
        if (i3 == 0) {
            ((zna) view).c(C1, C1 == db7.C1(q26Var.s1), null);
        } else {
            ((mj5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View mj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            mj5Var = new zna(2, null, this.c);
            mj5Var.setLayoutParams(new tg9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            mj5Var = new mj5(2, 0, null, this.c, false, i2 == 2);
        }
        return new qf9(mj5Var);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        hh9Var.b();
        long C1 = db7.C1(this.d.s1);
        View view = hh9Var.a;
        if (!(view instanceof mj5)) {
            zna znaVar = (zna) view;
            znaVar.b(C1 == znaVar.getCurrentDialog(), false);
        } else {
            mj5 mj5Var = (mj5) view;
            Object object = mj5Var.getObject();
            mj5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
