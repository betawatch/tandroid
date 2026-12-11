// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements sk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ev1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sk7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                hw1 hw1Var = ((rv1) obj2).a;
                if (i > 0 && hw1Var.getParentActivity() != null && hw1Var.fragmentView != null) {
                    m41.b0(hw1Var).m(ca7.K3(document) ? l41.H : l41.J, i, 0, 0, hw1Var.Ha).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((fe2) obj).run();
                break;
        }
    }
}
