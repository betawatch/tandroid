// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hy7 implements r76, yb1 {
    public final m76 a;
    public final gt4 b;
    public iy7 c;
    public final /* synthetic */ jy7 d;

    public hy7(jy7 jy7Var, m76 m76Var, gt4 gt4Var) {
        gt4Var.getClass();
        this.d = jy7Var;
        this.a = m76Var;
        this.b = gt4Var;
        m76Var.a(this);
    }

    @Override // r76
    public final void b(u76 u76Var, k76 k76Var) {
        if (k76Var == k76.ON_START) {
            jy7 jy7Var = this.d;
            ct ctVar = jy7Var.b;
            gt4 gt4Var = this.b;
            ctVar.addLast(gt4Var);
            iy7 iy7Var = new iy7(jy7Var, gt4Var);
            gt4Var.b.add(iy7Var);
            jy7Var.c();
            gt4Var.c = new k23(0, jy7Var, jy7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = iy7Var;
            return;
        }
        if (k76Var != k76.ON_STOP) {
            if (k76Var == k76.ON_DESTROY) {
                cancel();
            }
        } else {
            iy7 iy7Var2 = this.c;
            if (iy7Var2 != null) {
                iy7Var2.cancel();
            }
        }
    }

    @Override // yb1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        iy7 iy7Var = this.c;
        if (iy7Var != null) {
            iy7Var.cancel();
        }
        this.c = null;
    }
}
