// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class k40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz6 b;
    public final /* synthetic */ xa3 c;

    public /* synthetic */ k40(nz6 nz6Var, xa3 xa3Var, byte b) {
        this.a = b;
        this.b = nz6Var;
        this.c = xa3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nz6 nz6Var = this.b;
                xa3 xa3Var = this.c;
                synchronized (xa3Var) {
                }
                o40 o40Var = (o40) nz6Var.c;
                String str = ifc.a;
                mb3 mb3Var = ((q74) o40Var).a.s;
                uk R = mb3Var.R((s17) mb3Var.d.e);
                mb3Var.V(R, 1013, new ib3(R, xa3Var, (byte) 15));
                break;
            default:
                nz6 nz6Var2 = this.b;
                xa3 xa3Var2 = this.c;
                o40 o40Var2 = (o40) nz6Var2.c;
                String str2 = ifc.a;
                mb3 mb3Var2 = ((q74) o40Var2).a.s;
                uk U = mb3Var2.U();
                mb3Var2.V(U, 1007, new ib3(U, xa3Var2, (byte) 10));
                break;
        }
    }
}
