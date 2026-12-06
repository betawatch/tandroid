// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class n40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj2 b;
    public final /* synthetic */ tb3 c;

    public /* synthetic */ n40(fj2 fj2Var, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = fj2Var;
        this.c = tb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fj2 fj2Var = this.b;
                tb3 tb3Var = this.c;
                synchronized (tb3Var) {
                }
                r40 r40Var = (r40) fj2Var.c;
                String str = dkc.a;
                ic3 ic3Var = ((s84) r40Var).a.s;
                ik R = ic3Var.R((j47) ic3Var.d.e);
                ic3Var.V(R, 1013, new ec3(R, tb3Var, (byte) 15));
                break;
            default:
                fj2 fj2Var2 = this.b;
                tb3 tb3Var2 = this.c;
                r40 r40Var2 = (r40) fj2Var2.c;
                String str2 = dkc.a;
                ic3 ic3Var2 = ((s84) r40Var2).a.s;
                ik U = ic3Var2.U();
                ic3Var2.V(U, 1007, new ec3(U, tb3Var2, (byte) 10));
                break;
        }
    }
}
