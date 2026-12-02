// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f95 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc5 b;

    public /* synthetic */ f95(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override // ohc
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
                gl.d3(new w85(jc5Var, (byte) 8));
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
