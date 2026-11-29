// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef2 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf2 b;

    public /* synthetic */ ef2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        uf2 uf2Var = this.b;
        switch (b) {
            case 0:
                uf2Var.Y1 = (TL_stories.TL_premium_boostsStatus) obj;
                uf2Var.X1 = true;
                uf2Var.V0(true);
                uf2Var.W1 = false;
                break;
            default:
                wh1 wh1Var = (wh1) obj;
                if (uf2Var.getContext() != null) {
                    zv1 zv1Var = uf2Var.u1;
                    j66 j66Var = new j66(22, uf2Var.a, uf2Var.J0, uf2Var.getContext(), zv1Var);
                    j66Var.s1(wh1Var);
                    j66Var.r1(uf2Var.Y1, true);
                    j66Var.t1(uf2Var.u1.a());
                    j66Var.L2 = new df2(uf2Var, (byte) 2);
                    j66Var.show();
                    break;
                }
                break;
        }
    }
}
