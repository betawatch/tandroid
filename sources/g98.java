// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;

    public /* synthetic */ g98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                if (o98Var.K) {
                    o98Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                o98Var.h();
                break;
            default:
                int i = o98.u0;
                o98Var.h();
                break;
        }
    }
}
