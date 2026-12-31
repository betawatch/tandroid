// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class qd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd4 b;

    public /* synthetic */ qd4(vd4 vd4Var, byte b) {
        this.a = b;
        this.b = vd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vd4 vd4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = vd4Var.m;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = vd4Var.m;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
