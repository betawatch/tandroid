// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pb2 extends xe9 {
    public final /* synthetic */ qb2 c;

    public pb2(qb2 qb2Var) {
        this.c = qb2Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 1;
    }

    @Override // df9
    public final int b() {
        return this.c.j3.O.size() + 2;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.j3.O.size() ? 1 : 2;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        qb2 qb2Var = this.c;
        rb2 rb2Var = qb2Var.j3;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            yk5 yk5Var = (yk5) view;
            hxb.h(jwb.d6, qb2Var.o2, yk5Var);
            yk5Var.setText(jh6.M0(2131743218, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((rtb) view).setText(jh6.M0(2131743217, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) rb2Var.O.get(i - 1);
        ag1 ag1Var = (ag1) view;
        if (ag1Var.I) {
            rb2Var.P = null;
        }
        ag1Var.a(tL_username, i < rb2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        rb2Var.P = ag1Var;
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        qb2 qb2Var = this.c;
        ewb ewbVar = qb2Var.o2;
        if (i == 0) {
            return new ie9(new yk5(qb2Var.getContext(), ewbVar));
        }
        if (i == 1) {
            return new ie9(new wf1(this, qb2Var.getContext(), ewbVar));
        }
        if (i != 2) {
            return null;
        }
        return new ie9(new rtb(12, ewbVar, qb2Var.getContext()));
    }
}
