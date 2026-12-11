// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m48 b;
    public final /* synthetic */ ex9 c;

    public /* synthetic */ q38(m48 m48Var, ex9 ex9Var, byte b) {
        this.a = b;
        this.b = m48Var;
        this.c = ex9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex9 ex9Var = this.c;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                m48Var.x0(ex9Var, true);
                break;
            default:
                m48Var.v0(ex9Var);
                break;
        }
    }
}
