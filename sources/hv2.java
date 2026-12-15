// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a47 b;
    public final /* synthetic */ x27 c;

    public /* synthetic */ hv2(a47 a47Var, x27 x27Var, byte b) {
        this.a = b;
        this.b = a47Var;
        this.c = x27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x27 x27Var = this.c;
        a47 a47Var = this.b;
        switch (b) {
            case 0:
                if (!a47Var.i()) {
                    if (a47Var.x) {
                        if (!a47.j(x27Var)) {
                            if (a47Var.h(x27Var)) {
                                a47Var.x = false;
                            }
                        }
                    }
                    a47Var.e.getClass();
                    break;
                }
                break;
            case 1:
                a47Var.g.S(x27Var, TLObject.FLAG_31, 1, t57.X(new f57((byte) 8)));
                break;
            case 2:
                a47Var.g.S(x27Var, TLObject.FLAG_31, 9, t57.X(new f57((byte) 13)));
                break;
            case 3:
                a47Var.g.S(x27Var, TLObject.FLAG_31, 7, t57.X(new f57((byte) 10)));
                break;
            case 4:
                a47Var.g.S(x27Var, TLObject.FLAG_31, 12, t57.X(new f57((byte) 12)));
                break;
            case 5:
                a47Var.g.S(x27Var, TLObject.FLAG_31, 11, t57.X(new f57((byte) 9)));
                break;
            case 6:
                a47Var.g.S(x27Var, TLObject.FLAG_31, 3, t57.X(new f57((byte) 14)));
                break;
            case 7:
                a47Var.g.S(x27Var, TLObject.FLAG_31, 1, t57.X(new f57((byte) 8)));
                break;
            case 8:
                a47Var.g.Q(x27Var, TLObject.FLAG_31);
                break;
            default:
                a47Var.g.Q(x27Var, TLObject.FLAG_31);
                break;
        }
    }
}
