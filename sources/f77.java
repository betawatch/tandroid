// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f77 extends oa2 {
    public Runnable W;

    @Override // oa2, wb3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        e77 e77Var = new e77(this, (byte) 0);
        this.W = e77Var;
        pm.h3(e77Var);
    }

    @Override // oa2
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        if (i21.a) {
            xc4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // oa2, wb3, i89
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
        }
        e77 e77Var = new e77(this, (byte) 1);
        this.W = e77Var;
        pm.h3(e77Var);
    }

    @Override // wb3
    public final void F() {
    }
}
