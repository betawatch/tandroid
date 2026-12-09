// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li1 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj1 b;

    public /* synthetic */ li1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                hj1Var.F = wallPaper;
                hj1Var.G = wallPaper;
                hj1Var.H = wallPaper;
                hj1Var.e1(false);
                hj1Var.h1(false);
                bm.g3(new mi1(hj1Var, (byte) 0), 350L);
                break;
            case 1:
                hj1Var.X0((hi1) obj);
                break;
            default:
                hj1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
