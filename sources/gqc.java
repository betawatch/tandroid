// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sgc b;
    public final /* synthetic */ kc3 c;

    public /* synthetic */ gqc(sgc sgcVar, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = sgcVar;
        this.c = kc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sgc sgcVar = this.b;
                kc3 kc3Var = this.c;
                hqc hqcVar = (hqc) sgcVar.c;
                String str = pmc.a;
                zc3 zc3Var = ((m94) hqcVar).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1015, new vc3(U, kc3Var, (byte) 24));
                break;
            default:
                sgc sgcVar2 = this.b;
                kc3 kc3Var2 = this.c;
                synchronized (kc3Var2) {
                }
                hqc hqcVar2 = (hqc) sgcVar2.c;
                String str2 = pmc.a;
                r94 r94Var = ((m94) hqcVar2).a;
                zc3 zc3Var2 = r94Var.s;
                ok R = zc3Var2.R((a67) zc3Var2.d.e);
                zc3Var2.V(R, 1020, new ow2(R, kc3Var2, (byte) 16));
                r94Var.S = null;
                break;
        }
    }
}
