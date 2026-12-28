// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ qzc c;

    public /* synthetic */ fp1(yv1 yv1Var, qzc qzcVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.presentFragment(yv1.ra(qzcVar.id));
                break;
            default:
                yv1Var.Na(qzcVar);
                break;
        }
    }
}
