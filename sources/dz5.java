// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dz5 extends sb9 {
    public final Context c;
    public final /* synthetic */ ez5 d;

    public dz5(ez5 ez5Var, Context context) {
        this.d = ez5Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // bc9
    public final int d(int i) {
        return 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        TLObject M0;
        String str;
        ez5 ez5Var = this.d;
        long B1 = a87.B1((TLRPC.Peer) ez5Var.o1.get(i));
        int i2 = ez5Var.a;
        if (B1 > 0) {
            M0 = fg7.s1(i2).X1(Long.valueOf(B1));
            str = ve6.M0(2131742993, null);
        } else {
            M0 = fg7.s1(i2).M0(Long.valueOf(-B1));
            str = null;
        }
        int i3 = ez5Var.r1;
        View view = yc9Var.a;
        if (i3 == 0) {
            ((lja) view).c(B1, B1 == a87.B1(ez5Var.s1), null);
        } else {
            ((bg5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View bg5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            bg5Var = new lja(2, null, this.c);
            bg5Var.setLayoutParams(new kc9(gl.M(80.0f), gl.M(100.0f)));
        } else {
            bg5Var = new bg5(2, 0, null, this.c, false, i2 == 2);
        }
        return new db9(bg5Var);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        yc9Var.b();
        long B1 = a87.B1(this.d.s1);
        View view = yc9Var.a;
        if (!(view instanceof bg5)) {
            lja ljaVar = (lja) view;
            ljaVar.b(B1 == ljaVar.getCurrentDialog(), false);
        } else {
            bg5 bg5Var = (bg5) view;
            Object object = bg5Var.getObject();
            bg5Var.c(B1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
