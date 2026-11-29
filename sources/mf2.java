// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf2 implements rtb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nf2 b;

    public /* synthetic */ mf2(nf2 nf2Var, byte b) {
        this.a = b;
        this.b = nf2Var;
    }

    @Override // rtb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        nf2 nf2Var = this.b;
        switch (b) {
            case 0:
                uf2 uf2Var = nf2Var.a;
                uf2Var.R1.H();
                uf2Var.dismiss();
                break;
            default:
                uf2 uf2Var2 = nf2Var.a;
                uf2Var2.R1.H();
                uf2Var2.dismiss();
                break;
        }
    }
}
