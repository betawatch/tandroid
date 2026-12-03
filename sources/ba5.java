// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba5 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd5 b;

    public /* synthetic */ ba5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    ah7.s1(fd5Var.j1.a).Z3(updates, false);
                } else {
                    fd5Var.getClass();
                }
                pl.e3(new s95(fd5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    ah7.s1(fd5Var.j1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
