// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk2 b;
    public final /* synthetic */ ud3 c;

    public /* synthetic */ d50(yk2 yk2Var, ud3 ud3Var, byte b) {
        this.a = b;
        this.b = yk2Var;
        this.c = ud3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yk2 yk2Var = this.b;
                ud3 ud3Var = this.c;
                synchronized (ud3Var) {
                }
                h50 h50Var = (h50) yk2Var.c;
                String str = ovc.a;
                je3 je3Var = ((pc4) h50Var).a.s;
                pk R = je3Var.R((sb7) je3Var.d.e);
                je3Var.V(R, 1013, new fe3(R, ud3Var, (byte) 19));
                break;
            default:
                yk2 yk2Var2 = this.b;
                ud3 ud3Var2 = this.c;
                h50 h50Var2 = (h50) yk2Var2.c;
                String str2 = ovc.a;
                je3 je3Var2 = ((pc4) h50Var2).a.s;
                pk U = je3Var2.U();
                je3Var2.V(U, 1007, new fe3(U, ud3Var2, (byte) 14));
                break;
        }
    }
}
