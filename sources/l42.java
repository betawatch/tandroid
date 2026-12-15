// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    n42Var.w = l4c.k(new StringBuilder("+"), n42Var.f.phone, wf8.g());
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
