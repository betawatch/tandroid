// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg2 implements czb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;
    public final /* synthetic */ li1 c;

    public /* synthetic */ cg2(f32 f32Var, li1 li1Var, byte b) {
        this.a = b;
        this.b = f32Var;
        this.c = li1Var;
    }

    @Override // czb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        li1 li1Var = this.c;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.d();
                li1Var.a(wallPaper);
                break;
            default:
                f32Var.d();
                li1Var.a(wallPaper);
                break;
        }
    }
}
