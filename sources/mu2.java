// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u17 b;
    public final /* synthetic */ t07 c;

    public /* synthetic */ mu2(u17 u17Var, t07 t07Var, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = t07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t07 t07Var = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                if (!u17Var.i()) {
                    if (u17Var.x) {
                        if (!u17.j(t07Var)) {
                            if (u17Var.h(t07Var)) {
                                u17Var.x = false;
                            }
                        }
                    }
                    u17Var.e.getClass();
                    break;
                }
                break;
            case 1:
                u17Var.g.S(t07Var, TLObject.FLAG_31, 1, o37.X(new a37((byte) 7)));
                break;
            case 2:
                u17Var.g.S(t07Var, TLObject.FLAG_31, 9, o37.X(new a37((byte) 12)));
                break;
            case 3:
                u17Var.g.S(t07Var, TLObject.FLAG_31, 7, o37.X(new a37((byte) 9)));
                break;
            case 4:
                u17Var.g.S(t07Var, TLObject.FLAG_31, 12, o37.X(new a37((byte) 11)));
                break;
            case 5:
                u17Var.g.S(t07Var, TLObject.FLAG_31, 11, o37.X(new a37((byte) 8)));
                break;
            case 6:
                u17Var.g.S(t07Var, TLObject.FLAG_31, 3, o37.X(new a37((byte) 13)));
                break;
            case 7:
                u17Var.g.S(t07Var, TLObject.FLAG_31, 1, o37.X(new a37((byte) 7)));
                break;
            case 8:
                u17Var.g.Q(t07Var, TLObject.FLAG_31);
                break;
            default:
                u17Var.g.Q(t07Var, TLObject.FLAG_31);
                break;
        }
    }
}
