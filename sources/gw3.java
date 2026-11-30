// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gw3 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx3 b;

    public /* synthetic */ gw3(lx3 lx3Var, byte b) {
        this.a = b;
        this.b = lx3Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        lx3 lx3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ex0 ex0Var = lx3Var.c;
                boolean z = lx3Var.u1;
                boolean z2 = lx3Var.d;
                if (z != z2) {
                    lx3Var.u1 = z2;
                    ex0Var.clearAnimation();
                    float f = 0.0f;
                    if (lx3Var.d) {
                        int i = hl.q.y;
                        int i2 = lx3Var.f;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - lx3Var.x1, (-i2) / 3.0f));
                    }
                    ex0Var.animate().translationY(f).setDuration(250L).setInterpolator(hb.w).start();
                    break;
                }
                break;
            case 1:
                kr1 kr1Var = lx3Var.p1;
                if (!kr1Var.s() && kr1Var.getCurrentPosition() != num.intValue()) {
                    kr1Var.F(num.intValue());
                    kx3 kx3Var = lx3Var.q1;
                    kx3Var.G = num.intValue();
                    kx3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = lx3.C1;
                lx3Var.I0(intValue);
                break;
        }
    }
}
