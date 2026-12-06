// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k67 extends qp {
    public final /* synthetic */ q67 c;

    public k67(q67 q67Var) {
        this.c = q67Var;
    }

    @Override // qp
    public final int i(int i) {
        q67 q67Var = this.c;
        g67 g67Var = q67Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = g67Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (g67Var.I() != null || g67Var.V != null) {
            i = i2;
        }
        j67 j67Var = q67Var.d;
        j67Var.z1();
        return j67Var.R.get(i);
    }
}
