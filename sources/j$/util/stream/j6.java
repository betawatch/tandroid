package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Arrays;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class j6 extends a1 {
    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        if (e7.SORTED.n(aVar.f)) {
            return aVar.B(spliterator, false, intFunction);
        }
        int[] iArr = (int[]) ((d2) aVar.B(spliterator, true, intFunction)).b();
        Arrays.sort(iArr);
        return new c3(iArr);
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        Objects.requireNonNull(p5Var);
        return e7.SORTED.n(i) ? p5Var : e7.SIZED.n(i) ? new o6(p5Var) : new g6(p5Var);
    }
}
