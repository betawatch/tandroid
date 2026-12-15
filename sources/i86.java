// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class i86 implements uf2 {
    public final /* synthetic */ om3 a;
    public final /* synthetic */ int b;

    public i86(om3 om3Var, int i) {
        this.a = om3Var;
        this.b = i;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        sv7.f(this.b).k(sv7.s, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
