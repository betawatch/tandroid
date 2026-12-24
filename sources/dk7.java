// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dk7 extends gf2 {
    public Runnable W;

    @Override // gf2, th3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        ck7 ck7Var = new ck7(this, (byte) 0);
        this.W = ck7Var;
        cn.g3(ck7Var);
    }

    @Override // gf2
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
            this.W = null;
        }
        if (g41.a) {
            tk4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // gf2, th3, ep9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cn.r(runnable);
        }
        ck7 ck7Var = new ck7(this, (byte) 1);
        this.W = ck7Var;
        cn.g3(ck7Var);
    }

    @Override // th3
    public final void F() {
    }
}
