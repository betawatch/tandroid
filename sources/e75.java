// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e75 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha5 b;

    public /* synthetic */ e75(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ha5 ha5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    ce7.s1(ha5Var.n1.a).Y3(updates, false);
                } else {
                    ha5Var.getClass();
                }
                gl.d3(new w65(ha5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    ce7.s1(ha5Var.n1.a).Y3(updates, false);
                    break;
                }
                break;
        }
    }
}
