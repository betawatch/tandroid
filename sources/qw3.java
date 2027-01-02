// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw3 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx3 b;

    public /* synthetic */ qw3(sx3 sx3Var, byte b) {
        this.a = b;
        this.b = sx3Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        sx3 sx3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ey0 ey0Var = sx3Var.c;
                boolean z = sx3Var.t1;
                boolean z2 = sx3Var.d;
                if (z != z2) {
                    sx3Var.t1 = z2;
                    ey0Var.clearAnimation();
                    float f = 0.0f;
                    if (sx3Var.d) {
                        int i = pm.q.y;
                        int i2 = sx3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - sx3Var.w1, (-i2) / 3.0f));
                    }
                    ey0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 1:
                lr1 lr1Var = sx3Var.o1;
                if (!lr1Var.s() && lr1Var.getCurrentPosition() != num.intValue()) {
                    lr1Var.E(num.intValue());
                    rx3 rx3Var = sx3Var.p1;
                    rx3Var.J = num.intValue();
                    rx3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = sx3.B1;
                sx3Var.D0(intValue);
                break;
        }
    }
}
