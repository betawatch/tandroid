// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v18 b;

    public /* synthetic */ m18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
            case 2:
                v18Var.c();
                break;
            case 1:
                v18Var.getClass();
                v18Var.i = new m18(v18Var, (byte) 2);
                break;
            default:
                v18Var.o();
                break;
        }
    }
}
