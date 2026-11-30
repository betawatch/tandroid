// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d07 b;
    public final /* synthetic */ cz6 c;

    public /* synthetic */ bt2(d07 d07Var, cz6 cz6Var, byte b) {
        this.a = b;
        this.b = d07Var;
        this.c = cz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cz6 cz6Var = this.c;
        d07 d07Var = this.b;
        switch (b) {
            case 0:
                if (!d07Var.i()) {
                    if (d07Var.x) {
                        if (!d07.j(cz6Var)) {
                            if (d07Var.h(cz6Var)) {
                                d07Var.x = false;
                            }
                        }
                    }
                    d07Var.e.getClass();
                    break;
                }
                break;
            case 1:
                d07Var.g.S(cz6Var, TLObject.FLAG_31, 1, x17.X(new j17((byte) 7)));
                break;
            case 2:
                d07Var.g.S(cz6Var, TLObject.FLAG_31, 9, x17.X(new j17((byte) 12)));
                break;
            case 3:
                d07Var.g.S(cz6Var, TLObject.FLAG_31, 7, x17.X(new j17((byte) 9)));
                break;
            case 4:
                d07Var.g.S(cz6Var, TLObject.FLAG_31, 12, x17.X(new j17((byte) 11)));
                break;
            case 5:
                d07Var.g.S(cz6Var, TLObject.FLAG_31, 11, x17.X(new j17((byte) 8)));
                break;
            case 6:
                d07Var.g.S(cz6Var, TLObject.FLAG_31, 3, x17.X(new j17((byte) 13)));
                break;
            case 7:
                d07Var.g.S(cz6Var, TLObject.FLAG_31, 1, x17.X(new j17((byte) 7)));
                break;
            case 8:
                d07Var.g.Q(cz6Var, TLObject.FLAG_31);
                break;
            default:
                d07Var.g.Q(cz6Var, TLObject.FLAG_31);
                break;
        }
    }
}
