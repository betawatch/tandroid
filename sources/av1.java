// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements vm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ av1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vm7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                yv1 yv1Var = ((kv1) obj2).a;
                if (i > 0 && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    v41.b0(yv1Var).m(dc7.X3(document) ? u41.K : u41.M, i, 0, 0, yv1Var.Na).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((ce2) obj).run();
                break;
        }
    }
}
