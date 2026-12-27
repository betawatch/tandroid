// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw1 implements fs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fs7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                qx1 qx1Var = ((ax1) obj2).a;
                if (i > 0 && qx1Var.getParentActivity() != null && qx1Var.fragmentView != null) {
                    w51.b0(qx1Var).m(hh7.V3(document) ? v51.K : v51.M, i, 0, 0, qx1Var.Na).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((ig2) obj).run();
                break;
        }
    }
}
