// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gr1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ gd9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ud9 n;
    public final /* synthetic */ xa7 r;
    public final /* synthetic */ gw1 s;

    public gr1(gw1 gw1Var, boolean z, boolean z2, int i, boolean z3, gd9 gd9Var, float f, float f2, ud9 ud9Var, xa7 xa7Var) {
        this.s = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = gd9Var;
        this.f = f;
        this.h = f2;
        this.n = ud9Var;
        this.r = xa7Var;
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
