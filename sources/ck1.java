// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;

    public /* synthetic */ ck1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                yk1Var.I = wallPaper;
                yk1Var.J = wallPaper;
                yk1Var.K = wallPaper;
                yk1Var.m1(false);
                yk1Var.p1(false);
                cn.h3(new dk1(yk1Var, (byte) 0), 350L);
                break;
            case 1:
                yk1Var.f1((yj1) obj);
                break;
            default:
                yk1Var.l1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
