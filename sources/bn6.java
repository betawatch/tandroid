// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t46 b;
    public final /* synthetic */ kn6 c;

    public /* synthetic */ bn6(t46 t46Var, kn6 kn6Var, byte b) {
        this.a = b;
        this.b = t46Var;
        this.c = kn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kn6 kn6Var = this.c;
        t46 t46Var = this.b;
        switch (b) {
            case 0:
                t46Var.run();
                kn6Var.a();
                break;
            default:
                t46Var.run();
                kn6Var.a();
                break;
        }
    }
}
