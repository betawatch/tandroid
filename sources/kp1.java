// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ k2d c;

    public /* synthetic */ kp1(yv1 yv1Var, k2d k2dVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = k2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.presentFragment(yv1.ra(k2dVar.id));
                break;
            default:
                yv1Var.Na(k2dVar);
                break;
        }
    }
}
