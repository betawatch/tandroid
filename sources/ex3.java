// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ex3 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy3 b;

    public /* synthetic */ ex3(jy3 jy3Var, byte b) {
        this.a = b;
        this.b = jy3Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        jy3 jy3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                px0 px0Var = jy3Var.c;
                boolean z = jy3Var.q1;
                boolean z2 = jy3Var.d;
                if (z != z2) {
                    jy3Var.q1 = z2;
                    px0Var.clearAnimation();
                    float f = 0.0f;
                    if (jy3Var.d) {
                        int i = gl.q.y;
                        int i2 = jy3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - jy3Var.t1, (-i2) / 3.0f));
                    }
                    px0Var.animate().translationY(f).setDuration(250L).setInterpolator(gb.w).start();
                    break;
                }
                break;
            case 1:
                vr1 vr1Var = jy3Var.l1;
                if (!vr1Var.q() && vr1Var.getCurrentPosition() != num.intValue()) {
                    vr1Var.E(num.intValue());
                    iy3 iy3Var = jy3Var.m1;
                    iy3Var.G = num.intValue();
                    iy3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = jy3.y1;
                jy3Var.C0(intValue);
                break;
        }
    }
}
