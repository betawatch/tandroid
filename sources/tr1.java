// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr1 implements zj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // zj7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = ((vr1) obj).b;
                if (i > 0 && gw1Var.getParentActivity() != null) {
                    h41.b0(gw1Var).m(this.b ? g41.H : g41.J, i, 0, 0, gw1Var.Da).j();
                    break;
                }
                break;
            default:
                ur1 ur1Var = (ur1) obj;
                gw1 gw1Var2 = ur1Var.b.b;
                if (i < 50) {
                    gw1Var2.Ha(gw1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = gw1Var2.e;
                    TLRPC.User user = gw1Var2.f;
                    boolean z = this.b;
                    xj.r(gw1Var2, true, chat, user, false, false, false, z, new gf1(ur1Var, z));
                    break;
                }
        }
    }
}
