package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Arrays;
import java.util.function.IntFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class i6 extends a0 implements w8 {
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i6(a aVar, int i, byte b) {
        super(aVar, i);
        this.l = b;
    }

    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        switch (this.l) {
            case 0:
                if (e7.SORTED.n(aVar.f)) {
                    return aVar.B(spliterator, false, intFunction);
                }
                double[] dArr = (double[]) ((b2) aVar.B(spliterator, true, intFunction)).b();
                Arrays.sort(dArr);
                return new t2(dArr);
            case 1:
                return (h2) new z8(this, aVar, spliterator, intFunction).invoke();
            default:
                return (h2) new y8(this, aVar, spliterator, intFunction).invoke();
        }
    }

    @Override // j$.util.stream.a
    public final Spliterator K(a aVar, Spliterator spliterator) {
        final byte b = 0;
        final byte b2 = 1;
        switch (this.l) {
            case 1:
                return e7.ORDERED.n(aVar.f) ? J(aVar, spliterator, new IntFunction() { // from class: j$.util.stream.u8
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i) {
                        switch (b) {
                            case 0:
                                return new Double[i];
                            default:
                                return new Double[i];
                        }
                    }
                }).spliterator() : new a9((j$.util.u0) aVar.S(spliterator), b2);
            case 2:
                return e7.ORDERED.n(aVar.f) ? J(aVar, spliterator, new IntFunction() { // from class: j$.util.stream.u8
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i) {
                        switch (b2) {
                            case 0:
                                return new Double[i];
                            default:
                                return new Double[i];
                        }
                    }
                }).spliterator() : new a9((j$.util.u0) aVar.S(spliterator), b);
            default:
                return super.K(aVar, spliterator);
        }
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        switch (this.l) {
            case 0:
                Objects.requireNonNull(p5Var);
                if (e7.SORTED.n(i)) {
                    return p5Var;
                }
                return e7.SIZED.n(i) ? new n6(p5Var) : new f6(p5Var);
            case 1:
                return new t(this, p5Var, (byte) 4);
            default:
                return new v8(this, p5Var, false);
        }
    }

    @Override // j$.util.stream.w8
    public final x8 g(z1 z1Var, boolean z) {
        return new v8(this, z1Var, z);
    }
}
