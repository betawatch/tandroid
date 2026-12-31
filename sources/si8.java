// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class si8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi8 b;

    public /* synthetic */ si8(xi8 xi8Var, byte b) {
        this.a = b;
        this.b = xi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi8 xi8Var = this.b;
        switch (b) {
            case 0:
                xi8Var.c();
                break;
            default:
                xi8Var.e();
                break;
        }
    }
}
