// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bfa implements npc {
    public final afa a;
    public final jd8 b = new jd8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public bfa(afa afaVar) {
        this.a = afaVar;
    }

    @Override // npc
    public final void a(int i, jd8 jd8Var) {
        boolean z = (i & 1) != 0;
        int A = z ? jd8Var.b + jd8Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            jd8Var.N(A);
            this.d = 0;
        }
        while (jd8Var.a() > 0) {
            int i2 = this.d;
            jd8 jd8Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = jd8Var.A();
                    jd8Var.N(jd8Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(jd8Var.a(), 3 - this.d);
                jd8Var.k(this.d, min, jd8Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    jd8Var2.N(0);
                    jd8Var2.M(3);
                    jd8Var2.O(1);
                    int A3 = jd8Var2.A();
                    int A4 = jd8Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = jd8Var2.a;
                    if (bArr.length < i4) {
                        jd8Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(jd8Var.a(), this.c - this.d);
                jd8Var.k(this.d, min2, jd8Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        jd8Var2.M(i6);
                    } else {
                        if (ovc.q(0, i6, -1, jd8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        jd8Var2.M(this.c - 4);
                    }
                    jd8Var2.N(0);
                    this.a.b(jd8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // npc
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
        this.a.c(pbcVar, re4Var, mpcVar);
        this.f = true;
    }

    @Override // npc
    public final void d() {
        this.f = true;
    }
}
