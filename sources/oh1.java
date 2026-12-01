// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki1 b;

    public /* synthetic */ oh1(ki1 ki1Var, byte b) {
        this.a = b;
        this.b = ki1Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        ki1 ki1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                ki1Var.F = wallPaper;
                ki1Var.G = wallPaper;
                ki1Var.H = wallPaper;
                ki1Var.d1(false);
                ki1Var.g1(false);
                gl.e3(new ph1(ki1Var, (byte) 0), 350L);
                break;
            case 1:
                ki1Var.W0((kh1) obj);
                break;
            default:
                ki1Var.c1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
