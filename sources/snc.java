// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class snc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bec b;
    public final /* synthetic */ tb3 c;

    public /* synthetic */ snc(bec becVar, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = becVar;
        this.c = tb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bec becVar = this.b;
                tb3 tb3Var = this.c;
                tnc tncVar = (tnc) becVar.c;
                String str = dkc.a;
                ic3 ic3Var = ((s84) tncVar).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1015, new ec3(U, tb3Var, (byte) 24));
                break;
            default:
                bec becVar2 = this.b;
                tb3 tb3Var2 = this.c;
                synchronized (tb3Var2) {
                }
                tnc tncVar2 = (tnc) becVar2.c;
                String str2 = dkc.a;
                x84 x84Var = ((s84) tncVar2).a;
                ic3 ic3Var2 = x84Var.s;
                ik R = ic3Var2.R((j47) ic3Var2.d.e);
                ic3Var2.V(R, 1020, new yv2(R, tb3Var2, (byte) 16));
                x84Var.S = null;
                break;
        }
    }
}
