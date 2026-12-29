// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class nn0 implements an0 {
    public final ule a;
    public mn0 b;
    public mn0 c;
    public mn0 d;
    public mn0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public nn0(ule uleVar) {
        this.a = uleVar;
        float O = nm.O(1.0f);
        float O2 = nm.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = nm.O(1.0f);
        float O4 = nm.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override // an0
    public int D0() {
        return 0;
    }

    @Override // an0
    public int N1() {
        return a(this.b);
    }

    @Override // an0
    public int O0() {
        return a(this.d);
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    public final int a(mn0 mn0Var) {
        boolean z = false;
        if (mn0Var == null) {
            return 0;
        }
        ule uleVar = this.a;
        if ((uleVar instanceof y73) || (uleVar == null ? yle.I.o() : uleVar.a())) {
            z = true;
        }
        return mn0Var.e(uleVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new ln0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new ln0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new ln0(i2, i, (byte) 0);
    }

    @Override // an0
    public int k0() {
        return a(this.c);
    }

    @Override // an0
    public final int l() {
        return a(this.e);
    }

    @Override // an0
    public float u1() {
        return 0.0f;
    }

    @Override // an0
    public int v1() {
        return 0;
    }
}
