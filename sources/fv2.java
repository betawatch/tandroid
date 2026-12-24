// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;
    public final /* synthetic */ g47 c;

    public /* synthetic */ fv2(i57 i57Var, g47 g47Var, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = g47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g47 g47Var = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                if (!i57Var.i()) {
                    if (i57Var.x) {
                        if (!i57.j(g47Var)) {
                            if (i57Var.h(g47Var)) {
                                i57Var.x = false;
                            }
                        }
                    }
                    i57Var.e.getClass();
                    break;
                }
                break;
            case 1:
                i57Var.g.S(g47Var, TLObject.FLAG_31, 1, c77.X(new o67((byte) 8)));
                break;
            case 2:
                i57Var.g.S(g47Var, TLObject.FLAG_31, 9, c77.X(new o67((byte) 13)));
                break;
            case 3:
                i57Var.g.S(g47Var, TLObject.FLAG_31, 7, c77.X(new o67((byte) 10)));
                break;
            case 4:
                i57Var.g.S(g47Var, TLObject.FLAG_31, 12, c77.X(new o67((byte) 12)));
                break;
            case 5:
                i57Var.g.S(g47Var, TLObject.FLAG_31, 11, c77.X(new o67((byte) 9)));
                break;
            case 6:
                i57Var.g.S(g47Var, TLObject.FLAG_31, 3, c77.X(new o67((byte) 14)));
                break;
            case 7:
                i57Var.g.S(g47Var, TLObject.FLAG_31, 1, c77.X(new o67((byte) 8)));
                break;
            case 8:
                i57Var.g.Q(g47Var, TLObject.FLAG_31);
                break;
            default:
                i57Var.g.Q(g47Var, TLObject.FLAG_31);
                break;
        }
    }
}
