// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb7 b;

    public /* synthetic */ ib7(qb7 qb7Var, byte b) {
        this.a = b;
        this.b = qb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qb7 qb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = qb7Var.g0.d.r;
                ov ovVar = qb7Var.f;
                if (!z) {
                    ovVar.D0(ovVar.computeVerticalScrollRange() - (ovVar.computeVerticalScrollExtent() + ovVar.computeVerticalScrollOffset()), yv7.Y3, qc2.V);
                    break;
                } else {
                    ovVar.D0(-ovVar.computeVerticalScrollOffset(), yv7.Y3, qc2.V);
                    break;
                }
            default:
                qb7Var.g(true, false);
                break;
        }
    }
}
