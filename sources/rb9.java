// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rb9(ub9 ub9Var, int i, byte b) {
        this.a = b;
        this.b = ub9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ub9 ub9Var = this.b;
        switch (b) {
            case 0:
                ub9Var.b.f(i, ub9Var.d.i(i));
                break;
            default:
                ub9Var.b.f(i, ub9Var.d.i(i));
                break;
        }
    }
}
