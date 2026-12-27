// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ke7 extends xq {
    public final /* synthetic */ pe7 c;

    public ke7(pe7 pe7Var) {
        this.c = pe7Var;
    }

    @Override // xq
    public final int i(int i) {
        pe7 pe7Var = this.c;
        ge7 ge7Var = pe7Var.f;
        if (i == 0) {
            return 100;
        }
        int i2 = i - 1;
        Object J = ge7Var.J(i2);
        if (J instanceof g2c) {
            return 100;
        }
        if (J instanceof TLRPC.Document) {
            return 20;
        }
        if (ge7Var.I() != null || ge7Var.Y != null) {
            i = i2;
        }
        je7 je7Var = pe7Var.d;
        je7Var.z1();
        return je7Var.R.get(i);
    }
}
