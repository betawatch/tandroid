// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u26 implements vd2 {
    public final /* synthetic */ dk3 a;
    public final /* synthetic */ int b;

    public u26(dk3 dk3Var, int i) {
        this.a = dk3Var;
        this.b = i;
    }

    @Override // vd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ep7.f(this.b).k(ep7.s, new Object[0]);
    }

    @Override // vd2
    public final void a(TLRPC.User user) {
    }
}
