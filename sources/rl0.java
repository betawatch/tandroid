// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rl0 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl0 b;

    public /* synthetic */ rl0(tl0 tl0Var, byte b) {
        this.a = b;
        this.b = tl0Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        tl0 tl0Var = this.b;
        switch (b) {
            case 0:
                if (!tl0Var.d.isEmpty()) {
                    tl0Var.s = true;
                    break;
                } else {
                    wd3 wd3Var = tl0Var.h;
                    wd3Var.getClass();
                    wd3Var.b();
                    y93.c();
                    break;
                }
            case 1:
                tl0Var.r++;
                tl0Var.u();
                break;
            default:
                t25 t25Var = tl0Var.n;
                if (t25Var != null) {
                    t25Var.a();
                }
                tl0Var.d.clear();
                break;
        }
    }
}
