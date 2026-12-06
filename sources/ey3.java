// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ey3 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz3 b;

    public /* synthetic */ ey3(iz3 iz3Var, byte b) {
        this.a = b;
        this.b = iz3Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        iz3 iz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                hy0 hy0Var = iz3Var.c;
                boolean z = iz3Var.q1;
                boolean z2 = iz3Var.d;
                if (z != z2) {
                    iz3Var.q1 = z2;
                    hy0Var.clearAnimation();
                    float f = 0.0f;
                    if (iz3Var.d) {
                        int i = ul.q.y;
                        int i2 = iz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - iz3Var.t1, (-i2) / 3.0f));
                    }
                    hy0Var.animate().translationY(f).setDuration(250L).setInterpolator(jb.w).start();
                    break;
                }
                break;
            case 1:
                os1 os1Var = iz3Var.l1;
                if (!os1Var.r() && os1Var.getCurrentPosition() != num.intValue()) {
                    os1Var.E(num.intValue());
                    hz3 hz3Var = iz3Var.m1;
                    hz3Var.G = num.intValue();
                    hz3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = iz3.y1;
                iz3Var.C0(intValue);
                break;
        }
    }
}
