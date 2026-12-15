// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e08 implements x96, gc1 {
    public final s96 a;
    public final au4 b;
    public f08 c;
    public final /* synthetic */ g08 d;

    public e08(g08 g08Var, s96 s96Var, au4 au4Var) {
        au4Var.getClass();
        this.d = g08Var;
        this.a = s96Var;
        this.b = au4Var;
        s96Var.a(this);
    }

    @Override // x96
    public final void b(aa6 aa6Var, q96 q96Var) {
        if (q96Var == q96.ON_START) {
            g08 g08Var = this.d;
            kt ktVar = g08Var.b;
            au4 au4Var = this.b;
            ktVar.addLast(au4Var);
            f08 f08Var = new f08(g08Var, au4Var);
            au4Var.b.add(f08Var);
            g08Var.c();
            au4Var.c = new z23(0, g08Var, g08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = f08Var;
            return;
        }
        if (q96Var != q96.ON_STOP) {
            if (q96Var == q96.ON_DESTROY) {
                cancel();
            }
        } else {
            f08 f08Var2 = this.c;
            if (f08Var2 != null) {
                f08Var2.cancel();
            }
        }
    }

    @Override // gc1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        f08 f08Var = this.c;
        if (f08Var != null) {
            f08Var.cancel();
        }
        this.c = null;
    }
}
