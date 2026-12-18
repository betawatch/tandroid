// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn1 b;

    public /* synthetic */ dn1(hn1 hn1Var, byte b) {
        this.a = b;
        this.b = hn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hn1 hn1Var = this.b;
        switch (b) {
            case 0:
                en1 en1Var = hn1Var.o0;
                if (en1Var != null) {
                    en1Var.N0(hn1Var);
                    break;
                }
                break;
            default:
                hn1Var.requestLayout();
                break;
        }
    }
}
