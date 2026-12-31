package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class q8 extends a1 {
    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        return (h2) new z8(this, aVar, spliterator, intFunction).invoke();
    }

    @Override // j$.util.stream.a
    public final Spliterator K(a aVar, Spliterator spliterator) {
        return e7.ORDERED.n(aVar.f) ? J(aVar, spliterator, new d1((byte) 26)).spliterator() : new c9((Spliterator.OfInt) aVar.S(spliterator));
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        return new x0(this, p5Var, (byte) 5);
    }
}
