// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i76 implements lf2 {
    public final /* synthetic */ am3 a;
    public final /* synthetic */ int b;

    public i76(am3 am3Var, int i) {
        this.a = am3Var;
        this.b = i;
    }

    @Override // lf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ru7.f(this.b).k(ru7.s, new Object[0]);
    }

    @Override // lf2
    public final void a(TLRPC.User user) {
    }
}
