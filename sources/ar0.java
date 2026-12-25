// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr0 b;

    public /* synthetic */ ar0(jr0 jr0Var, byte b) {
        this.a = b;
        this.b = jr0Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        jr0 jr0Var = this.b;
        switch (b) {
            case 0:
                jr0Var.Y = (yj1) obj;
                break;
            default:
                cn.g3(new a30(jr0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 17));
                break;
        }
    }
}
