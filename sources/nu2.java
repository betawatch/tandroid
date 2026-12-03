// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class nu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w17 b;
    public final /* synthetic */ u07 c;

    public /* synthetic */ nu2(w17 w17Var, u07 u07Var, byte b) {
        this.a = b;
        this.b = w17Var;
        this.c = u07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u07 u07Var = this.c;
        w17 w17Var = this.b;
        switch (b) {
            case 0:
                if (!w17Var.i()) {
                    if (w17Var.x) {
                        if (!w17.j(u07Var)) {
                            if (w17Var.h(u07Var)) {
                                w17Var.x = false;
                            }
                        }
                    }
                    w17Var.e.getClass();
                    break;
                }
                break;
            case 1:
                w17Var.g.S(u07Var, TLObject.FLAG_31, 1, q37.X(new c37((byte) 7)));
                break;
            case 2:
                w17Var.g.S(u07Var, TLObject.FLAG_31, 9, q37.X(new c37((byte) 12)));
                break;
            case 3:
                w17Var.g.S(u07Var, TLObject.FLAG_31, 7, q37.X(new c37((byte) 9)));
                break;
            case 4:
                w17Var.g.S(u07Var, TLObject.FLAG_31, 12, q37.X(new c37((byte) 11)));
                break;
            case 5:
                w17Var.g.S(u07Var, TLObject.FLAG_31, 11, q37.X(new c37((byte) 8)));
                break;
            case 6:
                w17Var.g.S(u07Var, TLObject.FLAG_31, 3, q37.X(new c37((byte) 13)));
                break;
            case 7:
                w17Var.g.S(u07Var, TLObject.FLAG_31, 1, q37.X(new c37((byte) 7)));
                break;
            case 8:
                w17Var.g.Q(u07Var, TLObject.FLAG_31);
                break;
            default:
                w17Var.g.Q(u07Var, TLObject.FLAG_31);
                break;
        }
    }
}
