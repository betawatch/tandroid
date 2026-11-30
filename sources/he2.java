// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he2 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe2 b;

    public /* synthetic */ he2(xe2 xe2Var, byte b) {
        this.a = b;
        this.b = xe2Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        xe2 xe2Var = this.b;
        switch (b) {
            case 0:
                xe2Var.Y1 = (TL_stories.TL_premium_boostsStatus) obj;
                xe2Var.X1 = true;
                xe2Var.V0(true);
                xe2Var.W1 = false;
                break;
            default:
                yg1 yg1Var = (yg1) obj;
                if (xe2Var.getContext() != null) {
                    cv1 cv1Var = xe2Var.u1;
                    o56 o56Var = new o56(22, xe2Var.a, xe2Var.J0, xe2Var.getContext(), cv1Var);
                    o56Var.s1(yg1Var);
                    o56Var.r1(xe2Var.Y1, true);
                    o56Var.t1(xe2Var.u1.a());
                    o56Var.L2 = new ge2(xe2Var, (byte) 2);
                    o56Var.show();
                    break;
                }
                break;
        }
    }
}
