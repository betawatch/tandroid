// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tj7 extends ye2 {
    public Runnable W;

    @Override // ye2, lh3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        sj7 sj7Var = new sj7(this, (byte) 0);
        this.W = sj7Var;
        an.h3(sj7Var);
    }

    @Override // ye2
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        if (a41.a) {
            mk4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // ye2, lh3, yo9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
        }
        sj7 sj7Var = new sj7(this, (byte) 1);
        this.W = sj7Var;
        an.h3(sj7Var);
    }

    @Override // lh3
    public final void F() {
    }
}
