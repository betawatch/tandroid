// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fs2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz6 b;
    public final /* synthetic */ ey6 c;

    public /* synthetic */ fs2(gz6 gz6Var, ey6 ey6Var, byte b) {
        this.a = b;
        this.b = gz6Var;
        this.c = ey6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey6 ey6Var = this.c;
        gz6 gz6Var = this.b;
        switch (b) {
            case 0:
                if (!gz6Var.i()) {
                    if (gz6Var.x) {
                        if (!gz6.j(ey6Var)) {
                            if (gz6Var.h(ey6Var)) {
                                gz6Var.x = false;
                            }
                        }
                    }
                    gz6Var.e.getClass();
                    break;
                }
                break;
            case 1:
                gz6Var.g.S(ey6Var, TLObject.FLAG_31, 1, a17.X(new m07((byte) 12)));
                break;
            case 2:
                gz6Var.g.S(ey6Var, TLObject.FLAG_31, 9, a17.X(new m07((byte) 17)));
                break;
            case 3:
                gz6Var.g.S(ey6Var, TLObject.FLAG_31, 7, a17.X(new m07((byte) 14)));
                break;
            case 4:
                gz6Var.g.S(ey6Var, TLObject.FLAG_31, 12, a17.X(new m07((byte) 16)));
                break;
            case 5:
                gz6Var.g.S(ey6Var, TLObject.FLAG_31, 11, a17.X(new m07((byte) 13)));
                break;
            case 6:
                gz6Var.g.S(ey6Var, TLObject.FLAG_31, 3, a17.X(new m07((byte) 18)));
                break;
            case 7:
                gz6Var.g.S(ey6Var, TLObject.FLAG_31, 1, a17.X(new m07((byte) 12)));
                break;
            case 8:
                gz6Var.g.Q(ey6Var, TLObject.FLAG_31);
                break;
            default:
                gz6Var.g.Q(ey6Var, TLObject.FLAG_31);
                break;
        }
    }
}
