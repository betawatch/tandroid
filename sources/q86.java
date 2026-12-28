// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q86 implements if2 {
    public final /* synthetic */ zm3 a;
    public final /* synthetic */ int b;

    public q86(zm3 zm3Var, int i) {
        this.a = zm3Var;
        this.b = i;
    }

    @Override // if2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        yv7.f(this.b).k(yv7.s, new Object[0]);
    }

    @Override // if2
    public final void a(qzc qzcVar) {
    }
}
