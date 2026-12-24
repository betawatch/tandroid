// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed5 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg5 b;

    public /* synthetic */ ed5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jg5 jg5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    pk7.u1(jg5Var.j1.a).b4(updates, false);
                } else {
                    jg5Var.getClass();
                }
                bm.g3(new wc5(jg5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    pk7.u1(jg5Var.j1.a).b4(updates, false);
                    break;
                }
                break;
        }
    }
}
