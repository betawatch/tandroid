// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd7 b;

    public /* synthetic */ tc7(cd7 cd7Var, byte b) {
        this.a = b;
        this.b = cd7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                cd7Var.e();
                break;
            case 1:
                cd7.k(cd7Var.q, true, true);
                break;
            default:
                cd7Var.e();
                break;
        }
    }
}
