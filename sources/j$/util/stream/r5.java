package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class r5 extends f5 {
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(h5 h5Var, int i, long j, long j2) {
        super(h5Var, i);
        this.l = j;
        this.m = j2;
    }

    @Override // j$.util.stream.a
    public final h2 J(a aVar, Spliterator spliterator, IntFunction intFunction) {
        long j;
        long j2;
        long F = aVar.F(spliterator);
        if (F > 0 && spliterator.hasCharacteristics(TLObject.FLAG_14)) {
            a aVar2 = aVar;
            while (aVar2.e > 0) {
                aVar2 = aVar2.b;
            }
            return x3.y(aVar, a6.h(aVar2.H(), spliterator, this.l, this.m), true, intFunction);
        }
        if (e7.ORDERED.n(aVar.f)) {
            return (h2) new z5(this, aVar, spliterator, intFunction, this.l, this.m).invoke();
        }
        Spliterator S = aVar.S(spliterator);
        long j3 = this.l;
        long j4 = this.m;
        if (j3 <= F) {
            long j5 = F - j3;
            j = j4 >= 0 ? Math.min(j4, j5) : j5;
            j2 = 0;
        } else {
            j = j4;
            j2 = j3;
        }
        return x3.y(this, new e8(S, j2, j), true, intFunction);
    }

    @Override // j$.util.stream.a
    public final Spliterator K(a aVar, Spliterator spliterator) {
        long F = aVar.F(spliterator);
        if (F > 0 && spliterator.hasCharacteristics(TLObject.FLAG_14)) {
            Spliterator S = aVar.S(spliterator);
            long j = this.l;
            return new y7(S, j, a6.b(j, this.m));
        }
        if (e7.ORDERED.n(aVar.f)) {
            return ((h2) new z5(this, aVar, spliterator, new d1((byte) 12), this.l, this.m).invoke()).spliterator();
        }
        Spliterator S2 = aVar.S(spliterator);
        long j2 = this.l;
        long j3 = this.m;
        if (j2 <= F) {
            long j4 = F - j2;
            j3 = j3 >= 0 ? Math.min(j3, j4) : j4;
            j2 = 0;
        }
        return new e8(S2, j2, j3);
    }

    @Override // j$.util.stream.a
    public final p5 M(int i, p5 p5Var) {
        return new q5(this, p5Var);
    }
}
