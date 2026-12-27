// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class li1 extends xe2 {
    public int W;
    public lu0 X;
    public final /* synthetic */ ti1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li1(ti1 ti1Var, pn9 pn9Var, bqd bqdVar) {
        super(null, pn9Var, bqdVar);
        this.Y = ti1Var;
        this.W = -1;
    }

    @Override // xe2, kh3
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

    @Override // xe2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(ti1.V0, this.W, false);
        }
        lu0 lu0Var = this.X;
        if (lu0Var != null) {
            an.r(lu0Var);
            this.X = null;
        }
        if (z31.a) {
            lk4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
