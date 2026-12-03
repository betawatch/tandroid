// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp7 b;

    public /* synthetic */ mp7(tp7 tp7Var, byte b) {
        this.a = b;
        this.b = tp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tp7 tp7Var = this.b;
        switch (b) {
            case 0:
                ol.u1(tp7Var.h1);
                break;
            default:
                ol.F3(tp7Var.i1.getEditText());
                break;
        }
    }
}
