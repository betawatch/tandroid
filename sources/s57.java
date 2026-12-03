// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s57 extends kp {
    public final /* synthetic */ y57 c;

    public s57(y57 y57Var) {
        this.c = y57Var;
    }

    @Override // kp
    public final int i(int i) {
        y57 y57Var = this.c;
        o57 o57Var = y57Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = o57Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (o57Var.I() != null || o57Var.V != null) {
            i = i2;
        }
        r57 r57Var = y57Var.d;
        r57Var.z1();
        return r57Var.R.get(i);
    }
}
