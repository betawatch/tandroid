// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia1 b;

    public /* synthetic */ l91(ia1 ia1Var, byte b) {
        this.a = b;
        this.b = ia1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ia1 ia1Var = this.b;
        switch (b) {
            case 0:
                ia1Var.l0(false);
                break;
            default:
                ia1Var.c0();
                break;
        }
    }
}
