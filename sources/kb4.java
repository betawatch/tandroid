// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb4 b;

    public /* synthetic */ kb4(xb4 xb4Var, byte b) {
        this.a = b;
        this.b = xb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xb4 xb4Var = this.b;
        switch (b) {
            case 0:
                xb4Var.C();
                break;
            default:
                xb4Var.requestLayout();
                break;
        }
    }
}
