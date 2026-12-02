// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cz5 extends tb9 {
    public final Context c;
    public final /* synthetic */ dz5 d;

    public cz5(dz5 dz5Var, Context context) {
        this.d = dz5Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // cc9
    public final int d(int i) {
        return 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        TLObject M0;
        String str;
        dz5 dz5Var = this.d;
        long B1 = z77.B1((TLRPC.Peer) dz5Var.o1.get(i));
        int i2 = dz5Var.a;
        if (B1 > 0) {
            M0 = fg7.s1(i2).X1(Long.valueOf(B1));
            str = ue6.M0(2131742988, null);
        } else {
            M0 = fg7.s1(i2).M0(Long.valueOf(-B1));
            str = null;
        }
        int i3 = dz5Var.r1;
        View view = zc9Var.a;
        if (i3 == 0) {
            ((mja) view).c(B1, B1 == z77.B1(dz5Var.s1), null);
        } else {
            ((ag5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View ag5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            ag5Var = new mja(2, null, this.c);
            ag5Var.setLayoutParams(new lc9(gl.M(80.0f), gl.M(100.0f)));
        } else {
            ag5Var = new ag5(2, 0, null, this.c, false, i2 == 2);
        }
        return new eb9(ag5Var);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        zc9Var.b();
        long B1 = z77.B1(this.d.s1);
        View view = zc9Var.a;
        if (!(view instanceof ag5)) {
            mja mjaVar = (mja) view;
            mjaVar.b(B1 == mjaVar.getCurrentDialog(), false);
        } else {
            ag5 ag5Var = (ag5) view;
            Object object = ag5Var.getObject();
            ag5Var.c(B1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
