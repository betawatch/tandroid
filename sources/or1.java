// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or1 implements xm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ or1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // xm7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = ((qr1) obj).b;
                if (i > 0 && zv1Var.getParentActivity() != null) {
                    j41.b0(zv1Var).m(this.b ? i41.H : i41.J, i, 0, 0, zv1Var.Ia).j();
                    break;
                }
                break;
            default:
                pr1 pr1Var = (pr1) obj;
                zv1 zv1Var2 = pr1Var.b.b;
                if (i < 50) {
                    zv1Var2.Ga(zv1Var2.t4, true);
                    break;
                } else {
                    TLRPC.Chat chat = zv1Var2.e;
                    TLRPC.User user = zv1Var2.f;
                    boolean z = this.b;
                    dk.r(zv1Var2, true, chat, user, false, false, false, z, new bf1(pr1Var, z));
                    break;
                }
        }
    }
}
