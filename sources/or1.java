// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or1 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ or1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // ij7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                cw1 cw1Var = ((qr1) obj).b;
                if (i > 0 && cw1Var.getParentActivity() != null) {
                    c41.b0(cw1Var).m(this.b ? b41.H : b41.J, i, 0, 0, cw1Var.Da).j();
                    break;
                }
                break;
            default:
                pr1 pr1Var = (pr1) obj;
                cw1 cw1Var2 = pr1Var.b.b;
                if (i < 50) {
                    cw1Var2.Ha(cw1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = cw1Var2.e;
                    TLRPC.User user = cw1Var2.f;
                    boolean z = this.b;
                    rj.r(cw1Var2, true, chat, user, false, false, false, z, new se1(pr1Var, z));
                    break;
                }
        }
    }
}
