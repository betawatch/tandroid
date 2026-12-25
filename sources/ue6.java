// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ue6 implements yh2 {
    public final /* synthetic */ eq3 a;
    public final /* synthetic */ int b;

    public ue6(eq3 eq3Var, int i) {
        this.a = eq3Var;
        this.b = i;
    }

    @Override // yh2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        v28.f(this.b).k(v28.s, new Object[0]);
    }

    @Override // yh2
    public final void a(TLRPC.User user) {
    }
}
