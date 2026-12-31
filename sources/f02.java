// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ f02(s12 s12Var, boolean z, byte b) {
        this.a = b;
        this.b = s12Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s12Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    s12Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    s12Var.getClass();
                    break;
                } else {
                    s12Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
