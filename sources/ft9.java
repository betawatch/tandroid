// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ft9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it9 b;

    public /* synthetic */ ft9(it9 it9Var, byte b) {
        this.a = b;
        this.b = it9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        it9 it9Var = this.b;
        switch (b) {
            case 0:
                if (it9Var.W != 0) {
                    it9Var.V = true;
                    break;
                }
                break;
            default:
                it9Var.c();
                break;
        }
    }
}
