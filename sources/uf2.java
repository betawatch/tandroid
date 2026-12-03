// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf2 implements lwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;
    public final /* synthetic */ ci1 c;

    public /* synthetic */ uf2(x22 x22Var, ci1 ci1Var, byte b) {
        this.a = b;
        this.b = x22Var;
        this.c = ci1Var;
    }

    @Override // lwb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ci1 ci1Var = this.c;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                x22Var.d();
                ci1Var.a(wallPaper);
                break;
            default:
                x22Var.d();
                ci1Var.a(wallPaper);
                break;
        }
    }
}
