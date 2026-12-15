// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv1 implements tl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dv1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tl7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                gw1 gw1Var = ((qv1) obj2).a;
                if (i > 0 && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
                    m41.b0(gw1Var).m(bb7.L3(document) ? l41.H : l41.J, i, 0, 0, gw1Var.Ga).j();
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
