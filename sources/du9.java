// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class du9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu9 b;
    public final /* synthetic */ pu9 c;

    public /* synthetic */ du9(tu9 tu9Var, pu9 pu9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = tu9Var;
        this.c = pu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                tu9 tu9Var = this.b;
                pu9 pu9Var = this.c;
                ((fqb) tu9Var.e).c(pu9Var.a);
                return;
            case 1:
                tu9 tu9Var2 = this.b;
                pu9 pu9Var2 = this.c;
                ((fqb) tu9Var2.e).c(pu9Var2.a);
                return;
            default:
                tu9 tu9Var3 = this.b;
                pu9 pu9Var3 = this.c;
                qu9 qu9Var = tu9Var3.e;
                long j = pu9Var3.a;
                fqb fqbVar = (fqb) qu9Var;
                synchronized (fqbVar) {
                    fqbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ du9(tu9 tu9Var, pu9 pu9Var, int i, byte b) {
        this.a = b;
        this.b = tu9Var;
        this.c = pu9Var;
    }
}
