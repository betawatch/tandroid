// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tc1(uc1 uc1Var, boolean z, byte b) {
        this.a = b;
        this.b = uc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uc1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    uc1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
