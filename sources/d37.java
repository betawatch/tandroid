// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class d37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ d37(q57 q57Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57Var.u0[z ? 1 : 0] = i;
                break;
            default:
                q57Var.A0[z ? 1 : 0] = false;
                q57Var.B0[z ? 1 : 0] = true;
                q57Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
