// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t24 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x34 b;

    public /* synthetic */ t24(x34 x34Var, byte b) {
        this.a = b;
        this.b = x34Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        x34 x34Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                uz0 uz0Var = x34Var.c;
                boolean z = x34Var.t1;
                boolean z2 = x34Var.d;
                if (z != z2) {
                    x34Var.t1 = z2;
                    uz0Var.clearAnimation();
                    float f = 0.0f;
                    if (x34Var.d) {
                        int i = an.q.y;
                        int i2 = x34Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - x34Var.w1, (-i2) / 3.0f));
                    }
                    uz0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 1:
                yt1 yt1Var = x34Var.o1;
                if (!yt1Var.r() && yt1Var.getCurrentPosition() != num.intValue()) {
                    yt1Var.E(num.intValue());
                    w34 w34Var = x34Var.p1;
                    w34Var.J = num.intValue();
                    w34Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = x34.B1;
                x34Var.D0(intValue);
                break;
        }
    }
}
