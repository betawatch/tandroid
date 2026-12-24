// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw1 implements xs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xs7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                yx1 yx1Var = ((ix1) obj2).a;
                if (i > 0 && yx1Var.getParentActivity() != null && yx1Var.fragmentView != null) {
                    d61.b0(yx1Var).m(fi7.V3(document) ? c61.K : c61.M, i, 0, 0, yx1Var.Ma).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((sg2) obj).run();
                break;
        }
    }
}
