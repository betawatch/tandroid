// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d42 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ n22(d42 d42Var, boolean z, byte b) {
        this.a = b;
        this.b = d42Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    d42Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    d42Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    d42Var.getClass();
                    break;
                } else {
                    d42Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
