// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class p27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ p27(c57 c57Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57Var.u0[z ? 1 : 0] = i;
                break;
            default:
                c57Var.A0[z ? 1 : 0] = false;
                c57Var.B0[z ? 1 : 0] = true;
                c57Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
