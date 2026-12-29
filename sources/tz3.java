// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class tz3 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w04 b;

    public /* synthetic */ tz3(w04 w04Var, byte b) {
        this.a = b;
        this.b = w04Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        w04 w04Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                uy0 uy0Var = w04Var.c;
                boolean z = w04Var.t1;
                boolean z2 = w04Var.d;
                if (z != z2) {
                    w04Var.t1 = z2;
                    uy0Var.clearAnimation();
                    float f = 0.0f;
                    if (w04Var.d) {
                        int i = nm.q.y;
                        int i2 = w04Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - w04Var.w1, (-i2) / 3.0f));
                    }
                    uy0Var.animate().translationY(f).setDuration(250L).setInterpolator(ib.w).start();
                    break;
                }
                break;
            case 1:
                os1 os1Var = w04Var.o1;
                if (!os1Var.s() && os1Var.getCurrentPosition() != num.intValue()) {
                    os1Var.E(num.intValue());
                    v04 v04Var = w04Var.p1;
                    v04Var.J = num.intValue();
                    v04Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = w04.B1;
                w04Var.D0(intValue);
                break;
        }
    }
}
