// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti2 implements gbc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui2 b;

    public /* synthetic */ ti2(ui2 ui2Var, byte b) {
        this.a = b;
        this.b = ui2Var;
    }

    @Override // gbc
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ui2 ui2Var = this.b;
        switch (b) {
            case 0:
                cj2 cj2Var = ui2Var.a;
                cj2Var.Q1.d();
                cj2Var.dismiss();
                break;
            default:
                cj2 cj2Var2 = ui2Var.a;
                cj2Var2.Q1.d();
                cj2Var2.dismiss();
                break;
        }
    }
}
