// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf2 implements mwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;
    public final /* synthetic */ bi1 c;

    public /* synthetic */ tf2(w22 w22Var, bi1 bi1Var, byte b) {
        this.a = b;
        this.b = w22Var;
        this.c = bi1Var;
    }

    @Override // mwb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        bi1 bi1Var = this.c;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.d();
                bi1Var.a(wallPaper);
                break;
            default:
                w22Var.d();
                bi1Var.a(wallPaper);
                break;
        }
    }
}
