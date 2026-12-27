// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class bme implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ l8b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ bme(l8b l8bVar, int i, long j) {
        this.b = l8bVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        l8b l8bVar = this.b;
        switch (b) {
            case 0:
                dme dmeVar = (dme) l8bVar.c;
                String str = ghe.a;
                ff3 ff3Var = ((nd4) dmeVar).a.s;
                nl R = ff3Var.R((xc7) ff3Var.d.e);
                ff3Var.V(R, 1018, new bf3(R, i, j));
                break;
            default:
                dme dmeVar2 = (dme) l8bVar.c;
                String str2 = ghe.a;
                ff3 ff3Var2 = ((nd4) dmeVar2).a.s;
                nl R2 = ff3Var2.R((xc7) ff3Var2.d.e);
                ff3Var2.V(R2, 1021, new bf3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ bme(l8b l8bVar, long j, int i) {
        this.b = l8bVar;
        this.c = j;
        this.d = i;
    }
}
