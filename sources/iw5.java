// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw5 b;

    public /* synthetic */ iw5(lw5 lw5Var, byte b) {
        this.a = b;
        this.b = lw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lw5 lw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = lw5Var.A;
                if (e21Var != null) {
                    lw5Var.a.g(e21Var);
                    lw5Var.A = null;
                    break;
                }
                break;
            default:
                lw5Var.a(null, true, null);
                break;
        }
    }
}
