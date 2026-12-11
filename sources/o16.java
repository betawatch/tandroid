// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o16 extends xe9 {
    public final Context c;
    public final /* synthetic */ p16 d;

    public o16(p16 p16Var, Context context) {
        this.d = p16Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // df9
    public final int d(int i) {
        return 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TLObject M0;
        String str;
        p16 p16Var = this.d;
        long C1 = ca7.C1((TLRPC.Peer) p16Var.o1.get(i));
        int i2 = p16Var.a;
        if (C1 > 0) {
            M0 = li7.s1(i2).X1(Long.valueOf(C1));
            str = jh6.M0(2131742920, null);
        } else {
            M0 = li7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = p16Var.r1;
        View view = zf9Var.a;
        if (i3 == 0) {
            ((jma) view).c(C1, C1 == ca7.C1(p16Var.s1), null);
        } else {
            ((mi5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View mi5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            mi5Var = new jma(2, null, this.c);
            mi5Var.setLayoutParams(new lf9(am.M(80.0f), am.M(100.0f)));
        } else {
            mi5Var = new mi5(2, 0, null, this.c, false, i2 == 2);
        }
        return new ie9(mi5Var);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        zf9Var.b();
        long C1 = ca7.C1(this.d.s1);
        View view = zf9Var.a;
        if (!(view instanceof mi5)) {
            jma jmaVar = (jma) view;
            jmaVar.b(C1 == jmaVar.getCurrentDialog(), false);
        } else {
            mi5 mi5Var = (mi5) view;
            Object object = mi5Var.getObject();
            mi5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
