// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc5 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf5 b;

    public /* synthetic */ rc5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        uf5 uf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    lj7.s1(uf5Var.j1.a).Z3(updates, false);
                } else {
                    uf5Var.getClass();
                }
                bm.f3(new kc5(uf5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    lj7.s1(uf5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
