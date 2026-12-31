// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq3 b;

    public /* synthetic */ sp3(bq3 bq3Var, byte b) {
        this.a = b;
        this.b = bq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bq3 bq3Var = this.b;
        switch (b) {
            case 0:
                bq3Var.h = true;
                bq3Var.d(null);
                break;
            case 1:
                bq3Var.d(null);
                break;
            case 2:
                bq3Var.d(null);
                break;
            default:
                bq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
