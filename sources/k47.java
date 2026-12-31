// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;

    public /* synthetic */ k47(i47 i47Var, byte b) {
        this.a = b;
        this.b = i47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.e();
                break;
            case 1:
                i47.l(i47Var.q, true, true);
                break;
            default:
                i47Var.e();
                break;
        }
    }
}
