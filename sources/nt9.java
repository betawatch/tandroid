// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du9 b;
    public final /* synthetic */ zt9 c;

    public /* synthetic */ nt9(du9 du9Var, zt9 zt9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = du9Var;
        this.c = zt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                du9 du9Var = this.b;
                zt9 zt9Var = this.c;
                ((mpb) du9Var.e).c(zt9Var.a);
                return;
            case 1:
                du9 du9Var2 = this.b;
                zt9 zt9Var2 = this.c;
                ((mpb) du9Var2.e).c(zt9Var2.a);
                return;
            default:
                du9 du9Var3 = this.b;
                zt9 zt9Var3 = this.c;
                au9 au9Var = du9Var3.e;
                long j = zt9Var3.a;
                mpb mpbVar = (mpb) au9Var;
                synchronized (mpbVar) {
                    mpbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ nt9(du9 du9Var, zt9 zt9Var, int i, byte b) {
        this.a = b;
        this.b = du9Var;
        this.c = zt9Var;
    }
}
