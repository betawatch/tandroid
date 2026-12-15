// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e47 b;
    public final /* synthetic */ b37 c;

    public /* synthetic */ hv2(e47 e47Var, b37 b37Var, byte b) {
        this.a = b;
        this.b = e47Var;
        this.c = b37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b37 b37Var = this.c;
        e47 e47Var = this.b;
        switch (b) {
            case 0:
                if (!e47Var.i()) {
                    if (e47Var.x) {
                        if (!e47.j(b37Var)) {
                            if (e47Var.h(b37Var)) {
                                e47Var.x = false;
                            }
                        }
                    }
                    e47Var.e.getClass();
                    break;
                }
                break;
            case 1:
                e47Var.g.S(b37Var, TLObject.FLAG_31, 1, x57.X(new j57((byte) 8)));
                break;
            case 2:
                e47Var.g.S(b37Var, TLObject.FLAG_31, 9, x57.X(new j57((byte) 13)));
                break;
            case 3:
                e47Var.g.S(b37Var, TLObject.FLAG_31, 7, x57.X(new j57((byte) 10)));
                break;
            case 4:
                e47Var.g.S(b37Var, TLObject.FLAG_31, 12, x57.X(new j57((byte) 12)));
                break;
            case 5:
                e47Var.g.S(b37Var, TLObject.FLAG_31, 11, x57.X(new j57((byte) 9)));
                break;
            case 6:
                e47Var.g.S(b37Var, TLObject.FLAG_31, 3, x57.X(new j57((byte) 14)));
                break;
            case 7:
                e47Var.g.S(b37Var, TLObject.FLAG_31, 1, x57.X(new j57((byte) 8)));
                break;
            case 8:
                e47Var.g.Q(b37Var, TLObject.FLAG_31);
                break;
            default:
                e47Var.g.Q(b37Var, TLObject.FLAG_31);
                break;
        }
    }
}
