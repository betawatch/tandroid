// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class as1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hk9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ vk9 n;
    public final /* synthetic */ ug7 r;
    public final /* synthetic */ zw1 s;

    public as1(zw1 zw1Var, boolean z, boolean z2, int i, boolean z3, hk9 hk9Var, float f, float f2, vk9 vk9Var, ug7 ug7Var) {
        this.s = zw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = hk9Var;
        this.f = f;
        this.h = f2;
        this.n = vk9Var;
        this.r = ug7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        zw1 zw1Var = this.s;
        if (zw1Var.nd != null) {
            zw1Var.nd = null;
            if (this.b) {
                zw1Var.F6(new zr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                zw1Var.F6(new bl1(this, this.r, (byte) 20));
            }
            zw1Var.S5(true);
        }
    }
}
