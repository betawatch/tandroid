// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu1 implements oi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // oi7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                ov1 ov1Var = ((yu1) obj2).a;
                if (i > 0 && ov1Var.getParentActivity() != null && ov1Var.fragmentView != null) {
                    p31.b0(ov1Var).m(z77.J3(document) ? o31.H : o31.J, i, 0, 0, ov1Var.Da).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((kd2) obj).run();
                break;
        }
    }
}
