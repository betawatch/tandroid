// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ut2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c17 b;
    public final /* synthetic */ b07 c;

    public /* synthetic */ ut2(c17 c17Var, b07 b07Var, byte b) {
        this.a = b;
        this.b = c17Var;
        this.c = b07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b07 b07Var = this.c;
        c17 c17Var = this.b;
        switch (b) {
            case 0:
                if (!c17Var.i()) {
                    if (c17Var.x) {
                        if (!c17.j(b07Var)) {
                            if (c17Var.h(b07Var)) {
                                c17Var.x = false;
                            }
                        }
                    }
                    c17Var.e.getClass();
                    break;
                }
                break;
            case 1:
                c17Var.g.S(b07Var, TLObject.FLAG_31, 1, w27.X(new i27((byte) 7)));
                break;
            case 2:
                c17Var.g.S(b07Var, TLObject.FLAG_31, 9, w27.X(new i27((byte) 12)));
                break;
            case 3:
                c17Var.g.S(b07Var, TLObject.FLAG_31, 7, w27.X(new i27((byte) 9)));
                break;
            case 4:
                c17Var.g.S(b07Var, TLObject.FLAG_31, 12, w27.X(new i27((byte) 11)));
                break;
            case 5:
                c17Var.g.S(b07Var, TLObject.FLAG_31, 11, w27.X(new i27((byte) 8)));
                break;
            case 6:
                c17Var.g.S(b07Var, TLObject.FLAG_31, 3, w27.X(new i27((byte) 13)));
                break;
            case 7:
                c17Var.g.S(b07Var, TLObject.FLAG_31, 1, w27.X(new i27((byte) 7)));
                break;
            case 8:
                c17Var.g.Q(b07Var, TLObject.FLAG_31);
                break;
            default:
                c17Var.g.Q(b07Var, TLObject.FLAG_31);
                break;
        }
    }
}
