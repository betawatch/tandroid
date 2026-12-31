package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class p7 extends g7 implements j$.util.u0 {
    @Override // j$.util.c1
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        if (this.h != null || this.i) {
            while (tryAdvance(doubleConsumer)) {
            }
            return;
        }
        Objects.requireNonNull(doubleConsumer);
        c();
        Objects.requireNonNull(doubleConsumer);
        o7 o7Var = new o7(doubleConsumer, (byte) 0);
        this.b.Q(this.d, o7Var);
        this.i = true;
    }

    @Override // j$.util.c1
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        boolean a = a();
        if (a) {
            u6 u6Var = (u6) this.h;
            long j = this.g;
            int k = u6Var.k(j);
            doubleConsumer.accept((u6Var.c == 0 && k == 0) ? ((double[]) u6Var.e)[(int) j] : ((double[][]) u6Var.f)[k][(int) (j - u6Var.d[k])]);
        }
        return a;
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final j$.util.u0 trySplit() {
        return (j$.util.u0) super.trySplit();
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final j$.util.c1 trySplit() {
        return (j$.util.u0) super.trySplit();
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (j$.util.u0) super.trySplit();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.time.a.h(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.time.a.y(this, consumer);
    }
}
