// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy9 b;
    public final /* synthetic */ cy9 c;

    public /* synthetic */ qx9(gy9 gy9Var, cy9 cy9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = gy9Var;
        this.c = cy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gy9 gy9Var = this.b;
                cy9 cy9Var = this.c;
                ((nub) gy9Var.e).c(cy9Var.a);
                return;
            case 1:
                gy9 gy9Var2 = this.b;
                cy9 cy9Var2 = this.c;
                ((nub) gy9Var2.e).c(cy9Var2.a);
                return;
            default:
                gy9 gy9Var3 = this.b;
                cy9 cy9Var3 = this.c;
                dy9 dy9Var = gy9Var3.e;
                long j = cy9Var3.a;
                nub nubVar = (nub) dy9Var;
                synchronized (nubVar) {
                    nubVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ qx9(gy9 gy9Var, cy9 cy9Var, int i, byte b) {
        this.a = b;
        this.b = gy9Var;
        this.c = cy9Var;
    }
}
