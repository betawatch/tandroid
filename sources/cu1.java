// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu1 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // pi7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                wu1 wu1Var = ((iu1) obj2).a;
                if (i > 0 && wu1Var.getParentActivity() != null && wu1Var.fragmentView != null) {
                    j41.b0(wu1Var).m(z77.X3(document) ? i41.K : i41.M, i, 0, 0, wu1Var.Na).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((sc2) obj).run();
                break;
        }
    }
}
