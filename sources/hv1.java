// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv1 implements fl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hv1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fl7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                kw1 kw1Var = ((uv1) obj2).a;
                if (i > 0 && kw1Var.getParentActivity() != null && kw1Var.fragmentView != null) {
                    m41.b0(kw1Var).m(pa7.K3(document) ? l41.H : l41.J, i, 0, 0, kw1Var.Da).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((he2) obj).run();
                break;
        }
    }
}
