// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji1 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj1 b;

    public /* synthetic */ ji1(fj1 fj1Var, byte b) {
        this.a = b;
        this.b = fj1Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        fj1 fj1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                fj1Var.F = wallPaper;
                fj1Var.G = wallPaper;
                fj1Var.H = wallPaper;
                fj1Var.f1(false);
                fj1Var.i1(false);
                bm.h3(new ki1(fj1Var, (byte) 0), 350L);
                break;
            case 1:
                fj1Var.Y0((fi1) obj);
                break;
            default:
                fj1Var.e1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
