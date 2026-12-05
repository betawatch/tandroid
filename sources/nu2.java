// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class nu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g27 b;
    public final /* synthetic */ f17 c;

    public /* synthetic */ nu2(g27 g27Var, f17 f17Var, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = f17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f17 f17Var = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                if (!g27Var.i()) {
                    if (g27Var.x) {
                        if (!g27.j(f17Var)) {
                            if (g27Var.h(f17Var)) {
                                g27Var.x = false;
                            }
                        }
                    }
                    g27Var.e.getClass();
                    break;
                }
                break;
            case 1:
                g27Var.g.S(f17Var, TLObject.FLAG_31, 1, a47.X(new m37((byte) 7)));
                break;
            case 2:
                g27Var.g.S(f17Var, TLObject.FLAG_31, 9, a47.X(new m37((byte) 12)));
                break;
            case 3:
                g27Var.g.S(f17Var, TLObject.FLAG_31, 7, a47.X(new m37((byte) 9)));
                break;
            case 4:
                g27Var.g.S(f17Var, TLObject.FLAG_31, 12, a47.X(new m37((byte) 11)));
                break;
            case 5:
                g27Var.g.S(f17Var, TLObject.FLAG_31, 11, a47.X(new m37((byte) 8)));
                break;
            case 6:
                g27Var.g.S(f17Var, TLObject.FLAG_31, 3, a47.X(new m37((byte) 13)));
                break;
            case 7:
                g27Var.g.S(f17Var, TLObject.FLAG_31, 1, a47.X(new m37((byte) 7)));
                break;
            case 8:
                g27Var.g.Q(f17Var, TLObject.FLAG_31);
                break;
            default:
                g27Var.g.Q(f17Var, TLObject.FLAG_31);
                break;
        }
    }
}
