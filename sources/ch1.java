// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch1 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh1 b;

    public /* synthetic */ ch1(yh1 yh1Var, byte b) {
        this.a = b;
        this.b = yh1Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        yh1 yh1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                yh1Var.F = wallPaper;
                yh1Var.G = wallPaper;
                yh1Var.H = wallPaper;
                yh1Var.d1(false);
                yh1Var.g1(false);
                hl.e3(new dh1(yh1Var, (byte) 0), 350L);
                break;
            case 1:
                yh1Var.W0((yg1) obj);
                break;
            default:
                yh1Var.c1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
