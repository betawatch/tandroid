// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ix2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ z97 c;

    public /* synthetic */ ix2(ab7 ab7Var, z97 z97Var, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = z97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z97 z97Var = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                if (!ab7Var.i()) {
                    if (ab7Var.x) {
                        if (!ab7.j(z97Var)) {
                            if (ab7Var.h(z97Var)) {
                                ab7Var.x = false;
                            }
                        }
                    }
                    ab7Var.e.getClass();
                    break;
                }
                break;
            case 1:
                ab7Var.g.S(z97Var, TLObject.FLAG_31, 1, uc7.X(new gc7((byte) 12)));
                break;
            case 2:
                ab7Var.g.S(z97Var, TLObject.FLAG_31, 9, uc7.X(new gc7((byte) 17)));
                break;
            case 3:
                ab7Var.g.S(z97Var, TLObject.FLAG_31, 7, uc7.X(new gc7((byte) 14)));
                break;
            case 4:
                ab7Var.g.S(z97Var, TLObject.FLAG_31, 12, uc7.X(new gc7((byte) 16)));
                break;
            case 5:
                ab7Var.g.S(z97Var, TLObject.FLAG_31, 11, uc7.X(new gc7((byte) 13)));
                break;
            case 6:
                ab7Var.g.S(z97Var, TLObject.FLAG_31, 3, uc7.X(new gc7((byte) 18)));
                break;
            case 7:
                ab7Var.g.S(z97Var, TLObject.FLAG_31, 1, uc7.X(new gc7((byte) 12)));
                break;
            case 8:
                ab7Var.g.Q(z97Var, TLObject.FLAG_31);
                break;
            default:
                ab7Var.g.Q(z97Var, TLObject.FLAG_31);
                break;
        }
    }
}
