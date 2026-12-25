// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ox2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta7 b;
    public final /* synthetic */ s97 c;

    public /* synthetic */ ox2(ta7 ta7Var, s97 s97Var, byte b) {
        this.a = b;
        this.b = ta7Var;
        this.c = s97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 12;
        s97 s97Var = this.c;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                if (!ta7Var.i()) {
                    if (ta7Var.x) {
                        if (!ta7.j(s97Var)) {
                            if (ta7Var.h(s97Var)) {
                                ta7Var.x = false;
                            }
                        }
                    }
                    ta7Var.e.getClass();
                    break;
                }
                break;
            case 1:
                ta7Var.g.S(s97Var, TLObject.FLAG_31, 1, nc7.X(new zb7(b2)));
                break;
            case 2:
                ta7Var.g.S(s97Var, TLObject.FLAG_31, 9, nc7.X(new zb7((byte) 17)));
                break;
            case 3:
                ta7Var.g.S(s97Var, TLObject.FLAG_31, 7, nc7.X(new zb7((byte) 14)));
                break;
            case 4:
                ta7Var.g.S(s97Var, TLObject.FLAG_31, 12, nc7.X(new zb7((byte) 16)));
                break;
            case 5:
                ta7Var.g.S(s97Var, TLObject.FLAG_31, 11, nc7.X(new zb7((byte) 13)));
                break;
            case 6:
                ta7Var.g.S(s97Var, TLObject.FLAG_31, 3, nc7.X(new zb7((byte) 18)));
                break;
            case 7:
                ta7Var.g.S(s97Var, TLObject.FLAG_31, 1, nc7.X(new zb7(b2)));
                break;
            case 8:
                ta7Var.g.Q(s97Var, TLObject.FLAG_31);
                break;
            default:
                ta7Var.g.Q(s97Var, TLObject.FLAG_31);
                break;
        }
    }
}
