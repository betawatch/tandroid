// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w97 b;
    public final /* synthetic */ v87 c;

    public /* synthetic */ nw2(w97 w97Var, v87 v87Var, byte b) {
        this.a = b;
        this.b = w97Var;
        this.c = v87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 12;
        v87 v87Var = this.c;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                if (!w97Var.i()) {
                    if (w97Var.x) {
                        if (!w97.j(v87Var)) {
                            if (w97Var.h(v87Var)) {
                                w97Var.x = false;
                            }
                        }
                    }
                    w97Var.e.getClass();
                    break;
                }
                break;
            case 1:
                w97Var.g.S(v87Var, TLObject.FLAG_31, 1, pb7.X(new bb7(b2)));
                break;
            case 2:
                w97Var.g.S(v87Var, TLObject.FLAG_31, 9, pb7.X(new bb7((byte) 17)));
                break;
            case 3:
                w97Var.g.S(v87Var, TLObject.FLAG_31, 7, pb7.X(new bb7((byte) 14)));
                break;
            case 4:
                w97Var.g.S(v87Var, TLObject.FLAG_31, 12, pb7.X(new bb7((byte) 16)));
                break;
            case 5:
                w97Var.g.S(v87Var, TLObject.FLAG_31, 11, pb7.X(new bb7((byte) 13)));
                break;
            case 6:
                w97Var.g.S(v87Var, TLObject.FLAG_31, 3, pb7.X(new bb7((byte) 18)));
                break;
            case 7:
                w97Var.g.S(v87Var, TLObject.FLAG_31, 1, pb7.X(new bb7(b2)));
                break;
            case 8:
                w97Var.g.Q(v87Var, TLObject.FLAG_31);
                break;
            default:
                w97Var.g.Q(v87Var, TLObject.FLAG_31);
                break;
        }
    }
}
