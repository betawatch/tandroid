package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class b9 extends d9 {
    @Override // j$.util.Spliterator.OfInt
    public final boolean tryAdvance(IntConsumer intConsumer) {
        boolean z = this.c;
        Spliterator spliterator = this.a;
        if (!z) {
            return ((Spliterator.OfInt) spliterator).tryAdvance(intConsumer);
        }
        this.c = false;
        boolean tryAdvance = ((Spliterator.OfInt) spliterator).tryAdvance((IntConsumer) this);
        if (!tryAdvance) {
            return tryAdvance;
        }
        boolean a = a();
        int i = this.e;
        if (!a) {
            intConsumer.accept(i);
            return tryAdvance;
        }
        IntPredicate intPredicate = null;
        intPredicate.test(i);
        throw null;
    }

    @Override // j$.util.stream.d9, j$.util.stream.g9, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) trySplit();
    }

    @Override // j$.util.stream.d9, j$.util.stream.g9, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ j$.util.c1 trySplit() {
        return (j$.util.c1) trySplit();
    }
}
