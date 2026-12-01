// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class u30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2 b;
    public final /* synthetic */ va3 c;

    public /* synthetic */ u30(ni2 ni2Var, va3 va3Var, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = va3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ni2 ni2Var = this.b;
                va3 va3Var = this.c;
                synchronized (va3Var) {
                }
                y30 y30Var = (y30) ni2Var.c;
                String str = jhc.a;
                kb3 kb3Var = ((u74) y30Var).a.s;
                tj R = kb3Var.R((z27) kb3Var.d.e);
                kb3Var.V(R, 1013, new gb3(R, va3Var, (byte) 15));
                break;
            default:
                ni2 ni2Var2 = this.b;
                va3 va3Var2 = this.c;
                y30 y30Var2 = (y30) ni2Var2.c;
                String str2 = jhc.a;
                kb3 kb3Var2 = ((u74) y30Var2).a.s;
                tj U = kb3Var2.U();
                kb3Var2.V(U, 1007, new gb3(U, va3Var2, (byte) 10));
                break;
        }
    }
}
