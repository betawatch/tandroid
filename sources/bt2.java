// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class bt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n17 b;
    public final /* synthetic */ l07 c;

    public /* synthetic */ bt2(n17 n17Var, l07 l07Var, byte b) {
        this.a = b;
        this.b = n17Var;
        this.c = l07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l07 l07Var = this.c;
        n17 n17Var = this.b;
        switch (b) {
            case 0:
                if (!n17Var.i()) {
                    if (n17Var.x) {
                        if (!n17.j(l07Var)) {
                            if (n17Var.h(l07Var)) {
                                n17Var.x = false;
                            }
                        }
                    }
                    n17Var.e.getClass();
                    break;
                }
                break;
            case 1:
                n17Var.g.S(l07Var, TLObject.FLAG_31, 1, i37.X(new u27((byte) 12)));
                break;
            case 2:
                n17Var.g.S(l07Var, TLObject.FLAG_31, 9, i37.X(new u27((byte) 17)));
                break;
            case 3:
                n17Var.g.S(l07Var, TLObject.FLAG_31, 7, i37.X(new u27((byte) 14)));
                break;
            case 4:
                n17Var.g.S(l07Var, TLObject.FLAG_31, 12, i37.X(new u27((byte) 16)));
                break;
            case 5:
                n17Var.g.S(l07Var, TLObject.FLAG_31, 11, i37.X(new u27((byte) 13)));
                break;
            case 6:
                n17Var.g.S(l07Var, TLObject.FLAG_31, 3, i37.X(new u27((byte) 18)));
                break;
            case 7:
                n17Var.g.S(l07Var, TLObject.FLAG_31, 1, i37.X(new u27((byte) 12)));
                break;
            case 8:
                n17Var.g.Q(l07Var, TLObject.FLAG_31);
                break;
            default:
                n17Var.g.Q(l07Var, TLObject.FLAG_31);
                break;
        }
    }
}
