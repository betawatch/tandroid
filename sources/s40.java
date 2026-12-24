// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class s40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ s40(vj2 vj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                x40 x40Var = (x40) vj2Var.c;
                String str = spc.a;
                uc3 uc3Var = ((j94) x40Var).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1029, new qc3(U, exc, (byte) 5));
                break;
            default:
                x40 x40Var2 = (x40) vj2Var.c;
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) x40Var2).a.s;
                ok U2 = uc3Var2.U();
                uc3Var2.V(U2, 1014, new qc3(U2, exc, (byte) 27));
                break;
        }
    }
}
