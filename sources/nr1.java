// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr1 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nr1(byte b, Object obj, boolean z) {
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
                bw1 bw1Var = ((pr1) obj).b;
                if (i > 0 && bw1Var.getParentActivity() != null) {
                    b41.b0(bw1Var).m(this.b ? a41.H : a41.J, i, 0, 0, bw1Var.Da).j();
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
                    qj.r(bw1Var2, true, chat, user, false, false, false, z, new re1(or1Var, z));
                    break;
                }
        }
    }
}
