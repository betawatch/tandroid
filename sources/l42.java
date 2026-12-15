// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n42 b;

    public /* synthetic */ l42(n42 n42Var, byte b) {
        this.a = b;
        this.b = n42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n42 n42Var = this.b;
        switch (b) {
            case 0:
                if (n42Var.f != null) {
                    n42Var.w = c4c.k(new StringBuilder("+"), n42Var.f.phone, sf8.g());
                    n42Var.s = n42Var.f;
                    bm.f3(new l42(n42Var, (byte) 1));
                    break;
                }
                break;
            default:
                n42Var.c.l(n42Var.w, false);
                break;
        }
    }
}
