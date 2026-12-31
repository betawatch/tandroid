package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class y8 extends d {
    public final a h;
    public final IntFunction i;
    public final boolean j;
    public long k;
    public long l;

    public y8(a aVar, a aVar2, Spliterator spliterator, IntFunction intFunction) {
        super(aVar2, spliterator);
        this.h = aVar;
        this.i = intFunction;
        this.j = e7.ORDERED.n(aVar2.f);
    }

    @Override // j$.util.stream.d
    public final Object a() {
        long j;
        boolean b = b();
        if (!b && this.j) {
            e7 e7Var = e7.SIZED;
            a aVar = this.h;
            int i = aVar.c;
            int i2 = e7Var.e;
            if ((i & i2) == i2) {
                j = aVar.F(this.b);
                z1 I = this.a.I(j, this.i);
                x8 g = ((w8) this.h).g(I, (this.j || b) ? false : true);
                this.a.Q(this.b, g);
                h2 build = I.build();
                this.k = build.count();
                this.l = g.v();
                return build;
            }
        }
        j = -1;
        z1 I2 = this.a.I(j, this.i);
        x8 g2 = ((w8) this.h).g(I2, (this.j || b) ? false : true);
        this.a.Q(this.b, g2);
        h2 build2 = I2.build();
        this.k = build2.count();
        this.l = g2.v();
        return build2;
    }

    @Override // j$.util.stream.d
    public final d c(Spliterator spliterator) {
        return new y8(this, spliterator);
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        d dVar = this.d;
        if (dVar != null) {
            if (this.j) {
                y8 y8Var = (y8) dVar;
                long j = y8Var.l;
                this.l = j;
                if (j == y8Var.k) {
                    this.l = j + ((y8) this.e).l;
                }
            }
            y8 y8Var2 = (y8) dVar;
            long j2 = y8Var2.k;
            y8 y8Var3 = (y8) this.e;
            this.k = j2 + y8Var3.k;
            h2 C = y8Var2.k == 0 ? (h2) y8Var3.f : y8Var3.k == 0 ? (h2) y8Var2.f : x3.C(this.h.H(), (h2) ((y8) this.d).f, (h2) ((y8) this.e).f);
            if (b() && this.j) {
                C = C.e(this.l, C.count(), this.i);
            }
            this.f = C;
        }
        super.onCompletion(countedCompleter);
    }

    public y8(y8 y8Var, Spliterator spliterator) {
        super(y8Var, spliterator);
        this.h = y8Var.h;
        this.i = y8Var.i;
        this.j = y8Var.j;
    }
}
