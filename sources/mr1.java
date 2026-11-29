// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr1 implements hh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // hh7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = ((or1) obj).b;
                if (i > 0 && zv1Var.getParentActivity() != null) {
                    d41.b0(zv1Var).m(this.b ? c41.H : c41.J, i, 0, 0, zv1Var.Ca).j();
                    break;
                }
                break;
            default:
                nr1 nr1Var = (nr1) obj;
                zv1 zv1Var2 = nr1Var.b.b;
                if (i < 50) {
                    zv1Var2.Ia(zv1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = zv1Var2.e;
                    TLRPC.User user = zv1Var2.f;
                    boolean z = this.b;
                    jk.r(zv1Var2, true, chat, user, false, false, false, z, new yc1(nr1Var, z));
                    break;
                }
        }
    }
}
