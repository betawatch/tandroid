// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk2 b;
    public final /* synthetic */ ewe c;

    public /* synthetic */ f50(yk2 yk2Var, ewe eweVar, byte b) {
        this.a = b;
        this.b = yk2Var;
        this.c = eweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ewe eweVar = this.c;
        yk2 yk2Var = this.b;
        switch (b) {
            case 0:
                h50 h50Var = (h50) yk2Var.c;
                String str = ovc.a;
                je3 je3Var = ((pc4) h50Var).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1032, new ie3(U, eweVar, (byte) 11));
                break;
            default:
                h50 h50Var2 = (h50) yk2Var.c;
                String str2 = ovc.a;
                je3 je3Var2 = ((pc4) h50Var2).a.s;
                pk U2 = je3Var2.U();
                je3Var2.V(U2, 1031, new fe3(U2, eweVar, (byte) 24));
                break;
        }
    }
}
