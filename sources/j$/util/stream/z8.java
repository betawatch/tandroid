package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class z8 extends b {
    public final a j;
    public final IntFunction k;
    public final boolean l;
    public long m;
    public boolean n;
    public volatile boolean o;

    public z8(a aVar, a aVar2, Spliterator spliterator, IntFunction intFunction) {
        super(aVar2, spliterator);
        this.j = aVar;
        this.k = intFunction;
        this.l = e7.ORDERED.n(aVar2.f);
    }

    @Override // j$.util.stream.d
    public final Object a() {
        z1 I = this.a.I(-1L, this.k);
        p5 M = this.j.M(this.a.f, I);
        a aVar = this.a;
        boolean A = aVar.A(this.b, aVar.R(M));
        this.n = A;
        if (A) {
            g();
        }
        h2 build = I.build();
        this.m = build.count();
        return build;
    }

    @Override // j$.util.stream.d
    public final d c(Spliterator spliterator) {
        return new z8(this, spliterator);
    }

    @Override // j$.util.stream.b
    public final void f() {
        this.i = true;
        if (this.l && this.o) {
            d(x3.E(this.j.H()));
        }
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return x3.E(this.j.H());
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        Object C;
        d dVar = this.d;
        if (dVar != null) {
            this.n = ((z8) dVar).n | ((z8) this.e).n;
            if (this.l && this.i) {
                this.m = 0L;
                C = x3.E(this.j.H());
            } else {
                if (this.l) {
                    z8 z8Var = (z8) this.d;
                    if (z8Var.n) {
                        this.m = z8Var.m;
                        C = (h2) z8Var.i();
                    }
                }
                z8 z8Var2 = (z8) this.d;
                long j = z8Var2.m;
                z8 z8Var3 = (z8) this.e;
                this.m = j + z8Var3.m;
                C = z8Var2.m == 0 ? (h2) z8Var3.i() : z8Var3.m == 0 ? (h2) z8Var2.i() : x3.C(this.j.H(), (h2) ((z8) this.d).i(), (h2) ((z8) this.e).i());
            }
            d(C);
        }
        this.o = true;
        super.onCompletion(countedCompleter);
    }

    public z8(z8 z8Var, Spliterator spliterator) {
        super(z8Var, spliterator);
        this.j = z8Var.j;
        this.k = z8Var.k;
        this.l = z8Var.l;
    }
}
