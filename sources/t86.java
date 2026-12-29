// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t86 implements jf2 {
    public final /* synthetic */ an3 a;
    public final /* synthetic */ int b;

    public t86(an3 an3Var, int i) {
        this.a = an3Var;
        this.b = i;
    }

    @Override // jf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ex7.f(this.b).k(ex7.s, new Object[0]);
    }

    @Override // jf2
    public final void a(k2d k2dVar) {
    }
}
