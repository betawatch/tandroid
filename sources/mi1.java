// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi1 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij1 b;

    public /* synthetic */ mi1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                ij1Var.F = wallPaper;
                ij1Var.G = wallPaper;
                ij1Var.H = wallPaper;
                ij1Var.f1(false);
                ij1Var.i1(false);
                bm.g3(new ni1(ij1Var, (byte) 0), 350L);
                break;
            case 1:
                ij1Var.Y0((ii1) obj);
                break;
            default:
                ij1Var.e1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
