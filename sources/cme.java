// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class cme implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l8b b;
    public final /* synthetic */ qe3 c;

    public /* synthetic */ cme(l8b l8bVar, qe3 qe3Var, byte b) {
        this.a = b;
        this.b = l8bVar;
        this.c = qe3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                l8b l8bVar = this.b;
                qe3 qe3Var = this.c;
                dme dmeVar = (dme) l8bVar.c;
                String str = ghe.a;
                ff3 ff3Var = ((nd4) dmeVar).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1015, new bf3(U, qe3Var, (byte) 28));
                break;
            default:
                l8b l8bVar2 = this.b;
                qe3 qe3Var2 = this.c;
                synchronized (qe3Var2) {
                }
                dme dmeVar2 = (dme) l8bVar2.c;
                String str2 = ghe.a;
                td4 td4Var = ((nd4) dmeVar2).a;
                ff3 ff3Var2 = td4Var.s;
                nl R = ff3Var2.R((xc7) ff3Var2.d.e);
                ff3Var2.V(R, 1020, new oq2(R, qe3Var2, (byte) 18));
                td4Var.S = null;
                break;
        }
    }
}
