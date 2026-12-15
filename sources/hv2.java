// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;
    public final /* synthetic */ a37 c;

    public /* synthetic */ hv2(d47 d47Var, a37 a37Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = a37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a37 a37Var = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                if (!d47Var.i()) {
                    if (d47Var.x) {
                        if (!d47.j(a37Var)) {
                            if (d47Var.h(a37Var)) {
                                d47Var.x = false;
                            }
                        }
                    }
                    d47Var.e.getClass();
                    break;
                }
                break;
            case 1:
                d47Var.g.S(a37Var, TLObject.FLAG_31, 1, w57.X(new i57((byte) 8)));
                break;
            case 2:
                d47Var.g.S(a37Var, TLObject.FLAG_31, 9, w57.X(new i57((byte) 13)));
                break;
            case 3:
                d47Var.g.S(a37Var, TLObject.FLAG_31, 7, w57.X(new i57((byte) 10)));
                break;
            case 4:
                d47Var.g.S(a37Var, TLObject.FLAG_31, 12, w57.X(new i57((byte) 12)));
                break;
            case 5:
                d47Var.g.S(a37Var, TLObject.FLAG_31, 11, w57.X(new i57((byte) 9)));
                break;
            case 6:
                d47Var.g.S(a37Var, TLObject.FLAG_31, 3, w57.X(new i57((byte) 14)));
                break;
            case 7:
                d47Var.g.S(a37Var, TLObject.FLAG_31, 1, w57.X(new i57((byte) 8)));
                break;
            case 8:
                d47Var.g.Q(a37Var, TLObject.FLAG_31);
                break;
            default:
                d47Var.g.Q(a37Var, TLObject.FLAG_31);
                break;
        }
    }
}
