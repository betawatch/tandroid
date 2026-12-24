// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui5 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ ui5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    pq7.v1(yl5Var.m1.a).d4(updates, false);
                } else {
                    yl5Var.getClass();
                }
                cn.g3(new ni5(yl5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    pq7.v1(yl5Var.m1.a).d4(updates, false);
                    break;
                }
                break;
        }
    }
}
