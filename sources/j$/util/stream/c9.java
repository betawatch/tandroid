package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class c9 extends d9 {
    @Override // j$.util.stream.g9
    public final Spliterator b(Spliterator spliterator) {
        return new c9((Spliterator.OfInt) spliterator, this);
    }

    @Override // j$.util.Spliterator.OfInt
    public final boolean tryAdvance(IntConsumer intConsumer) {
        if (!this.c || !a() || !((Spliterator.OfInt) this.a).tryAdvance((IntConsumer) this)) {
            this.c = false;
            return false;
        }
        IntPredicate intPredicate = null;
        intPredicate.test(this.e);
        throw null;
    }

    @Override // j$.util.stream.g9, j$.util.Spliterator
    public final Spliterator.OfInt trySplit() {
        if (this.b.get()) {
            return null;
        }
        return (Spliterator.OfInt) super.trySplit();
    }

    @Override // j$.util.stream.d9, j$.util.c1
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        tryAdvance((IntConsumer) obj);
        return false;
    }
}
