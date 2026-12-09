// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q16 extends gf9 {
    public final Context c;
    public final /* synthetic */ r16 d;

    public q16(r16 r16Var, Context context) {
        this.d = r16Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // mf9
    public final int d(int i) {
        return 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        TLObject M0;
        String str;
        r16 r16Var = this.d;
        long C1 = pa7.C1((TLRPC.Peer) r16Var.o1.get(i));
        int i2 = r16Var.a;
        if (C1 > 0) {
            M0 = xi7.s1(i2).X1(Long.valueOf(C1));
            str = kh6.M0(2131742934, null);
        } else {
            M0 = xi7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = r16Var.r1;
        View view = ig9Var.a;
        if (i3 == 0) {
            ((qma) view).c(C1, C1 == pa7.C1(r16Var.s1), null);
        } else {
            ((ni5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View ni5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            ni5Var = new qma(2, null, this.c);
            ni5Var.setLayoutParams(new uf9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            ni5Var = new ni5(2, 0, null, this.c, false, i2 == 2);
        }
        return new re9(ni5Var);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        ig9Var.b();
        long C1 = pa7.C1(this.d.s1);
        View view = ig9Var.a;
        if (!(view instanceof ni5)) {
            qma qmaVar = (qma) view;
            qmaVar.b(C1 == qmaVar.getCurrentDialog(), false);
        } else {
            ni5 ni5Var = (ni5) view;
            Object object = ni5Var.getObject();
            ni5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
