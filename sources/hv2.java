// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g47 b;
    public final /* synthetic */ d37 c;

    public /* synthetic */ hv2(g47 g47Var, d37 d37Var, byte b) {
        this.a = b;
        this.b = g47Var;
        this.c = d37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d37 d37Var = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 0:
                if (!g47Var.i()) {
                    if (g47Var.x) {
                        if (!g47.j(d37Var)) {
                            if (g47Var.h(d37Var)) {
                                g47Var.x = false;
                            }
                        }
                    }
                    g47Var.e.getClass();
                    break;
                }
                break;
            case 1:
                g47Var.g.S(d37Var, TLObject.FLAG_31, 1, z57.X(new l57((byte) 8)));
                break;
            case 2:
                g47Var.g.S(d37Var, TLObject.FLAG_31, 9, z57.X(new l57((byte) 13)));
                break;
            case 3:
                g47Var.g.S(d37Var, TLObject.FLAG_31, 7, z57.X(new l57((byte) 10)));
                break;
            case 4:
                g47Var.g.S(d37Var, TLObject.FLAG_31, 12, z57.X(new l57((byte) 12)));
                break;
            case 5:
                g47Var.g.S(d37Var, TLObject.FLAG_31, 11, z57.X(new l57((byte) 9)));
                break;
            case 6:
                g47Var.g.S(d37Var, TLObject.FLAG_31, 3, z57.X(new l57((byte) 14)));
                break;
            case 7:
                g47Var.g.S(d37Var, TLObject.FLAG_31, 1, z57.X(new l57((byte) 8)));
                break;
            case 8:
                g47Var.g.Q(d37Var, TLObject.FLAG_31);
                break;
            default:
                g47Var.g.Q(d37Var, TLObject.FLAG_31);
                break;
        }
    }
}
