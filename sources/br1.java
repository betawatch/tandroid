// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class br1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hf9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ vf9 n;
    public final /* synthetic */ fc7 r;
    public final /* synthetic */ zv1 s;

    public br1(zv1 zv1Var, boolean z, boolean z2, int i, boolean z3, hf9 hf9Var, float f, float f2, vf9 vf9Var, fc7 fc7Var) {
        this.s = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = hf9Var;
        this.f = f;
        this.h = f2;
        this.n = vf9Var;
        this.r = fc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        zv1 zv1Var = this.s;
        if (zv1Var.md != null) {
            zv1Var.md = null;
            if (this.b) {
                zv1Var.y6(new ar1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                zv1Var.y6(new ek1(this, this.r, (byte) 19));
            }
            zv1Var.L5(true);
        }
    }
}
