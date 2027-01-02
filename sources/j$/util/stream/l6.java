package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class l6 extends f5 {
    public final boolean l;
    public final Comparator m;

    public l6(h5 h5Var, Comparator comparator) {
        super(h5Var, e7.q | e7.p);
        this.l = false;
        this.m = (Comparator) Objects.requireNonNull(comparator);
    }

    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        if (e7.SORTED.n(aVar.f) && this.l) {
            return aVar.B(spliterator, false, intFunction);
        }
        Object[] g = aVar.B(spliterator, true, intFunction).g(intFunction);
        Arrays.sort(g, this.m);
        return new k2(g);
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        Objects.requireNonNull(p5Var);
        if (e7.SORTED.n(i) && this.l) {
            return p5Var;
        }
        boolean n = e7.SIZED.n(i);
        Comparator comparator = this.m;
        return n ? new q6(p5Var, comparator) : new m6(p5Var, comparator);
    }

    public l6(h5 h5Var) {
        super(h5Var, e7.q | e7.o);
        this.l = true;
        this.m = j$.util.f.INSTANCE;
    }
}
