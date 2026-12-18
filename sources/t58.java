// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class t58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v58 b;

    public /* synthetic */ t58(v58 v58Var, byte b) {
        this.a = b;
        this.b = v58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                v58Var.j0();
                break;
            default:
                v58Var.i0();
                break;
        }
    }
}
