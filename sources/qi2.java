// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi2 implements gbc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;
    public final /* synthetic */ ek1 c;

    public /* synthetic */ qi2(a52 a52Var, ek1 ek1Var, byte b) {
        this.a = b;
        this.b = a52Var;
        this.c = ek1Var;
    }

    @Override // gbc
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ek1 ek1Var = this.c;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.d();
                ek1Var.a(wallPaper);
                break;
            default:
                a52Var.d();
                ek1Var.a(wallPaper);
                break;
        }
    }
}
