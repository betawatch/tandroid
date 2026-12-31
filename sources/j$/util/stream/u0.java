package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class u0 extends CountedCompleter {
    public Spliterator a;
    public final p5 b;
    public final a c;
    public long d;

    public u0(u0 u0Var, Spliterator spliterator) {
        super(u0Var);
        this.a = spliterator;
        this.b = u0Var.b;
        this.d = u0Var.d;
        this.c = u0Var.c;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.a;
        long estimateSize = spliterator.estimateSize();
        long j = this.d;
        if (j == 0) {
            j = d.e(estimateSize);
            this.d = j;
        }
        boolean n = e7.SHORT_CIRCUIT.n(this.c.f);
        p5 p5Var = this.b;
        boolean z = false;
        while (true) {
            if (n && p5Var.q()) {
                break;
            }
            if (estimateSize <= j || (trySplit = spliterator.trySplit()) == null) {
                break;
            }
            u0 u0Var = new u0(this, trySplit);
            this.addToPendingCount(1);
            if (z) {
                spliterator = trySplit;
            } else {
                u0Var = this;
                this = u0Var;
            }
            z = !z;
            this.fork();
            this = u0Var;
            estimateSize = spliterator.estimateSize();
        }
        this.c.z(spliterator, p5Var);
        this.a = null;
        this.propagateCompletion();
    }

    public u0(a aVar, Spliterator spliterator, p5 p5Var) {
        super(null);
        this.b = p5Var;
        this.c = aVar;
        this.a = spliterator;
        this.d = 0L;
    }
}
