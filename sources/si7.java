// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class si7 extends fe2 {
    public Runnable W;

    @Override // fe2, pg3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
            this.W = null;
        }
        ri7 ri7Var = new ri7(this, (byte) 0);
        this.W = ri7Var;
        cm.f3(ri7Var);
    }

    @Override // fe2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
            this.W = null;
        }
        if (g31.a) {
            pj4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // fe2, pg3, ln9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
        }
        ri7 ri7Var = new ri7(this, (byte) 1);
        this.W = ri7Var;
        cm.f3(ri7Var);
    }

    @Override // pg3
    public final void F() {
    }
}
