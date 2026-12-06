// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class tv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;
    public final /* synthetic */ fw9 c;

    public /* synthetic */ tv9(jw9 jw9Var, fw9 fw9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = jw9Var;
        this.c = fw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jw9 jw9Var = this.b;
                fw9 fw9Var = this.c;
                ((zrb) jw9Var.e).c(fw9Var.a);
                return;
            case 1:
                jw9 jw9Var2 = this.b;
                fw9 fw9Var2 = this.c;
                ((zrb) jw9Var2.e).c(fw9Var2.a);
                return;
            default:
                jw9 jw9Var3 = this.b;
                fw9 fw9Var3 = this.c;
                gw9 gw9Var = jw9Var3.e;
                long j = fw9Var3.a;
                zrb zrbVar = (zrb) gw9Var;
                synchronized (zrbVar) {
                    zrbVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ tv9(jw9 jw9Var, fw9 fw9Var, int i, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = fw9Var;
    }
}
