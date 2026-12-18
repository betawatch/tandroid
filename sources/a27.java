// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l47 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ a27(l47 l47Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = l47Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        l47 l47Var = this.b;
        switch (b) {
            case 0:
                l47Var.u0[z ? 1 : 0] = i;
                break;
            default:
                l47Var.A0[z ? 1 : 0] = false;
                l47Var.B0[z ? 1 : 0] = true;
                l47Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
