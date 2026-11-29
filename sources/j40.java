// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class j40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz6 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ j40(nz6 nz6Var, Exception exc, byte b) {
        this.a = b;
        this.b = nz6Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        nz6 nz6Var = this.b;
        switch (b) {
            case 0:
                o40 o40Var = (o40) nz6Var.c;
                String str = ifc.a;
                mb3 mb3Var = ((q74) o40Var).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1029, new ib3(U, exc, (byte) 5));
                break;
            default:
                o40 o40Var2 = (o40) nz6Var.c;
                String str2 = ifc.a;
                mb3 mb3Var2 = ((q74) o40Var2).a.s;
                uk U2 = mb3Var2.U();
                mb3Var2.V(U2, 1014, new ib3(U2, exc, (byte) 27));
                break;
        }
    }
}
