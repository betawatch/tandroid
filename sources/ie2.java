// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie2 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye2 b;

    public /* synthetic */ ie2(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                ye2Var.Y1 = (TL_stories.TL_premium_boostsStatus) obj;
                ye2Var.X1 = true;
                ye2Var.V0(true);
                ye2Var.W1 = false;
                break;
            default:
                yg1 yg1Var = (yg1) obj;
                if (ye2Var.getContext() != null) {
                    cv1 cv1Var = ye2Var.u1;
                    s66 s66Var = new s66(22, ye2Var.a, ye2Var.J0, ye2Var.getContext(), cv1Var);
                    s66Var.s1(yg1Var);
                    s66Var.r1(ye2Var.Y1, true);
                    s66Var.t1(ye2Var.u1.a());
                    s66Var.L2 = new he2(ye2Var, (byte) 2);
                    s66Var.show();
                    break;
                }
                break;
        }
    }
}
