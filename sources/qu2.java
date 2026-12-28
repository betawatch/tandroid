// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;
    public final /* synthetic */ c37 c;

    public /* synthetic */ qu2(d47 d47Var, c37 c37Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = c37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c37 c37Var = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                if (!d47Var.i()) {
                    if (d47Var.x) {
                        if (!d47.j(c37Var)) {
                            if (d47Var.h(c37Var)) {
                                d47Var.x = false;
                            }
                        }
                    }
                    d47Var.e.getClass();
                    break;
                }
                break;
            case 1:
                d47Var.g.S(c37Var, TLObject.FLAG_31, 1, x57.X(new j57((byte) 12)));
                break;
            case 2:
                d47Var.g.S(c37Var, TLObject.FLAG_31, 9, x57.X(new j57((byte) 17)));
                break;
            case 3:
                d47Var.g.S(c37Var, TLObject.FLAG_31, 7, x57.X(new j57((byte) 14)));
                break;
            case 4:
                d47Var.g.S(c37Var, TLObject.FLAG_31, 12, x57.X(new j57((byte) 16)));
                break;
            case 5:
                d47Var.g.S(c37Var, TLObject.FLAG_31, 11, x57.X(new j57((byte) 13)));
                break;
            case 6:
                d47Var.g.S(c37Var, TLObject.FLAG_31, 3, x57.X(new j57((byte) 18)));
                break;
            case 7:
                d47Var.g.S(c37Var, TLObject.FLAG_31, 1, x57.X(new j57((byte) 12)));
                break;
            case 8:
                d47Var.g.Q(c37Var, TLObject.FLAG_31);
                break;
            default:
                d47Var.g.Q(c37Var, TLObject.FLAG_31);
                break;
        }
    }
}
