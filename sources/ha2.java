// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ha2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz3 b;

    public /* synthetic */ ha2(nz3 nz3Var, byte b) {
        this.a = b;
        this.b = nz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                mz3 mz3Var = nz3Var.d;
                mz3Var.requestFocus();
                cm.H3(mz3Var);
                break;
            default:
                cm.w1(nz3Var.d);
                break;
        }
    }
}
