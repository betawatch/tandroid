// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ti4 {
    public final oi4 a;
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
    public final /* synthetic */ ui4 q;
    public final long b = ui4.g.nextLong();
    public final ArrayList i = new ArrayList();
    public float l = Float.MAX_VALUE;

    public ti4(ui4 ui4Var, oi4 oi4Var, long j) {
        this.q = ui4Var;
        this.a = oi4Var;
        this.p = j;
        this.f = j;
        this.c = j;
        b(oi4Var, j);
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

    public final void b(oi4 oi4Var, long j) {
        float f = oi4Var.g;
        float f2 = oi4Var.f;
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
        this.j = oi4Var.h;
        this.k = oi4Var.i;
    }
}
