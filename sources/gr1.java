// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gr1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jd9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ xd9 n;
    public final /* synthetic */ ab7 r;
    public final /* synthetic */ gw1 s;

    public gr1(gw1 gw1Var, boolean z, boolean z2, int i, boolean z3, jd9 jd9Var, float f, float f2, xd9 xd9Var, ab7 ab7Var) {
        this.s = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = jd9Var;
        this.f = f;
        this.h = f2;
        this.n = xd9Var;
        this.r = ab7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        gw1 gw1Var = this.s;
        if (gw1Var.jd != null) {
            gw1Var.jd = null;
            if (this.b) {
                gw1Var.y6(new fr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                gw1Var.y6(new hk1(this, this.r, (byte) 19));
            }
            gw1Var.L5(true);
        }
    }
}
