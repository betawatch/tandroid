// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf2 implements rvb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf2 b;

    public /* synthetic */ jf2(kf2 kf2Var, byte b) {
        this.a = b;
        this.b = kf2Var;
    }

    @Override // rvb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        kf2 kf2Var = this.b;
        switch (b) {
            case 0:
                rf2 rf2Var = kf2Var.a;
                rf2Var.N1.d();
                rf2Var.dismiss();
                break;
            default:
                rf2 rf2Var2 = kf2Var.a;
                rf2Var2.N1.d();
                rf2Var2.dismiss();
                break;
        }
    }
}
