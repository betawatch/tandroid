// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b87 extends kq {
    public final /* synthetic */ f87 c;

    public b87(f87 f87Var) {
        this.c = f87Var;
    }

    @Override // kq
    public final int i(int i) {
        f87 f87Var = this.c;
        x77 x77Var = f87Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = x77Var.J(i2);
        if (J instanceof n1c) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (x77Var.I() != null || x77Var.Y != null) {
            i = i2;
        }
        a87 a87Var = f87Var.d;
        a87Var.z1();
        return a87Var.R.get(i);
    }
}
