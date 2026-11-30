// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i85 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb5 b;

    public /* synthetic */ i85(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lb5 lb5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    ef7.s1(lb5Var.n1.a).Y3(updates, false);
                } else {
                    lb5Var.getClass();
                }
                hl.d3(new z75(lb5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    ef7.s1(lb5Var.n1.a).Y3(updates, false);
                    break;
                }
                break;
        }
    }
}
