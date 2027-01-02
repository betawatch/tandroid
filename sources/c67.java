// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c67 extends oa2 {
    public int W;
    public Runnable X;
    public final /* synthetic */ f67 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c67(f67 f67Var, pv pvVar, ave aveVar) {
        super(null, pvVar, aveVar);
        this.Y = f67Var;
        this.W = -1;
    }

    @Override // oa2, wb3
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            pm.r(runnable);
        }
        b67 b67Var = new b67(this, (byte) 0);
        this.X = b67Var;
        pm.h3(b67Var);
        f67 f67Var = this.Y;
        if (f67Var.c0) {
            f67Var.c0 = false;
            pm.h3(new b67(this, (byte) 1));
        }
    }

    @Override // oa2
    public final void W() {
        k67 k67Var = this.Y.g0;
        pm.r(k67Var.H);
        k67Var.H.run();
        if (this.W == -1) {
            this.W = jq7.f(k67Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            pm.r(runnable);
            this.X = null;
        }
    }

    @Override // oa2, wb3, i89
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            pm.r(runnable);
        }
        b67 b67Var = new b67(this, (byte) 2);
        this.X = b67Var;
        pm.h3(b67Var);
    }
}
