// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm7 b;

    public /* synthetic */ jm7(qm7 qm7Var, byte b) {
        this.a = b;
        this.b = qm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qm7 qm7Var = this.b;
        switch (b) {
            case 0:
                qm7Var.dismiss();
                break;
            case 1:
                qm7Var.W0(true, false);
                break;
            default:
                qm7Var.W0(true, false);
                break;
        }
    }
}
