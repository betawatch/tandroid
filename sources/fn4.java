// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn4 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo4 b;

    public /* synthetic */ fn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                eo4Var.finishFragment();
                break;
            case 1:
            case 3:
                eo4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                eo4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
