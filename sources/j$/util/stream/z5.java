package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class z5 extends b {
    public final a j;
    public final IntFunction k;
    public final long l;
    public final long m;
    public long n;
    public volatile boolean o;

    public z5(z5 z5Var, Spliterator spliterator) {
        super(z5Var, spliterator);
        this.j = z5Var.j;
        this.k = z5Var.k;
        this.l = z5Var.l;
        this.m = z5Var.m;
    }

    @Override // j$.util.stream.d
    public final Object a() {
        if (b()) {
            e7 e7Var = e7.SIZED;
            a aVar = this.j;
            int i = aVar.c;
            int i2 = e7Var.e;
            z1 I = this.j.I((i & i2) == i2 ? aVar.F(this.b) : -1L, this.k);
            p5 M = this.j.M(this.a.f, I);
            a aVar2 = this.a;
            aVar2.A(this.b, aVar2.R(M));
            return I.build();
        }
        z1 I2 = this.j.I(-1L, this.k);
        if (this.l == 0) {
            p5 M2 = this.j.M(this.a.f, I2);
            a aVar3 = this.a;
            aVar3.A(this.b, aVar3.R(M2));
        } else {
            this.a.Q(this.b, I2);
        }
        h2 build = I2.build();
        this.n = build.count();
        this.o = true;
        this.b = null;
        return build;
    }

    @Override // j$.util.stream.d
    public final d c(Spliterator spliterator) {
        return new z5(this, spliterator);
    }

    @Override // j$.util.stream.b
    public final void f() {
        this.i = true;
        if (this.o) {
            d(x3.E(this.j.H()));
        }
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return x3.E(this.j.H());
    }

    public final long j(long j) {
        if (this.o) {
            return this.n;
        }
        z5 z5Var = (z5) this.d;
        z5 z5Var2 = (z5) this.e;
        if (z5Var == null || z5Var2 == null) {
            return this.n;
        }
        long j2 = z5Var.j(j);
        return j2 >= j ? j2 : z5Var2.j(j) + j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        if (r2 >= r0) goto L46;
     */
    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(CountedCompleter countedCompleter) {
        z5 z5Var;
        h2 E;
        d dVar = this.d;
        if (dVar != null) {
            this.n = ((z5) dVar).n + ((z5) this.e).n;
            if (this.i) {
                this.n = 0L;
                E = x3.E(this.j.H());
            } else {
                E = this.n == 0 ? x3.E(this.j.H()) : ((z5) this.d).n == 0 ? (h2) ((z5) this.e).i() : x3.C(this.j.H(), (h2) ((z5) this.d).i(), (h2) ((z5) this.e).i());
            }
            h2 h2Var = E;
            if (b()) {
                h2Var = h2Var.e(this.l, this.m >= 0 ? Math.min(h2Var.count(), this.l + this.m) : this.n, this.k);
            }
            d(h2Var);
            this.o = true;
        }
        if (this.m >= 0 && !b()) {
            long j = this.l + this.m;
            long j2 = this.o ? this.n : j(j);
            if (j2 < j) {
                z5 z5Var2 = (z5) ((d) getCompleter());
                z5 z5Var3 = this;
                while (true) {
                    if (z5Var2 != null) {
                        if (z5Var3 == z5Var2.e && (z5Var = (z5) z5Var2.d) != null) {
                            long j3 = z5Var.j(j) + j2;
                            if (j3 >= j) {
                                break;
                            } else {
                                j2 = j3;
                            }
                        }
                        z5Var3 = z5Var2;
                        z5Var2 = (z5) ((d) z5Var2.getCompleter());
                    }
                }
            }
            g();
        }
        super.onCompletion(countedCompleter);
    }

    public z5(a aVar, a aVar2, Spliterator spliterator, IntFunction intFunction, long j, long j2) {
        super(aVar2, spliterator);
        this.j = aVar;
        this.k = intFunction;
        this.l = j;
        this.m = j2;
    }
}
