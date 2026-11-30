// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe2 implements etb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe2 b;

    public /* synthetic */ pe2(qe2 qe2Var, byte b) {
        this.a = b;
        this.b = qe2Var;
    }

    @Override // etb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        qe2 qe2Var = this.b;
        switch (b) {
            case 0:
                xe2 xe2Var = qe2Var.a;
                xe2Var.R1.H();
                xe2Var.dismiss();
                break;
            default:
                xe2 xe2Var2 = qe2Var.a;
                xe2Var2.R1.H();
                xe2Var2.dismiss();
                break;
        }
    }
}
