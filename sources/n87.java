// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w87 b;

    public /* synthetic */ n87(w87 w87Var, byte b) {
        this.a = b;
        this.b = w87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w87 w87Var = this.b;
        switch (b) {
            case 0:
                boolean z = w87Var.d0.d.r;
                eu euVar = w87Var.f;
                if (!z) {
                    euVar.B0(euVar.computeVerticalScrollRange() - (euVar.computeVerticalScrollExtent() + euVar.computeVerticalScrollOffset()), nr7.Y3, cc2.V);
                    break;
                } else {
                    euVar.B0(-euVar.computeVerticalScrollOffset(), nr7.Y3, cc2.V);
                    break;
                }
            default:
                w87Var.g(true, false);
                break;
        }
    }
}
