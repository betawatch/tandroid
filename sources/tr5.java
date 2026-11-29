// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr5 b;

    public /* synthetic */ tr5(wr5 wr5Var, byte b) {
        this.a = b;
        this.b = wr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wr5 wr5Var = this.b;
        switch (b) {
            case 0:
                v11 v11Var = wr5Var.A;
                if (v11Var != null) {
                    wr5Var.a.g(v11Var);
                    wr5Var.A = null;
                    break;
                }
                break;
            default:
                wr5Var.a(null, true, null);
                break;
        }
    }
}
