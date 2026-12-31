// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk0 b;

    public /* synthetic */ kk0(tk0 tk0Var, byte b) {
        this.a = b;
        this.b = tk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tk0 tk0Var = this.b;
        switch (b) {
            case 0:
                el0 el0Var = tk0Var.p0;
                i3h i3hVar = el0Var.c;
                if (i3hVar == null) {
                    i3hVar = new bl0();
                    el0Var.c = i3hVar;
                }
                i3hVar.b();
                break;
            default:
                tk0Var.p0.u = false;
                break;
        }
    }
}
