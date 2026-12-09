// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nc7 extends zc2 {
    public Runnable W;

    @Override // zc2, je3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        mc7 mc7Var = new mc7(this, (byte) 0);
        this.W = mc7Var;
        bm.f3(mc7Var);
    }

    @Override // zc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            mf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // zc2, je3, rf9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        mc7 mc7Var = new mc7(this, (byte) 1);
        this.W = mc7Var;
        bm.f3(mc7Var);
    }

    @Override // je3
    public final void F() {
    }
}
