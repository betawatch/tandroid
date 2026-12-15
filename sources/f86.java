// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f86 implements uf2 {
    public final /* synthetic */ nm3 a;
    public final /* synthetic */ int b;

    public f86(nm3 nm3Var, int i) {
        this.a = nm3Var;
        this.b = i;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ov7.f(this.b).k(ov7.s, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
