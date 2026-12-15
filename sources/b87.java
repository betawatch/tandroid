// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b87 extends yp {
    public final /* synthetic */ h87 c;

    public b87(h87 h87Var) {
        this.c = h87Var;
    }

    @Override // yp
    public final int i(int i) {
        h87 h87Var = this.c;
        x77 x77Var = h87Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = x77Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (x77Var.I() != null || x77Var.V != null) {
            i = i2;
        }
        a87 a87Var = h87Var.d;
        a87Var.z1();
        return a87Var.R.get(i);
    }
}
