// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class g40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ g40(aj2 aj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                l40 l40Var = (l40) aj2Var.c;
                String str = gic.a;
                dc3 dc3Var = ((o84) l40Var).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1029, new zb3(U, exc, (byte) 5));
                break;
            default:
                l40 l40Var2 = (l40) aj2Var.c;
                String str2 = gic.a;
                dc3 dc3Var2 = ((o84) l40Var2).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1014, new zb3(U2, exc, (byte) 27));
                break;
        }
    }
}
