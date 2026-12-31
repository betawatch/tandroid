// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh4 b;

    public /* synthetic */ fh4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                yh4Var.w0();
                break;
            default:
                yh4Var.v0();
                break;
        }
    }
}
