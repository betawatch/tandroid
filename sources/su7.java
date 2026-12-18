// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu7 b;

    public /* synthetic */ su7(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                zu7Var.dismiss();
                break;
            case 1:
                zu7Var.W0(true, false);
                break;
            default:
                zu7Var.W0(true, false);
                break;
        }
    }
}
