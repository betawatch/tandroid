// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o75 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m75(o75 o75Var, boolean z, byte b) {
        this.a = b;
        this.b = o75Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        o75 o75Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    o75Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    o75Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
