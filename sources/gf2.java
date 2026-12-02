// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf2 implements tvb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;
    public final /* synthetic */ oh1 c;

    public /* synthetic */ gf2(j22 j22Var, oh1 oh1Var, byte b) {
        this.a = b;
        this.b = j22Var;
        this.c = oh1Var;
    }

    @Override // tvb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        oh1 oh1Var = this.c;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.d();
                oh1Var.a(wallPaper);
                break;
            default:
                j22Var.d();
                oh1Var.a(wallPaper);
                break;
        }
    }
}
