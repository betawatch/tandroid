// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class rnc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bec b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ rnc(bec becVar, int i, long j) {
        this.b = becVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        bec becVar = this.b;
        switch (b) {
            case 0:
                tnc tncVar = (tnc) becVar.c;
                String str = dkc.a;
                ic3 ic3Var = ((s84) tncVar).a.s;
                ik R = ic3Var.R((j47) ic3Var.d.e);
                ic3Var.V(R, 1018, new ec3(R, i, j));
                break;
            default:
                tnc tncVar2 = (tnc) becVar.c;
                String str2 = dkc.a;
                ic3 ic3Var2 = ((s84) tncVar2).a.s;
                ik R2 = ic3Var2.R((j47) ic3Var2.d.e);
                ic3Var2.V(R2, 1021, new ec3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ rnc(bec becVar, long j, int i) {
        this.b = becVar;
        this.c = j;
        this.d = i;
    }
}
