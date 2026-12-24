// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj7 b;

    public /* synthetic */ ri7(aj7 aj7Var, byte b) {
        this.a = b;
        this.b = aj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aj7 aj7Var = this.b;
        switch (b) {
            case 0:
                boolean z = aj7Var.g0.d.r;
                ew ewVar = aj7Var.f;
                if (!z) {
                    ewVar.D0(ewVar.computeVerticalScrollRange() - (ewVar.computeVerticalScrollExtent() + ewVar.computeVerticalScrollOffset()), j38.Y3, gf2.V);
                    break;
                } else {
                    ewVar.D0(-ewVar.computeVerticalScrollOffset(), j38.Y3, gf2.V);
                    break;
                }
            default:
                aj7Var.g(true, false);
                break;
        }
    }
}
