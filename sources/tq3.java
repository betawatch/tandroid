// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr3 b;

    public /* synthetic */ tq3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                cr3Var.h = true;
                cr3Var.d(null);
                break;
            case 1:
                cr3Var.d(null);
                break;
            case 2:
                cr3Var.d(null);
                break;
            default:
                cr3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
