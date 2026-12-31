package j$.util.stream;

import java.util.function.DoublePredicate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class v8 extends i5 implements x8 {
    public v8(i6 i6Var, p5 p5Var, boolean z) {
        super(p5Var);
    }

    @Override // j$.util.stream.m5, j$.util.stream.p5
    public final void accept(double d) {
        DoublePredicate doublePredicate = null;
        doublePredicate.test(d);
        throw null;
    }

    @Override // j$.util.stream.x8
    public final long v() {
        return 0L;
    }
}
