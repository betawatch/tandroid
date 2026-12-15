// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uy3 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz3 b;

    public /* synthetic */ uy3(yz3 yz3Var, byte b) {
        this.a = b;
        this.b = yz3Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        yz3 yz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                my0 my0Var = yz3Var.c;
                boolean z = yz3Var.q1;
                boolean z2 = yz3Var.d;
                if (z != z2) {
                    yz3Var.q1 = z2;
                    my0Var.clearAnimation();
                    float f = 0.0f;
                    if (yz3Var.d) {
                        int i = bm.q.y;
                        int i2 = yz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - yz3Var.t1, (-i2) / 3.0f));
                    }
                    my0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 1:
                rs1 rs1Var = yz3Var.l1;
                if (!rs1Var.r() && rs1Var.getCurrentPosition() != num.intValue()) {
                    rs1Var.E(num.intValue());
                    xz3 xz3Var = yz3Var.m1;
                    xz3Var.G = num.intValue();
                    xz3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = yz3.y1;
                yz3Var.C0(intValue);
                break;
        }
    }
}
