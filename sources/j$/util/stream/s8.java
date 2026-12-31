package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class s8 extends a1 implements w8 {
    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        return (h2) new y8(this, aVar, spliterator, intFunction).invoke();
    }

    @Override // j$.util.stream.a
    public final Spliterator K(a aVar, Spliterator spliterator) {
        return e7.ORDERED.n(aVar.f) ? J(aVar, spliterator, new d1((byte) 27)).spliterator() : new b9((Spliterator.OfInt) aVar.S(spliterator));
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        return new r8(this, p5Var, false);
    }

    @Override // j$.util.stream.w8
    public final x8 g(z1 z1Var, boolean z) {
        return new r8(this, z1Var, z);
    }
}
