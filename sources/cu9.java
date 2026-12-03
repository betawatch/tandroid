// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su9 b;
    public final /* synthetic */ ou9 c;

    public /* synthetic */ cu9(su9 su9Var, ou9 ou9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = su9Var;
        this.c = ou9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                su9 su9Var = this.b;
                ou9 ou9Var = this.c;
                ((eqb) su9Var.e).c(ou9Var.a);
                return;
            case 1:
                su9 su9Var2 = this.b;
                ou9 ou9Var2 = this.c;
                ((eqb) su9Var2.e).c(ou9Var2.a);
                return;
            default:
                su9 su9Var3 = this.b;
                ou9 ou9Var3 = this.c;
                pu9 pu9Var = su9Var3.e;
                long j = ou9Var3.a;
                eqb eqbVar = (eqb) pu9Var;
                synchronized (eqbVar) {
                    eqbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ cu9(su9 su9Var, ou9 ou9Var, int i, byte b) {
        this.a = b;
        this.b = su9Var;
        this.c = ou9Var;
    }
}
