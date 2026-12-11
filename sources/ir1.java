// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ir1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ec9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ sc9 n;
    public final /* synthetic */ ca7 r;
    public final /* synthetic */ hw1 s;

    public ir1(hw1 hw1Var, boolean z, boolean z2, int i, boolean z3, ec9 ec9Var, float f, float f2, sc9 sc9Var, ca7 ca7Var) {
        this.s = hw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = ec9Var;
        this.f = f;
        this.h = f2;
        this.n = sc9Var;
        this.r = ca7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        hw1 hw1Var = this.s;
        if (hw1Var.kd != null) {
            hw1Var.kd = null;
            if (this.b) {
                hw1Var.A6(new hr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                hw1Var.A6(new ek1(this, this.r, (byte) 21));
            }
            hw1Var.N5(true);
        }
    }
}
