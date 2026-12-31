// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class us9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt9 b;
    public final /* synthetic */ ht9 c;

    public /* synthetic */ us9(kt9 kt9Var, ht9 ht9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = kt9Var;
        this.c = ht9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e.c(this.c.a);
                return;
            case 1:
                this.b.e.c(this.c.a);
                return;
            default:
                kt9 kt9Var = this.b;
                ht9 ht9Var = this.c;
                ere ereVar = kt9Var.e;
                long j = ht9Var.a;
                synchronized (ereVar) {
                    ereVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ us9(kt9 kt9Var, ht9 ht9Var, int i, byte b) {
        this.a = b;
        this.b = kt9Var;
        this.c = ht9Var;
    }
}
