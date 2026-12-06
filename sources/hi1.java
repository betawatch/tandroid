// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi1 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj1 b;

    public /* synthetic */ hi1(dj1 dj1Var, byte b) {
        this.a = b;
        this.b = dj1Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        dj1 dj1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                dj1Var.F = wallPaper;
                dj1Var.G = wallPaper;
                dj1Var.H = wallPaper;
                dj1Var.e1(false);
                dj1Var.h1(false);
                ul.f3(new ii1(dj1Var, (byte) 0), 350L);
                break;
            case 1:
                dj1Var.X0((di1) obj);
                break;
            default:
                dj1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
