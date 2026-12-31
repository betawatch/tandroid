// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j31 b;

    public /* synthetic */ d41(j31 j31Var, byte b) {
        this.a = b;
        this.b = j31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j31 j31Var = this.b;
        switch (b) {
            case 0:
                j31Var.performHapticFeedback(3, 2);
                break;
            default:
                j31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
