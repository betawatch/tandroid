// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a10 b;

    public /* synthetic */ r00(a10 a10Var, byte b) {
        this.a = b;
        this.b = a10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a10 a10Var = this.b;
        switch (b) {
            case 0:
                a10Var.onBackPressed();
                break;
            default:
                a10Var.W0();
                break;
        }
    }
}
