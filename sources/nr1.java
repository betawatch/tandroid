// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr1 implements tj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // tj7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                bw1 bw1Var = ((pr1) obj).b;
                if (i > 0 && bw1Var.getParentActivity() != null) {
                    c41.b0(bw1Var).m(this.b ? b41.H : b41.J, i, 0, 0, bw1Var.Da).j();
                    break;
                }
                break;
            default:
                or1 or1Var = (or1) obj;
                bw1 bw1Var2 = or1Var.b.b;
                if (i < 50) {
                    bw1Var2.Ha(bw1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = bw1Var2.e;
                    TLRPC.User user = bw1Var2.f;
                    boolean z = this.b;
                    rj.r(bw1Var2, true, chat, user, false, false, false, z, new se1(or1Var, z));
                    break;
                }
        }
    }
}
