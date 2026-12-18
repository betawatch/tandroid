// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh2 implements e9c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d42 b;
    public final /* synthetic */ gj1 c;

    public /* synthetic */ nh2(d42 d42Var, gj1 gj1Var, byte b) {
        this.a = b;
        this.b = d42Var;
        this.c = gj1Var;
    }

    @Override // e9c
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        gj1 gj1Var = this.c;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.d();
                gj1Var.a(wallPaper);
                break;
            default:
                d42Var.d();
                gj1Var.a(wallPaper);
                break;
        }
    }
}
