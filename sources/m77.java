// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v77 b;

    public /* synthetic */ m77(v77 v77Var, byte b) {
        this.a = b;
        this.b = v77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v77 v77Var = this.b;
        switch (b) {
            case 0:
                boolean z = v77Var.d0.d.r;
                fu fuVar = v77Var.f;
                if (!z) {
                    fuVar.A0(fuVar.computeVerticalScrollRange() - (fuVar.computeVerticalScrollExtent() + fuVar.computeVerticalScrollOffset()), lq7.Y3, jb2.V);
                    break;
                } else {
                    fuVar.A0(-fuVar.computeVerticalScrollOffset(), lq7.Y3, jb2.V);
                    break;
                }
            default:
                v77Var.g(true, false);
                break;
        }
    }
}
