// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d87 extends yp {
    public final /* synthetic */ j87 c;

    public d87(j87 j87Var) {
        this.c = j87Var;
    }

    @Override // yp
    public final int i(int i) {
        j87 j87Var = this.c;
        z77 z77Var = j87Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = z77Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (z77Var.I() != null || z77Var.V != null) {
            i = i2;
        }
        c87 c87Var = j87Var.d;
        c87Var.z1();
        return c87Var.R.get(i);
    }
}
