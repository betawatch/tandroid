// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bc7 extends xc2 {
    public Runnable W;

    @Override // xc2, he3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        ac7 ac7Var = new ac7(this, (byte) 0);
        this.W = ac7Var;
        am.f3(ac7Var);
    }

    @Override // xc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            lf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // xc2, he3, if9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
        }
        ac7 ac7Var = new ac7(this, (byte) 1);
        this.W = ac7Var;
        am.f3(ac7Var);
    }

    @Override // he3
    public final void F() {
    }
}
