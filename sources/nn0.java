// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class nn0 implements kn0 {
    public final f6c a;
    public mn0 b;
    public mn0 c;
    public mn0 d;
    public mn0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public nn0(f6c f6cVar) {
        this.a = f6cVar;
        float O = cm.O(1.0f);
        float O2 = cm.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = cm.O(1.0f);
        float O4 = cm.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override // kn0
    public float C0() {
        return this.r;
    }

    @Override // zm0
    public int C1() {
        return a(this.b);
    }

    @Override // zm0
    public int G0() {
        return a(this.d);
    }

    @Override // zm0
    public final float J0() {
        return -1.0f;
    }

    @Override // zm0
    public final float K0() {
        return -1.0f;
    }

    @Override // zm0
    public int O() {
        return a(this.c);
    }

    public final int a(mn0 mn0Var) {
        boolean z = false;
        if (mn0Var == null) {
            return 0;
        }
        f6c f6cVar = this.a;
        if ((f6cVar instanceof y93) || (f6cVar == null ? j6c.I.o() : f6cVar.a())) {
            z = true;
        }
        return mn0Var.o(f6cVar, z);
    }

    public final void b(int i, int i2) {
        this.b = new ln0(i2, i, (byte) 0);
    }

    @Override // kn0
    public final float b0() {
        return this.h;
    }

    public final void c(int i, int i2) {
        this.d = new ln0(i2, i, (byte) 0);
    }

    public final void d(int i, int i2) {
        this.c = new ln0(i2, i, (byte) 0);
    }

    @Override // kn0
    public float d1() {
        return this.n;
    }

    @Override // zm0
    public final int j() {
        return a(this.e);
    }

    @Override // kn0
    public final float n0() {
        return 0.0f;
    }

    @Override // zm0
    public float n1() {
        return 0.0f;
    }

    @Override // zm0
    public int o1() {
        return 0;
    }

    @Override // kn0
    public final float s0() {
        return this.f;
    }

    @Override // zm0
    public int z0() {
        return 0;
    }
}
