// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki1 b;

    public /* synthetic */ oh1(ki1 ki1Var, byte b) {
        this.a = b;
        this.b = ki1Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ki1 ki1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                ki1Var.F = wallPaper;
                ki1Var.G = wallPaper;
                ki1Var.H = wallPaper;
                ki1Var.e1(false);
                ki1Var.h1(false);
                gl.e3(new ph1(ki1Var, (byte) 0), 350L);
                break;
            case 1:
                ki1Var.X0((kh1) obj);
                break;
            default:
                ki1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
