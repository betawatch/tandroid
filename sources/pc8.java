// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;

    public /* synthetic */ pc8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.c = null;
                it8 it8Var = sc8Var.a;
                if (it8Var != null) {
                    it8Var.B1();
                    break;
                }
                break;
            default:
                sc8Var.b();
                break;
        }
    }
}
