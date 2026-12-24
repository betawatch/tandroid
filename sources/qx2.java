// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib7 b;
    public final /* synthetic */ ha7 c;

    public /* synthetic */ qx2(ib7 ib7Var, ha7 ha7Var, byte b) {
        this.a = b;
        this.b = ib7Var;
        this.c = ha7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 12;
        ha7 ha7Var = this.c;
        ib7 ib7Var = this.b;
        switch (b) {
            case 0:
                if (!ib7Var.i()) {
                    if (ib7Var.x) {
                        if (!ib7.j(ha7Var)) {
                            if (ib7Var.h(ha7Var)) {
                                ib7Var.x = false;
                            }
                        }
                    }
                    ib7Var.e.getClass();
                    break;
                }
                break;
            case 1:
                ib7Var.g.S(ha7Var, TLObject.FLAG_31, 1, cd7.X(new oc7(b2)));
                break;
            case 2:
                ib7Var.g.S(ha7Var, TLObject.FLAG_31, 9, cd7.X(new oc7((byte) 17)));
                break;
            case 3:
                ib7Var.g.S(ha7Var, TLObject.FLAG_31, 7, cd7.X(new oc7((byte) 14)));
                break;
            case 4:
                ib7Var.g.S(ha7Var, TLObject.FLAG_31, 12, cd7.X(new oc7((byte) 16)));
                break;
            case 5:
                ib7Var.g.S(ha7Var, TLObject.FLAG_31, 11, cd7.X(new oc7((byte) 13)));
                break;
            case 6:
                ib7Var.g.S(ha7Var, TLObject.FLAG_31, 3, cd7.X(new oc7((byte) 18)));
                break;
            case 7:
                ib7Var.g.S(ha7Var, TLObject.FLAG_31, 1, cd7.X(new oc7(b2)));
                break;
            case 8:
                ib7Var.g.Q(ha7Var, TLObject.FLAG_31);
                break;
            default:
                ib7Var.g.Q(ha7Var, TLObject.FLAG_31);
                break;
        }
    }
}
