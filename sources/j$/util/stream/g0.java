package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class g0 implements l8 {
    public final int a;
    public final Object b;
    public final Predicate c;
    public final Supplier d;

    public g0(boolean z, f7 f7Var, Object obj, Predicate predicate, Supplier supplier) {
        this.a = e7.u | (z ? 0 : e7.r);
        this.b = obj;
        this.c = predicate;
        this.d = supplier;
    }

    @Override // j$.util.stream.l8
    public final Object a(a aVar, Spliterator spliterator) {
        m8 m8Var = (m8) this.d.get();
        aVar.Q(spliterator, m8Var);
        Object obj = m8Var.get();
        return obj != null ? obj : this.b;
    }

    @Override // j$.util.stream.l8
    public final Object b(a aVar, Spliterator spliterator) {
        return new m0(this, e7.ORDERED.n(aVar.f), aVar, spliterator).invoke();
    }

    @Override // j$.util.stream.l8
    public final int c() {
        return this.a;
    }
}
