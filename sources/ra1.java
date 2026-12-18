// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;

    public /* synthetic */ ra1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                nb1Var.s0(false);
                break;
            default:
                nb1Var.j0();
                break;
        }
    }
}
