// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l49 b;
    public final /* synthetic */ int c;

    public /* synthetic */ h49(l49 l49Var, int i, byte b) {
        this.a = b;
        this.b = l49Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                l49Var.b.f(i, l49Var.d.i(i));
                break;
            default:
                l49Var.b.f(i, l49Var.d.i(i));
                break;
        }
    }
}
