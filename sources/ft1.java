// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft1 implements fs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ft1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // fs7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                qx1 qx1Var = ((ht1) obj).b;
                if (i > 0 && qx1Var.getParentActivity() != null) {
                    w51.b0(qx1Var).m(this.b ? v51.K : v51.M, i, 0, 0, qx1Var.Na).j();
                    break;
                }
                break;
            default:
                gt1 gt1Var = (gt1) obj;
                qx1 qx1Var2 = gt1Var.b.b;
                if (i < 50) {
                    qx1Var2.Sa(qx1Var2.w4, true);
                    break;
                } else {
                    TLRPC.Chat chat = qx1Var2.e;
                    TLRPC.User user = qx1Var2.f;
                    boolean z = this.b;
                    dl.r(qx1Var2, true, chat, user, false, false, false, z, new te1(gt1Var, z));
                    break;
                }
        }
    }
}
