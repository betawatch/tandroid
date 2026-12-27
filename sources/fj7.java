// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fj7 extends xe2 {
    public Runnable W;

    @Override // xe2, kh3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        ej7 ej7Var = new ej7(this, (byte) 0);
        this.W = ej7Var;
        an.h3(ej7Var);
    }

    @Override // xe2
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        if (z31.a) {
            lk4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // xe2, kh3, zn9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
        }
        ej7 ej7Var = new ej7(this, (byte) 1);
        this.W = ej7Var;
        an.h3(ej7Var);
    }

    @Override // kh3
    public final void F() {
    }
}
