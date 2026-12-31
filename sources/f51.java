// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m51 b;

    public /* synthetic */ f51(m51 m51Var, byte b) {
        this.a = b;
        this.b = m51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m51 m51Var = this.b;
        switch (b) {
            case 0:
                m51Var.q0();
                break;
            case 1:
                m51Var.u0();
                break;
            default:
                f51 f51Var = m51Var.e;
                pm.r(f51Var);
                pm.i3(f51Var, 5000L);
                break;
        }
    }
}
