// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp3 b;

    public /* synthetic */ op3(tp3 tp3Var, byte b) {
        this.a = b;
        this.b = tp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tp3 tp3Var = this.b;
        switch (b) {
            case 0:
                tp3Var.X(false);
                break;
            default:
                tp3Var.O(true);
                break;
        }
    }
}
