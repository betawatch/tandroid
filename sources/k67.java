// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t67 b;

    public /* synthetic */ k67(t67 t67Var, byte b) {
        this.a = b;
        this.b = t67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t67 t67Var = this.b;
        switch (b) {
            case 0:
                boolean z = t67Var.d0.d.r;
                fu fuVar = t67Var.f;
                if (!z) {
                    fuVar.A0(fuVar.computeVerticalScrollRange() - (fuVar.computeVerticalScrollExtent() + fuVar.computeVerticalScrollOffset()), ep7.Y3, ib2.V);
                    break;
                } else {
                    fuVar.A0(-fuVar.computeVerticalScrollOffset(), ep7.Y3, ib2.V);
                    break;
                }
            default:
                t67Var.g(true, false);
                break;
        }
    }
}
