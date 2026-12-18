// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy7 b;

    public /* synthetic */ ey7(jy7 jy7Var, byte b) {
        this.a = b;
        this.b = jy7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy7 jy7Var = this.b;
        switch (b) {
            case 0:
                cm.w1(jy7Var.k1);
                break;
            default:
                cm.H3(jy7Var.l1.getEditText());
                break;
        }
    }
}
