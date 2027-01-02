// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class en0 implements rm0 {
    public final ave a;
    public dn0 b;
    public dn0 c;
    public dn0 d;
    public dn0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public en0(ave aveVar) {
        this.a = aveVar;
        float O = pm.O(1.0f);
        float O2 = pm.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = pm.O(1.0f);
        float O4 = pm.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    @Override // rm0
    public float R0() {
        return 0.0f;
    }

    @Override // rm0
    public int T() {
        return a(this.c);
    }

    public final int a(dn0 dn0Var) {
        boolean z = false;
        if (dn0Var == null) {
            return 0;
        }
        ave aveVar = this.a;
        if ((aveVar instanceof e53) || (aveVar == null ? eve.I.o() : aveVar.a())) {
            z = true;
        }
        return dn0Var.g(aveVar, z);
    }

    @Override // rm0
    public int a1() {
        return 0;
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new cn0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new cn0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new cn0(i2, i, (byte) 0);
    }

    @Override // rm0
    public int l0() {
        return 0;
    }

    @Override // rm0
    public final int m() {
        return a(this.e);
    }

    @Override // rm0
    public int r0() {
        return a(this.d);
    }

    @Override // rm0
    public int w1() {
        return a(this.b);
    }
}
