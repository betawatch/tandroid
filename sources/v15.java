// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x15 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ v15(x15 x15Var, boolean z, byte b) {
        this.a = b;
        this.b = x15Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        x15 x15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x15Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    x15Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
