// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b28 b;
    public final /* synthetic */ yu9 c;

    public /* synthetic */ g18(b28 b28Var, yu9 yu9Var, byte b) {
        this.a = b;
        this.b = b28Var;
        this.c = yu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yu9 yu9Var = this.c;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.E0(yu9Var, true);
                break;
            default:
                b28Var.D0(yu9Var);
                break;
        }
    }
}
