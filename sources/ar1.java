// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar1 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ar1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // pi7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ov1 ov1Var = ((cr1) obj).b;
                if (i > 0 && ov1Var.getParentActivity() != null) {
                    p31.b0(ov1Var).m(this.b ? o31.H : o31.J, i, 0, 0, ov1Var.Da).j();
                    break;
                }
                break;
            default:
                br1 br1Var = (br1) obj;
                ov1 ov1Var2 = br1Var.b.b;
                if (i < 50) {
                    ov1Var2.Ga(ov1Var2.s4, true);
                    break;
                } else {
                    TLRPC.Chat chat = ov1Var2.e;
                    TLRPC.User user = ov1Var2.f;
                    boolean z = this.b;
                    ij.r(ov1Var2, true, chat, user, false, false, false, z, new fe1(br1Var, z));
                    break;
                }
        }
    }
}
