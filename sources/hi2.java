// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi2 implements iud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;
    public final /* synthetic */ yj1 c;

    public /* synthetic */ hi2(t42 t42Var, yj1 yj1Var, byte b) {
        this.a = b;
        this.b = t42Var;
        this.c = yj1Var;
    }

    @Override // iud
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        yj1 yj1Var = this.c;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.d();
                yj1Var.a(wallPaper);
                break;
            default:
                t42Var.d();
                yj1Var.a(wallPaper);
                break;
        }
    }
}
