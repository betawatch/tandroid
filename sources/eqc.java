// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class eqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgc b;
    public final /* synthetic */ kc3 c;

    public /* synthetic */ eqc(qgc qgcVar, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = qgcVar;
        this.c = kc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qgc qgcVar = this.b;
                kc3 kc3Var = this.c;
                fqc fqcVar = (fqc) qgcVar.c;
                String str = nmc.a;
                zc3 zc3Var = ((l94) fqcVar).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1015, new vc3(U, kc3Var, (byte) 24));
                break;
            default:
                qgc qgcVar2 = this.b;
                kc3 kc3Var2 = this.c;
                synchronized (kc3Var2) {
                }
                fqc fqcVar2 = (fqc) qgcVar2.c;
                String str2 = nmc.a;
                q94 q94Var = ((l94) fqcVar2).a;
                zc3 zc3Var2 = q94Var.s;
                ok R = zc3Var2.R((z57) zc3Var2.d.e);
                zc3Var2.V(R, 1020, new ow2(R, kc3Var2, (byte) 16));
                q94Var.S = null;
                break;
        }
    }
}
