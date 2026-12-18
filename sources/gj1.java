// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj1 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck1 b;

    public /* synthetic */ gj1(ck1 ck1Var, byte b) {
        this.a = b;
        this.b = ck1Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        ck1 ck1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                ck1Var.I = wallPaper;
                ck1Var.J = wallPaper;
                ck1Var.K = wallPaper;
                ck1Var.m1(false);
                ck1Var.p1(false);
                cm.g3(new hj1(ck1Var, (byte) 0), 350L);
                break;
            case 1:
                ck1Var.f1((cj1) obj);
                break;
            default:
                ck1Var.l1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
