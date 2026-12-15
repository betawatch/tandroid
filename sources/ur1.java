// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur1 implements vl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ur1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // vl7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = ((wr1) obj).b;
                if (i > 0 && gw1Var.getParentActivity() != null) {
                    m41.b0(gw1Var).m(this.b ? l41.H : l41.J, i, 0, 0, gw1Var.Ga).j();
                    break;
                }
                break;
            default:
                vr1 vr1Var = (vr1) obj;
                gw1 gw1Var2 = vr1Var.b.b;
                if (i < 50) {
                    gw1Var2.Ea(gw1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = gw1Var2.e;
                    TLRPC.User user = gw1Var2.f;
                    boolean z = this.b;
                    dk.r(gw1Var2, true, chat, user, false, false, false, z, new ff1(vr1Var, z));
                    break;
                }
        }
    }
}
