// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class je4 {
    public final fe4 a;
    public final long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public boolean h;
    public float j;
    public float k;
    public float m;
    public float n;
    public float o;
    public long p;
    public final /* synthetic */ ke4 q;
    public final long b = ke4.g.nextLong();
    public final ArrayList i = new ArrayList();
    public float l = Float.MAX_VALUE;

    public je4(ke4 ke4Var, fe4 fe4Var, long j) {
        this.q = ke4Var;
        this.a = fe4Var;
        this.p = j;
        this.f = j;
        this.c = j;
        b(fe4Var, j);
    }

    public final void a(long j) {
        long j2 = this.f;
        if (j2 < 0 || this.h) {
            return;
        }
        this.d = (j - j2) + this.d;
        this.e = Math.max(0L, Math.min(j, this.q.f + 15000) - this.f) + this.e;
        this.f = j;
    }

    public final void b(fe4 fe4Var, long j) {
        float f = fe4Var.g;
        float f2 = fe4Var.f;
        float f3 = this.m;
        if (f3 > 0.0f && (f2 > this.o || f < this.n)) {
            if (j - this.p >= 300) {
                this.i.add(new float[]{this.l, f3});
            }
            this.l = Float.MAX_VALUE;
            this.m = 0.0f;
            this.p = j;
        }
        float f4 = this.l;
        this.n = f2;
        this.l = Math.min(f4, f2);
        float f5 = this.m;
        this.o = f;
        this.m = Math.max(f5, f);
        this.j = fe4Var.h;
        this.k = fe4Var.i;
    }
}
