// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf2 implements lwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;
    public final /* synthetic */ bi1 c;

    public /* synthetic */ tf2(w22 w22Var, bi1 bi1Var, byte b) {
        this.a = b;
        this.b = w22Var;
        this.c = bi1Var;
    }

    @Override // lwb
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
