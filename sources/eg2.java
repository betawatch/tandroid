// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg2 implements yyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg2 b;

    public /* synthetic */ eg2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override // yyb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                mg2 mg2Var = fg2Var.a;
                mg2Var.N1.d();
                mg2Var.dismiss();
                break;
            default:
                mg2 mg2Var2 = fg2Var.a;
                mg2Var2.N1.d();
                mg2Var2.dismiss();
                break;
        }
    }
}
