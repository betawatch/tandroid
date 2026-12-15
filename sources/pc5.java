// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc5 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf5 b;

    public /* synthetic */ pc5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    ij7.s1(sf5Var.j1.a).Z3(updates, false);
                } else {
                    sf5Var.getClass();
                }
                bm.f3(new ic5(sf5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    ij7.s1(sf5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
