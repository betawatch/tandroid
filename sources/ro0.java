// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo0 b;

    public /* synthetic */ ro0(uo0 uo0Var, byte b) {
        this.a = b;
        this.b = uo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                uo0Var.dismiss();
                break;
            default:
                uo0Var.onBackPressed();
                break;
        }
    }
}
