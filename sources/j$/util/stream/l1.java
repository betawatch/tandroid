package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.LongBinaryOperator;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public abstract class l1 extends a implements LongStream {
    public static j$.util.z0 T(Spliterator spliterator) {
        if (spliterator instanceof j$.util.z0) {
            return (j$.util.z0) spliterator;
        }
        if (!n8.a) {
            throw new UnsupportedOperationException("LongStream.adapt(Spliterator<Long> s)");
        }
        n8.a(a.class, "using LongStream.adapt(Spliterator<Long> s)");
        throw null;
    }

    @Override // j$.util.stream.a
    public final h2 E(a aVar, Spliterator spliterator, boolean z, IntFunction intFunction) {
        return x3.B(aVar, spliterator, z);
    }

    @Override // j$.util.stream.a
    public final boolean G(Spliterator spliterator, p5 p5Var) {
        LongConsumer m0Var;
        boolean q;
        j$.util.z0 T = T(spliterator);
        if (p5Var instanceof LongConsumer) {
            m0Var = (LongConsumer) p5Var;
        } else {
            if (n8.a) {
                n8.a(a.class, "using LongStream.adapt(Sink<Long> s)");
                throw null;
            }
            Objects.requireNonNull(p5Var);
            m0Var = new j$.util.m0(p5Var, (byte) 1);
        }
        do {
            q = p5Var.q();
            if (q) {
                break;
            }
        } while (T.tryAdvance(m0Var));
        return q;
    }

    @Override // j$.util.stream.a
    public final f7 H() {
        return f7.LONG_VALUE;
    }

    @Override // j$.util.stream.a
    public final z1 I(long j, IntFunction intFunction) {
        return x3.M(j);
    }

    @Override // j$.util.stream.a
    public final Spliterator P(a aVar, Supplier supplier, boolean z) {
        return new t7(aVar, supplier, z);
    }

    @Override // j$.util.stream.LongStream
    public final LongStream a() {
        int i = h9.a;
        Objects.requireNonNull(null);
        return new k6(this, h9.a, (byte) 1);
    }

    @Override // j$.util.stream.LongStream
    public final f0 asDoubleStream() {
        return new u(this, e7.n, (byte) 5);
    }

    @Override // j$.util.stream.LongStream
    public final j$.util.b0 average() {
        long j = ((long[]) collect(new d1((byte) 4), new d1((byte) 5), new d1((byte) 6)))[0];
        return j > 0 ? new j$.util.b0(r4[1] / j) : j$.util.b0.c;
    }

    @Override // j$.util.stream.LongStream
    public final LongStream b() {
        Objects.requireNonNull(null);
        return new w(this, e7.t, (byte) 5);
    }

    @Override // j$.util.stream.LongStream
    public final Stream boxed() {
        return new s(this, 0, new d1((byte) 3), (byte) 2);
    }

    @Override // j$.util.stream.LongStream
    public final LongStream c() {
        int i = h9.a;
        Objects.requireNonNull(null);
        return new k6(this, h9.b, (byte) 2);
    }

    @Override // j$.util.stream.LongStream
    public final Object collect(Supplier supplier, ObjLongConsumer objLongConsumer, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        r rVar = new r(biConsumer, (byte) 2);
        Objects.requireNonNull(supplier);
        Objects.requireNonNull(objLongConsumer);
        Objects.requireNonNull(rVar);
        return C(new c4(f7.LONG_VALUE, rVar, objLongConsumer, supplier, (byte) 0));
    }

    @Override // j$.util.stream.LongStream
    public final long count() {
        return ((Long) C(new e4((byte) 0))).longValue();
    }

    @Override // j$.util.stream.LongStream
    public final LongStream d(j$.time.v vVar) {
        Objects.requireNonNull(vVar);
        return new h1(this, e7.p | e7.n | e7.t, vVar, (byte) 0);
    }

    @Override // j$.util.stream.LongStream
    public final LongStream distinct() {
        return ((h5) boxed()).distinct().mapToLong(new d1((byte) 10));
    }

    @Override // j$.util.stream.LongStream
    public final LongStream e() {
        Objects.requireNonNull(null);
        return new w(this, e7.p | e7.n, (byte) 3);
    }

    @Override // j$.util.stream.LongStream
    public final j$.util.d0 findAny() {
        return (j$.util.d0) C(j0.d);
    }

    @Override // j$.util.stream.LongStream
    public final j$.util.d0 findFirst() {
        return (j$.util.d0) C(j0.c);
    }

    public void forEach(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        C(new q0(longConsumer, false));
    }

    public void forEachOrdered(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        C(new q0(longConsumer, true));
    }

    @Override // j$.util.stream.LongStream
    public final f0 h() {
        Objects.requireNonNull(null);
        return new u(this, e7.p | e7.n, (byte) 6);
    }

    @Override // j$.util.stream.BaseStream
    public final j$.util.p0 iterator() {
        j$.util.z0 spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new j$.util.g1(spliterator);
    }

    @Override // j$.util.stream.LongStream
    public final boolean j() {
        return ((Boolean) C(x3.P(u1.NONE))).booleanValue();
    }

    @Override // j$.util.stream.LongStream
    public final LongStream limit(long j) {
        if (j >= 0) {
            return a6.f(this, 0L, j);
        }
        j$.time.g.c(Long.toString(j));
        return null;
    }

    @Override // j$.util.stream.LongStream
    public final boolean m() {
        return ((Boolean) C(x3.P(u1.ANY))).booleanValue();
    }

    @Override // j$.util.stream.LongStream
    public final Stream mapToObj(LongFunction longFunction) {
        Objects.requireNonNull(longFunction);
        return new s(this, e7.p | e7.n, longFunction, (byte) 2);
    }

    @Override // j$.util.stream.LongStream
    public final j$.util.d0 max() {
        return reduce(new d1((byte) 7));
    }

    @Override // j$.util.stream.LongStream
    public final j$.util.d0 min() {
        return reduce(new d1((byte) 9));
    }

    @Override // j$.util.stream.LongStream
    public final LongStream peek(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return new h1(this, longConsumer);
    }

    @Override // j$.util.stream.LongStream
    public final long reduce(long j, LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return ((Long) C(new y3(f7.LONG_VALUE, longBinaryOperator, j))).longValue();
    }

    @Override // j$.util.stream.LongStream
    public final LongStream skip(long j) {
        if (j >= 0) {
            return j == 0 ? this : a6.f(this, j, -1L);
        }
        j$.time.g.c(Long.toString(j));
        return null;
    }

    @Override // j$.util.stream.LongStream
    public final LongStream sorted() {
        return new k6(this, e7.q | e7.o, (byte) 0);
    }

    @Override // j$.util.stream.a, j$.util.stream.BaseStream
    public final j$.util.z0 spliterator() {
        return T(super.spliterator());
    }

    @Override // j$.util.stream.LongStream
    public final long sum() {
        return reduce(0L, new d1((byte) 8));
    }

    @Override // j$.util.stream.LongStream
    public final j$.util.z summaryStatistics() {
        return (j$.util.z) collect(new j$.time.format.a((byte) 17), new d1((byte) 0), new d1((byte) 1));
    }

    @Override // j$.util.stream.LongStream
    public final boolean t() {
        return ((Boolean) C(x3.P(u1.ALL))).booleanValue();
    }

    @Override // j$.util.stream.LongStream
    public final long[] toArray() {
        return (long[]) x3.I((f2) D(new d1((byte) 2))).b();
    }

    @Override // j$.util.stream.LongStream
    public final IntStream x() {
        Objects.requireNonNull(null);
        return new v(this, e7.p | e7.n, (byte) 3);
    }

    @Override // j$.util.stream.LongStream
    public final j$.util.d0 reduce(LongBinaryOperator longBinaryOperator) {
        Objects.requireNonNull(longBinaryOperator);
        return (j$.util.d0) C(new a4(f7.LONG_VALUE, longBinaryOperator, (byte) 0));
    }
}
