// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mb4 {
    public final ib4 a;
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
    public final /* synthetic */ nb4 q;
    public final long b = nb4.g.nextLong();
    public final ArrayList i = new ArrayList();
    public float l = Float.MAX_VALUE;

    public mb4(nb4 nb4Var, ib4 ib4Var, long j) {
        this.q = nb4Var;
        this.a = ib4Var;
        this.p = j;
        this.f = j;
        this.c = j;
        b(ib4Var, j);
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

    public final void b(ib4 ib4Var, long j) {
        float f = ib4Var.g;
        float f2 = ib4Var.f;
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
        this.j = ib4Var.h;
        this.k = ib4Var.i;
    }
}
