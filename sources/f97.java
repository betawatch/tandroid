// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o97 b;

    public /* synthetic */ f97(o97 o97Var, byte b) {
        this.a = b;
        this.b = o97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o97 o97Var = this.b;
        switch (b) {
            case 0:
                boolean z = o97Var.d0.d.r;
                ru ruVar = o97Var.f;
                if (!z) {
                    ruVar.B0(ruVar.computeVerticalScrollRange() - (ruVar.computeVerticalScrollExtent() + ruVar.computeVerticalScrollOffset()), ds7.Y3, pc2.V);
                    break;
                } else {
                    ruVar.B0(-ruVar.computeVerticalScrollOffset(), ds7.Y3, pc2.V);
                    break;
                }
            default:
                o97Var.g(true, false);
                break;
        }
    }
}
