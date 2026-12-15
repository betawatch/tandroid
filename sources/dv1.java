// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv1 implements sl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dv1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sl7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                gw1 gw1Var = ((qv1) obj2).a;
                if (i > 0 && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
                    m41.b0(gw1Var).m(ab7.L3(document) ? l41.H : l41.J, i, 0, 0, gw1Var.Ga).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((le2) obj).run();
                break;
        }
    }
}
