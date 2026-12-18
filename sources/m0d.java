// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iga b;
    public final /* synthetic */ ud3 c;

    public /* synthetic */ m0d(iga igaVar, ud3 ud3Var, byte b) {
        this.a = b;
        this.b = igaVar;
        this.c = ud3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                iga igaVar = this.b;
                ud3 ud3Var = this.c;
                n0d n0dVar = (n0d) igaVar.c;
                String str = ovc.a;
                je3 je3Var = ((pc4) n0dVar).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1015, new fe3(U, ud3Var, (byte) 28));
                break;
            default:
                iga igaVar2 = this.b;
                ud3 ud3Var2 = this.c;
                synchronized (ud3Var2) {
                }
                n0d n0dVar2 = (n0d) igaVar2.c;
                String str2 = ovc.a;
                vc4 vc4Var = ((pc4) n0dVar2).a;
                je3 je3Var2 = vc4Var.s;
                pk R = je3Var2.R((sb7) je3Var2.d.e);
                je3Var2.V(R, 1020, new lz2(R, ud3Var2, (byte) 15));
                vc4Var.S = null;
                break;
        }
    }
}
