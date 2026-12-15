// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
