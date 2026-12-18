// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uh1 extends fe2 {
    public int W;
    public rt0 X;
    public final /* synthetic */ ci1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh1(ci1 ci1Var, bn9 bn9Var, f6c f6cVar) {
        super(null, bn9Var, f6cVar);
        this.Y = ci1Var;
        this.W = -1;
    }

    @Override // fe2, pg3
    public final void N() {
        super.N();
        rt0 rt0Var = this.X;
        if (rt0Var != null) {
            cm.r(rt0Var);
        }
        rt0 rt0Var2 = new rt0(this, (byte) 25);
        this.X = rt0Var2;
        cm.f3(rt0Var2);
    }

    @Override // fe2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(ci1.V0, this.W, false);
        }
        rt0 rt0Var = this.X;
        if (rt0Var != null) {
            cm.r(rt0Var);
            this.X = null;
        }
        if (g31.a) {
            pj4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
