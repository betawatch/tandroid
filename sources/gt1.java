// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt1 implements ts7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gt1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // ts7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rx1 rx1Var = ((it1) obj).b;
                if (i > 0 && rx1Var.getParentActivity() != null) {
                    x51.b0(rx1Var).m(this.b ? w51.K : w51.M, i, 0, 0, rx1Var.Na).j();
                    break;
                }
                break;
            default:
                ht1 ht1Var = (ht1) obj;
                rx1 rx1Var2 = ht1Var.b.b;
                if (i < 50) {
                    rx1Var2.Sa(rx1Var2.w4, true);
                    break;
                } else {
                    TLRPC.Chat chat = rx1Var2.e;
                    TLRPC.User user = rx1Var2.f;
                    boolean z = this.b;
                    dl.r(rx1Var2, true, chat, user, false, false, false, z, new ue1(ht1Var, z));
                    break;
                }
        }
    }
}
