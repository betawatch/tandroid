// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur1 implements ql7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ur1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // ql7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = ((vr1) obj).b;
                if (i > 0 && yv1Var.getParentActivity() != null) {
                    u41.b0(yv1Var).m(this.b ? t41.K : t41.M, i, 0, 0, yv1Var.Na).j();
                    break;
                }
                break;
            default:
                e51 e51Var = (e51) obj;
                yv1 yv1Var2 = ((vr1) e51Var.c).b;
                if (i < 50) {
                    yv1Var2.Sa(yv1Var2.w4, true);
                    break;
                } else {
                    tub tubVar = yv1Var2.e;
                    qzc qzcVar = yv1Var2.f;
                    boolean z = this.b;
                    qk.r(yv1Var2, true, tubVar, qzcVar, false, false, false, z, new ld1(e51Var, z));
                    break;
                }
        }
    }
}
