// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ts1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vl9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ jm9 n;
    public final /* synthetic */ vh7 r;
    public final /* synthetic */ rx1 s;

    public ts1(rx1 rx1Var, boolean z, boolean z2, int i, boolean z3, vl9 vl9Var, float f, float f2, jm9 jm9Var, vh7 vh7Var) {
        this.s = rx1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = vl9Var;
        this.f = f;
        this.h = f2;
        this.n = jm9Var;
        this.r = vh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        rx1 rx1Var = this.s;
        if (rx1Var.sd != null) {
            rx1Var.sd = null;
            if (this.b) {
                rx1Var.G6(new ss1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                rx1Var.G6(new xk1(this, this.r, (byte) 21));
            }
            rx1Var.T5(true);
        }
    }
}
