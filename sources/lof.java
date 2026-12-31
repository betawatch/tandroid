// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class lof implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xc9 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ lof(xc9 xc9Var, int i, long j) {
        this.b = xc9Var;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                nof nofVar = (nof) xc9Var.c;
                String str = pjf.a;
                ua3 ua3Var = ((y74) nofVar).a.s;
                cl R = ua3Var.R((k37) ua3Var.d.e);
                ua3Var.V(R, 1018, new qa3(R, i, j));
                break;
            default:
                nof nofVar2 = (nof) xc9Var.c;
                String str2 = pjf.a;
                ua3 ua3Var2 = ((y74) nofVar2).a.s;
                cl R2 = ua3Var2.R((k37) ua3Var2.d.e);
                ua3Var2.V(R2, 1021, new qa3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ lof(xc9 xc9Var, long j, int i) {
        this.b = xc9Var;
        this.c = j;
        this.d = i;
    }
}
