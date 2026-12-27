// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mi1 extends ye2 {
    public int W;
    public lu0 X;
    public final /* synthetic */ ui1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi1(ui1 ui1Var, oo9 oo9Var, krd krdVar) {
        super(null, oo9Var, krdVar);
        this.Y = ui1Var;
        this.W = -1;
    }

    @Override // ye2, lh3
    public final void N() {
        super.N();
        lu0 lu0Var = this.X;
        if (lu0Var != null) {
            an.r(lu0Var);
        }
        lu0 lu0Var2 = new lu0(this, (byte) 27);
        this.X = lu0Var2;
        an.h3(lu0Var2);
    }

    @Override // ye2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(ui1.V0, this.W, false);
        }
        lu0 lu0Var = this.X;
        if (lu0Var != null) {
            an.r(lu0Var);
            this.X = null;
        }
        if (a41.a) {
            mk4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
