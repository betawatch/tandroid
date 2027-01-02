package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.Predicate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class o8 extends f5 implements w8 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Predicate m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o8(h5 h5Var, int i, Predicate predicate, byte b) {
        super(h5Var, i);
        this.l = b;
        this.m = predicate;
    }

    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        switch (this.l) {
            case 0:
                return (h2) new z8(this, aVar, spliterator, intFunction).invoke();
            default:
                return (h2) new y8(this, aVar, spliterator, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.a
    public final Spliterator K(a aVar, Spliterator spliterator) {
        byte b = 12;
        switch (this.l) {
            case 0:
                return e7.ORDERED.n(aVar.f) ? J(aVar, spliterator, new d1(b)).spliterator() : new f9(aVar.S(spliterator), this.m, (byte) 1);
            default:
                return e7.ORDERED.n(aVar.f) ? J(aVar, spliterator, new d1(b)).spliterator() : new f9(aVar.S(spliterator), this.m, (byte) 0);
        }
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        switch (this.l) {
            case 0:
                return new m(this, p5Var);
            default:
                return new p8(this, p5Var, false);
        }
    }

    @Override // j$.util.stream.w8
    public final x8 g(z1 z1Var, boolean z) {
        return new p8(this, z1Var, z);
    }
}
