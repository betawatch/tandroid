// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi1 b;

    public /* synthetic */ ci1(yi1 yi1Var, byte b) {
        this.a = b;
        this.b = yi1Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        yi1 yi1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                yi1Var.F = wallPaper;
                yi1Var.G = wallPaper;
                yi1Var.H = wallPaper;
                yi1Var.e1(false);
                yi1Var.h1(false);
                pl.f3(new di1(yi1Var, (byte) 0), 350L);
                break;
            case 1:
                yi1Var.X0((yh1) obj);
                break;
            default:
                yi1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
