// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek1 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al1 b;

    public /* synthetic */ ek1(al1 al1Var, byte b) {
        this.a = b;
        this.b = al1Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        al1 al1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                al1Var.I = wallPaper;
                al1Var.J = wallPaper;
                al1Var.K = wallPaper;
                al1Var.m1(false);
                al1Var.p1(false);
                cn.h3(new fk1(al1Var, (byte) 0), 350L);
                break;
            case 1:
                al1Var.f1((ak1) obj);
                break;
            default:
                al1Var.l1((TL_stories.TL_premium_boostsStatus) obj);
                break;
        }
    }
}
