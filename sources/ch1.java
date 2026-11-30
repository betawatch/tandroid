// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch1 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh1 b;

    public /* synthetic */ ch1(yh1 yh1Var, byte b) {
        this.a = b;
        this.b = yh1Var;
    }

    @Override // gfc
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
                gl.e3(new dh1(yh1Var, (byte) 0), 350L);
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
