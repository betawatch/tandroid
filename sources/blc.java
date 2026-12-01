// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class blc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhb b;
    public final /* synthetic */ va3 c;

    public /* synthetic */ blc(xhb xhbVar, va3 va3Var, byte b) {
        this.a = b;
        this.b = xhbVar;
        this.c = va3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xhb xhbVar = this.b;
                va3 va3Var = this.c;
                clc clcVar = (clc) xhbVar.c;
                String str = mhc.a;
                kb3 kb3Var = ((t74) clcVar).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1015, new gb3(U, va3Var, (byte) 24));
                break;
            default:
                xhb xhbVar2 = this.b;
                va3 va3Var2 = this.c;
                synchronized (va3Var2) {
                }
                clc clcVar2 = (clc) xhbVar2.c;
                String str2 = mhc.a;
                y74 y74Var = ((t74) clcVar2).a;
                kb3 kb3Var2 = y74Var.s;
                tj R = kb3Var2.R((y27) kb3Var2.d.e);
                kb3Var2.V(R, 1020, new ku2(R, va3Var2, (byte) 17));
                y74Var.S = null;
                break;
        }
    }
}
