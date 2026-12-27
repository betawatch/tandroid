// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class jo0 implements wn0 {
    public final bqd a;
    public io0 b;
    public io0 c;
    public io0 d;
    public io0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public jo0(bqd bqdVar) {
        this.a = bqdVar;
        float O = an.O(1.0f);
        float O2 = an.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = an.O(1.0f);
        float O4 = an.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override // wn0
    public int D1() {
        return a(this.b);
    }

    @Override // wn0
    public int F0() {
        return a(this.d);
    }

    @Override // wn0
    public final float I0() {
        return -1.0f;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    public final int a(io0 io0Var) {
        boolean z = false;
        if (io0Var == null) {
            return 0;
        }
        bqd bqdVar = this.a;
        if ((bqdVar instanceof ta3) || (bqdVar == null ? fqd.I.o() : bqdVar.a())) {
            z = true;
        }
        return io0Var.f(bqdVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new ho0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new ho0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new ho0(i2, i, (byte) 0);
    }

    @Override // wn0
    public final int l() {
        return a(this.e);
    }

    @Override // wn0
    public int l0() {
        return a(this.c);
    }

    @Override // wn0
    public float n1() {
        return 0.0f;
    }

    @Override // wn0
    public int o1() {
        return 0;
    }

    @Override // wn0
    public int y0() {
        return 0;
    }
}
