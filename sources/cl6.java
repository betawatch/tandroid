// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol3 b;

    public /* synthetic */ cl6(ol3 ol3Var, byte b) {
        this.a = b;
        this.b = ol3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ol3 ol3Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new cl6(ol3Var, (byte) 1));
                break;
            default:
                ol3Var.a("CANCELLED");
                break;
        }
    }
}
