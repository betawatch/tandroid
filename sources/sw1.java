// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw1 implements js7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // js7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                wx1 wx1Var = ((gx1) obj2).a;
                if (i > 0 && wx1Var.getParentActivity() != null && wx1Var.fragmentView != null) {
                    b61.b0(wx1Var).m(qh7.V3(document) ? a61.K : a61.M, i, 0, 0, wx1Var.Ma).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((qg2) obj).run();
                break;
        }
    }
}
