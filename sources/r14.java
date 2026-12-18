// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r14 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v24 b;

    public /* synthetic */ r14(v24 v24Var, byte b) {
        this.a = b;
        this.b = v24Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        v24 v24Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                az0 az0Var = v24Var.c;
                boolean z = v24Var.t1;
                boolean z2 = v24Var.d;
                if (z != z2) {
                    v24Var.t1 = z2;
                    az0Var.clearAnimation();
                    float f = 0.0f;
                    if (v24Var.d) {
                        int i = cm.q.y;
                        int i2 = v24Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - v24Var.w1, (-i2) / 3.0f));
                    }
                    az0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 1:
                jt1 jt1Var = v24Var.o1;
                if (!jt1Var.s() && jt1Var.getCurrentPosition() != num.intValue()) {
                    jt1Var.E(num.intValue());
                    u24 u24Var = v24Var.p1;
                    u24Var.J = num.intValue();
                    u24Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = v24.B1;
                v24Var.C0(intValue);
                break;
        }
    }
}
