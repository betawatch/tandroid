// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ib7 extends uc2 {
    public Runnable W;

    @Override // uc2, ee3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
            this.W = null;
        }
        hb7 hb7Var = new hb7(this, (byte) 0);
        this.W = hb7Var;
        ul.e3(hb7Var);
    }

    @Override // uc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
            this.W = null;
        }
        if (j21.a) {
            if4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // uc2, ee3, ne9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ul.r(runnable);
        }
        hb7 hb7Var = new hb7(this, (byte) 1);
        this.W = hb7Var;
        ul.e3(hb7Var);
    }

    @Override // ee3
    public final void F() {
    }
}
