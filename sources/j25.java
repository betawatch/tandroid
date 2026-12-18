// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m25 b;

    public /* synthetic */ j25(m25 m25Var, byte b) {
        this.a = b;
        this.b = m25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m25 m25Var = this.b;
        switch (b) {
            case 0:
                m25Var.dismiss();
                break;
            default:
                m25Var.y0();
                break;
        }
    }
}
