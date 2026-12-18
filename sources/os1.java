// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os1 implements lr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ os1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // lr7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zw1 zw1Var = ((qs1) obj).b;
                if (i > 0 && zw1Var.getParentActivity() != null) {
                    d51.b0(zw1Var).m(this.b ? c51.K : c51.M, i, 0, 0, zw1Var.Ka).j();
                    break;
                }
                break;
            default:
                ps1 ps1Var = (ps1) obj;
                zw1 zw1Var2 = ps1Var.b.b;
                if (i < 50) {
                    zw1Var2.La(zw1Var2.v4, true);
                    break;
                } else {
                    TLRPC.Chat chat = zw1Var2.e;
                    TLRPC.User user = zw1Var2.f;
                    boolean z = this.b;
                    ek.r(zw1Var2, true, chat, user, false, false, false, z, new wf1(ps1Var, z));
                    break;
                }
        }
    }
}
