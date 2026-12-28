// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nb7 extends qc2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ qb7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb7(qb7 qb7Var, ov ovVar, wie wieVar) {
        super(null, ovVar, wieVar);
        this.Y = qb7Var;
        this.W = -1;
    }

    @Override // qc2, qe3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
        }
        mb7 mb7Var = new mb7(this, (byte) 0);
        this.X = mb7Var;
        nm.h3(mb7Var);
        qb7 qb7Var = this.Y;
        if (qb7Var.c0) {
            qb7Var.c0 = false;
            nm.h3(new mb7(this, (byte) 1));
        }
    }

    @Override // qc2
    public final void W() {
        wb7 wb7Var = this.Y.g0;
        nm.r(wb7Var.H);
        wb7Var.H.run();
        if (this.W == -1) {
            this.W = yv7.f(wb7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
            this.X = null;
        }
    }

    @Override // qc2, qe3, tf9
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            nm.r(runnable);
        }
        mb7 mb7Var = new mb7(this, (byte) 2);
        this.X = mb7Var;
        nm.h3(mb7Var);
    }
}
