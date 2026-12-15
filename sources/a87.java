// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a87 extends yp {
    public final /* synthetic */ g87 c;

    public a87(g87 g87Var) {
        this.c = g87Var;
    }

    @Override // yp
    public final int i(int i) {
        g87 g87Var = this.c;
        w77 w77Var = g87Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = w77Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (w77Var.I() != null || w77Var.V != null) {
            i = i2;
        }
        z77 z77Var = g87Var.d;
        z77Var.z1();
        return z77Var.R.get(i);
    }
}
