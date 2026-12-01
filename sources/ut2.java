// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class ut2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b17 b;
    public final /* synthetic */ a07 c;

    public /* synthetic */ ut2(b17 b17Var, a07 a07Var, byte b) {
        this.a = b;
        this.b = b17Var;
        this.c = a07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a07 a07Var = this.c;
        b17 b17Var = this.b;
        switch (b) {
            case 0:
                if (!b17Var.i()) {
                    if (b17Var.x) {
                        if (!b17.j(a07Var)) {
                            if (b17Var.h(a07Var)) {
                                b17Var.x = false;
                            }
                        }
                    }
                    b17Var.e.getClass();
                    break;
                }
                break;
            case 1:
                b17Var.g.S(a07Var, TLObject.FLAG_31, 1, v27.X(new h27((byte) 7)));
                break;
            case 2:
                b17Var.g.S(a07Var, TLObject.FLAG_31, 9, v27.X(new h27((byte) 12)));
                break;
            case 3:
                b17Var.g.S(a07Var, TLObject.FLAG_31, 7, v27.X(new h27((byte) 9)));
                break;
            case 4:
                b17Var.g.S(a07Var, TLObject.FLAG_31, 12, v27.X(new h27((byte) 11)));
                break;
            case 5:
                b17Var.g.S(a07Var, TLObject.FLAG_31, 11, v27.X(new h27((byte) 8)));
                break;
            case 6:
                b17Var.g.S(a07Var, TLObject.FLAG_31, 3, v27.X(new h27((byte) 13)));
                break;
            case 7:
                b17Var.g.S(a07Var, TLObject.FLAG_31, 1, v27.X(new h27((byte) 7)));
                break;
            case 8:
                b17Var.g.Q(a07Var, TLObject.FLAG_31);
                break;
            default:
                b17Var.g.Q(a07Var, TLObject.FLAG_31);
                break;
        }
    }
}
