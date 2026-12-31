// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp7 b;

    public /* synthetic */ fp7(kp7 kp7Var, byte b) {
        this.a = b;
        this.b = kp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp7 kp7Var = this.b;
        switch (b) {
            case 0:
                pm.x1(kp7Var.k1);
                break;
            default:
                pm.J3(kp7Var.l1.getEditText());
                break;
        }
    }
}
