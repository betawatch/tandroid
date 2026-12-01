// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g95 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc5 b;

    public /* synthetic */ g95(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jc5 jc5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    fg7.s1(jc5Var.j1.a).Y3(updates, false);
                } else {
                    jc5Var.getClass();
                }
                gl.d3(new x85(jc5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    fg7.s1(jc5Var.j1.a).Y3(updates, false);
                    break;
                }
                break;
        }
    }
}
