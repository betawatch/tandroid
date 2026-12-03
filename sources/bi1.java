// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi1 b;

    public /* synthetic */ bi1(xi1 xi1Var, byte b) {
        this.a = b;
        this.b = xi1Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        xi1 xi1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                xi1Var.F = wallPaper;
                xi1Var.G = wallPaper;
                xi1Var.H = wallPaper;
                xi1Var.e1(false);
                xi1Var.h1(false);
                ol.e3(new ci1(xi1Var, (byte) 0), 350L);
                break;
            case 1:
                xi1Var.X0((xh1) obj);
                break;
            default:
                xi1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
