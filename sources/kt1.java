// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt1 implements js7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kt1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // js7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wx1 wx1Var = ((mt1) obj).b;
                if (i > 0 && wx1Var.getParentActivity() != null) {
                    b61.b0(wx1Var).m(this.b ? a61.K : a61.M, i, 0, 0, wx1Var.Ma).j();
                    break;
                }
                break;
            default:
                lt1 lt1Var = (lt1) obj;
                wx1 wx1Var2 = lt1Var.b.b;
                if (i < 50) {
                    wx1Var2.Pa(wx1Var2.w4, true);
                    break;
                } else {
                    TLRPC.Chat chat = wx1Var2.e;
                    TLRPC.User user = wx1Var2.f;
                    boolean z = this.b;
                    el.r(wx1Var2, true, chat, user, false, false, false, z, new ye1(lt1Var, z));
                    break;
                }
        }
    }
}
