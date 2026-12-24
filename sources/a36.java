// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a36 extends ai9 {
    public final Context c;
    public final /* synthetic */ b36 d;

    public a36(b36 b36Var, Context context) {
        this.d = b36Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // gi9
    public final int d(int i) {
        return 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLObject M0;
        String str;
        b36 b36Var = this.d;
        long F1 = fc7.F1((TLRPC.Peer) b36Var.o1.get(i));
        int i2 = b36Var.a;
        if (F1 > 0) {
            M0 = pk7.u1(i2).Z1(Long.valueOf(F1));
            str = wi6.M0(2131742822, null);
        } else {
            M0 = pk7.u1(i2).M0(Long.valueOf(-F1));
            str = null;
        }
        int i3 = b36Var.r1;
        View view = cj9Var.a;
        if (i3 == 0) {
            ((wpa) view).c(F1, F1 == fc7.F1(b36Var.s1), null);
        } else {
            ((xj5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View xj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            xj5Var = new wpa(2, null, this.c);
            xj5Var.setLayoutParams(new oi9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            xj5Var = new xj5(2, 0, null, this.c, false, i2 == 2);
        }
        return new lh9(xj5Var);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        cj9Var.b();
        long F1 = fc7.F1(this.d.s1);
        View view = cj9Var.a;
        if (!(view instanceof xj5)) {
            wpa wpaVar = (wpa) view;
            wpaVar.b(F1 == wpaVar.getCurrentDialog(), false);
        } else {
            xj5 xj5Var = (xj5) view;
            Object object = xj5Var.getObject();
            xj5Var.c(F1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
