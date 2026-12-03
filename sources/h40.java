// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class h40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;
    public final /* synthetic */ ob3 c;

    public /* synthetic */ h40(aj2 aj2Var, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = ob3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                aj2 aj2Var = this.b;
                ob3 ob3Var = this.c;
                synchronized (ob3Var) {
                }
                l40 l40Var = (l40) aj2Var.c;
                String str = gic.a;
                dc3 dc3Var = ((o84) l40Var).a.s;
                bk R = dc3Var.R((r37) dc3Var.d.e);
                dc3Var.V(R, 1013, new zb3(R, ob3Var, (byte) 15));
                break;
            default:
                aj2 aj2Var2 = this.b;
                ob3 ob3Var2 = this.c;
                l40 l40Var2 = (l40) aj2Var2.c;
                String str2 = gic.a;
                dc3 dc3Var2 = ((o84) l40Var2).a.s;
                bk U = dc3Var2.U();
                dc3Var2.V(U, 1007, new zb3(U, ob3Var2, (byte) 10));
                break;
        }
    }
}
