// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class k40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj2 b;
    public final /* synthetic */ lj5 c;

    public /* synthetic */ k40(bj2 bj2Var, lj5 lj5Var, byte b) {
        this.a = b;
        this.b = bj2Var;
        this.c = lj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj5 lj5Var = this.c;
        bj2 bj2Var = this.b;
        switch (b) {
            case 0:
                m40 m40Var = (m40) bj2Var.c;
                String str = hic.a;
                ec3 ec3Var = ((p84) m40Var).a.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 1032, new dc3(U, lj5Var, (byte) 7));
                break;
            default:
                m40 m40Var2 = (m40) bj2Var.c;
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) m40Var2).a.s;
                ck U2 = ec3Var2.U();
                ec3Var2.V(U2, 1031, new ac3(U2, lj5Var, (byte) 20));
                break;
        }
    }
}
