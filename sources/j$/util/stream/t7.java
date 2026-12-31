package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class t7 extends g7 implements j$.util.z0 {
    @Override // j$.util.stream.g7
    public final void d() {
        y6 y6Var = new y6();
        this.h = y6Var;
        Objects.requireNonNull(y6Var);
        this.e = this.b.R(new s7(y6Var, (byte) 1));
        this.f = new j$.time.v((byte) 11, this);
    }

    @Override // j$.util.stream.g7
    public final g7 e(Spliterator spliterator) {
        return new t7(this.b, spliterator, this.a);
    }

    @Override // j$.util.c1
    public final void forEachRemaining(LongConsumer longConsumer) {
        if (this.h != null || this.i) {
            while (tryAdvance(longConsumer)) {
            }
            return;
        }
        Objects.requireNonNull(longConsumer);
        c();
        Objects.requireNonNull(longConsumer);
        s7 s7Var = new s7(longConsumer, (byte) 0);
        this.b.Q(this.d, s7Var);
        this.i = true;
    }

    @Override // j$.util.c1
    public final boolean tryAdvance(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        boolean a = a();
        if (a) {
            y6 y6Var = (y6) this.h;
            long j = this.g;
            int k = y6Var.k(j);
            longConsumer.accept((y6Var.c == 0 && k == 0) ? ((long[]) y6Var.e)[(int) j] : ((long[][]) y6Var.f)[k][(int) (j - y6Var.d[k])]);
        }
        return a;
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final j$.util.z0 trySplit() {
        return (j$.util.z0) super.trySplit();
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final j$.util.c1 trySplit() {
        return (j$.util.z0) super.trySplit();
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (j$.util.z0) super.trySplit();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.time.a.j(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.time.a.A(this, consumer);
    }
}
