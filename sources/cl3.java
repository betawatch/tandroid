// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
