// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t37 extends yp {
    public final /* synthetic */ z37 c;

    public t37(z37 z37Var) {
        this.c = z37Var;
    }

    @Override // yp
    public final int i(int i) {
        z37 z37Var = this.c;
        p37 p37Var = z37Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = p37Var.J(i2);
        if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (p37Var.I() != null || p37Var.V != null) {
            i = i2;
        }
        s37 s37Var = z37Var.d;
        s37Var.z1();
        return s37Var.R.get(i);
    }
}
