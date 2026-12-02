// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v87 b;

    public /* synthetic */ m87(v87 v87Var, byte b) {
        this.a = b;
        this.b = v87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                boolean z = v87Var.d0.d.r;
                eu euVar = v87Var.f;
                if (!z) {
                    euVar.B0(euVar.computeVerticalScrollRange() - (euVar.computeVerticalScrollExtent() + euVar.computeVerticalScrollOffset()), or7.Y3, cc2.V);
                    break;
                } else {
                    euVar.B0(-euVar.computeVerticalScrollOffset(), or7.Y3, cc2.V);
                    break;
                }
            default:
                v87Var.g(true, false);
                break;
        }
    }
}
