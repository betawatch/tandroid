package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class r7 extends g7 implements Spliterator.OfInt {
    @Override // j$.util.stream.g7
    public final void d() {
        w6 w6Var = new w6();
        this.h = w6Var;
        Objects.requireNonNull(w6Var);
        this.e = this.b.R(new q7(w6Var, (byte) 1));
        this.f = new j$.time.v((byte) 10, this);
    }

    @Override // j$.util.stream.g7
    public final g7 e(Spliterator spliterator) {
        return new r7(this.b, spliterator, this.a);
    }

    @Override // j$.util.c1
    public final void forEachRemaining(IntConsumer intConsumer) {
        if (this.h != null || this.i) {
            while (tryAdvance(intConsumer)) {
            }
            return;
        }
        Objects.requireNonNull(intConsumer);
        c();
        Objects.requireNonNull(intConsumer);
        q7 q7Var = new q7(intConsumer, (byte) 0);
        this.b.Q(this.d, q7Var);
        this.i = true;
    }

    @Override // j$.util.c1
    public final boolean tryAdvance(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        boolean a = a();
        if (a) {
            w6 w6Var = (w6) this.h;
            long j = this.g;
            int k = w6Var.k(j);
            intConsumer.accept((w6Var.c == 0 && k == 0) ? ((int[]) w6Var.e)[(int) j] : ((int[][]) w6Var.f)[k][(int) (j - w6Var.d[k])]);
        }
        return a;
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) super.trySplit();
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final j$.util.c1 trySplit() {
        return (Spliterator.OfInt) super.trySplit();
    }

    @Override // j$.util.stream.g7, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (Spliterator.OfInt) super.trySplit();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.time.a.i(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.time.a.z(this, consumer);
    }
}
