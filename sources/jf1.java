// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf1 b;

    public /* synthetic */ jf1(lf1 lf1Var, byte b) {
        this.a = b;
        this.b = lf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lf1 lf1Var = this.b;
        switch (b) {
            case 0:
                kf1 kf1Var = lf1Var.a;
                if (kf1Var != null) {
                    kf1Var.d.requestFocus();
                    pm.J3(lf1Var.a.d);
                    break;
                }
                break;
            default:
                lf1Var.e0();
                break;
        }
    }
}
