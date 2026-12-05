// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h06 extends sd9 {
    public final Context c;
    public final /* synthetic */ i06 d;

    public h06(i06 i06Var, Context context) {
        this.d = i06Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // yd9
    public final int d(int i) {
        return 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        TLObject M0;
        String str;
        i06 i06Var = this.d;
        long C1 = e97.C1((TLRPC.Peer) i06Var.o1.get(i));
        int i2 = i06Var.a;
        if (C1 > 0) {
            M0 = kh7.s1(i2).X1(Long.valueOf(C1));
            str = ag6.M0(2131742942, null);
        } else {
            M0 = kh7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = i06Var.r1;
        View view = ue9Var.a;
        if (i3 == 0) {
            ((ila) view).c(C1, C1 == e97.C1(i06Var.s1), null);
        } else {
            ((dh5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View dh5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            dh5Var = new ila(2, null, this.c);
            dh5Var.setLayoutParams(new ge9(pl.M(80.0f), pl.M(100.0f)));
        } else {
            dh5Var = new dh5(2, 0, null, this.c, false, i2 == 2);
        }
        return new dd9(dh5Var);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        ue9Var.b();
        long C1 = e97.C1(this.d.s1);
        View view = ue9Var.a;
        if (!(view instanceof dh5)) {
            ila ilaVar = (ila) view;
            ilaVar.b(C1 == ilaVar.getCurrentDialog(), false);
        } else {
            dh5 dh5Var = (dh5) view;
            Object object = dh5Var.getObject();
            dh5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
