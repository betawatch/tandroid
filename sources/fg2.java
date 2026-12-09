// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg2 implements czb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg2 b;

    public /* synthetic */ fg2(gg2 gg2Var, byte b) {
        this.a = b;
        this.b = gg2Var;
    }

    @Override // czb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        gg2 gg2Var = this.b;
        switch (b) {
            case 0:
                ng2 ng2Var = gg2Var.a;
                ng2Var.N1.d();
                ng2Var.dismiss();
                break;
            default:
                ng2 ng2Var2 = gg2Var.a;
                ng2Var2.N1.d();
                ng2Var2.dismiss();
                break;
        }
    }
}
