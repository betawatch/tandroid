// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bx5 extends k99 {
    public final Context c;
    public final /* synthetic */ cx5 d;

    public bx5(cx5 cx5Var, Context context) {
        this.d = cx5Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        return this.d.s1.size();
    }

    @Override // r99
    public final int d(int i) {
        return 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        TLObject M0;
        String str;
        cx5 cx5Var = this.d;
        long B1 = y57.B1((TLRPC.Peer) cx5Var.s1.get(i));
        int i2 = cx5Var.a;
        if (B1 > 0) {
            M0 = ce7.s1(i2).X1(Long.valueOf(B1));
            str = sc6.M0(2131742993, null);
        } else {
            M0 = ce7.s1(i2).M0(Long.valueOf(-B1));
            str = null;
        }
        int i3 = cx5Var.v1;
        View view = na9Var.a;
        if (i3 == 0) {
            ((aha) view).c(B1, B1 == y57.B1(cx5Var.w1), null);
        } else {
            ((zd5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View zd5Var;
        int i2 = this.d.v1;
        if (i2 == 0) {
            zd5Var = new aha(2, null, this.c);
            zd5Var.setLayoutParams(new z99(gl.M(80.0f), gl.M(100.0f)));
        } else {
            zd5Var = new zd5(2, 0, null, this.c, false, i2 == 2);
        }
        return new v89(zd5Var);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        na9Var.b();
        long B1 = y57.B1(this.d.w1);
        View view = na9Var.a;
        if (!(view instanceof zd5)) {
            aha ahaVar = (aha) view;
            ahaVar.b(B1 == ahaVar.getCurrentDialog(), false);
        } else {
            zd5 zd5Var = (zd5) view;
            Object object = zd5Var.getObject();
            zd5Var.c(B1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
