// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ cl3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                for (xk3 xk3Var : jl3Var.S.f0) {
                    ((a86) xk3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                jl3Var.K();
                break;
        }
    }
}
