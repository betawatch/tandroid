// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri2 implements x9c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si2 b;

    public /* synthetic */ ri2(si2 si2Var, byte b) {
        this.a = b;
        this.b = si2Var;
    }

    @Override // x9c
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        si2 si2Var = this.b;
        switch (b) {
            case 0:
                aj2 aj2Var = si2Var.a;
                aj2Var.Q1.d();
                aj2Var.dismiss();
                break;
            default:
                aj2 aj2Var2 = si2Var.a;
                aj2Var2.Q1.d();
                aj2Var2.dismiss();
                break;
        }
    }
}
