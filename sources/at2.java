// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class at2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz6 b;
    public final /* synthetic */ by6 c;

    public /* synthetic */ at2(cz6 cz6Var, by6 by6Var, byte b) {
        this.a = b;
        this.b = cz6Var;
        this.c = by6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 27;
        by6 by6Var = this.c;
        cz6 cz6Var = this.b;
        switch (b) {
            case 0:
                if (!cz6Var.i()) {
                    if (cz6Var.x) {
                        if (!cz6.j(by6Var)) {
                            if (cz6Var.h(by6Var)) {
                                cz6Var.x = false;
                            }
                        }
                    }
                    cz6Var.e.getClass();
                    break;
                }
                break;
            case 1:
                cz6Var.g.S(by6Var, TLObject.FLAG_31, 1, w07.X(new wr6(b2)));
                break;
            case 2:
                cz6Var.g.S(by6Var, TLObject.FLAG_31, 9, w07.X(new l07((byte) 2)));
                break;
            case 3:
                cz6Var.g.S(by6Var, TLObject.FLAG_31, 7, w07.X(new wr6((byte) 29)));
                break;
            case 4:
                cz6Var.g.S(by6Var, TLObject.FLAG_31, 12, w07.X(new l07((byte) 1)));
                break;
            case 5:
                cz6Var.g.S(by6Var, TLObject.FLAG_31, 11, w07.X(new wr6((byte) 28)));
                break;
            case 6:
                cz6Var.g.S(by6Var, TLObject.FLAG_31, 3, w07.X(new l07((byte) 3)));
                break;
            case 7:
                cz6Var.g.S(by6Var, TLObject.FLAG_31, 1, w07.X(new wr6(b2)));
                break;
            case 8:
                cz6Var.g.Q(by6Var, TLObject.FLAG_31);
                break;
            default:
                cz6Var.g.Q(by6Var, TLObject.FLAG_31);
                break;
        }
    }
}
