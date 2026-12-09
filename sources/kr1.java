// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kr1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nc9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ bd9 n;
    public final /* synthetic */ pa7 r;
    public final /* synthetic */ kw1 s;

    public kr1(kw1 kw1Var, boolean z, boolean z2, int i, boolean z3, nc9 nc9Var, float f, float f2, bd9 bd9Var, pa7 pa7Var) {
        this.s = kw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = nc9Var;
        this.f = f;
        this.h = f2;
        this.n = bd9Var;
        this.r = pa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        kw1 kw1Var = this.s;
        if (kw1Var.gd != null) {
            kw1Var.gd = null;
            if (this.b) {
                kw1Var.z6(new jr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                kw1Var.z6(new hk1(this, this.r, (byte) 21));
            }
            kw1Var.M5(true);
        }
    }
}
