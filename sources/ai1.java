// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai1 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi1 b;

    public /* synthetic */ ai1(wi1 wi1Var, byte b) {
        this.a = b;
        this.b = wi1Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        wi1 wi1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                wi1Var.F = wallPaper;
                wi1Var.G = wallPaper;
                wi1Var.H = wallPaper;
                wi1Var.e1(false);
                wi1Var.h1(false);
                hm.d3(new bi1(wi1Var, (byte) 0), 350L);
                break;
            case 1:
                wi1Var.X0((wh1) obj);
                break;
            default:
                wi1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
