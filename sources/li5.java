// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li5 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl5 b;

    public /* synthetic */ li5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pl5 pl5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    kq7.w1(pl5Var.m1.a).f4(updates, false);
                } else {
                    pl5Var.getClass();
                }
                an.h3(new ei5(pl5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    kq7.w1(pl5Var.m1.a).f4(updates, false);
                    break;
                }
                break;
        }
    }
}
