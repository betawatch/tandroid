// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class m40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ m40(fj2 fj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = fj2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        fj2 fj2Var = this.b;
        switch (b) {
            case 0:
                r40 r40Var = (r40) fj2Var.c;
                String str = dkc.a;
                ic3 ic3Var = ((s84) r40Var).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1029, new ec3(U, exc, (byte) 5));
                break;
            default:
                r40 r40Var2 = (r40) fj2Var.c;
                String str2 = dkc.a;
                ic3 ic3Var2 = ((s84) r40Var2).a.s;
                ik U2 = ic3Var2.U();
                ic3Var2.V(U2, 1014, new ec3(U2, exc, (byte) 27));
                break;
        }
    }
}
