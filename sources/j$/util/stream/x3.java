package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import java.util.stream.Collector;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public abstract class x3 implements l8 {
    public static final z2 a = new z2();
    public static final x2 b = new x2();
    public static final y2 c = new y2();
    public static final w2 d = new w2();
    public static final int[] e = new int[0];
    public static final long[] f = new long[0];
    public static final double[] g = new double[0];

    public static d2 A(a aVar, Spliterator spliterator, boolean z) {
        long F = aVar.F(spliterator);
        if (F < 0 || !spliterator.hasCharacteristics(TLObject.FLAG_14)) {
            d2 d2Var = (d2) new m2(aVar, spliterator, new d1((byte) 15), new d1((byte) 16), (byte) 1).invoke();
            return z ? H(d2Var) : d2Var;
        }
        if (F >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        int[] iArr = new int[(int) F];
        new p3(spliterator, aVar, iArr).invoke();
        return new c3(iArr);
    }

    public static f2 B(a aVar, Spliterator spliterator, boolean z) {
        long F = aVar.F(spliterator);
        if (F < 0 || !spliterator.hasCharacteristics(TLObject.FLAG_14)) {
            f2 f2Var = (f2) new m2(aVar, spliterator, new d1((byte) 17), new d1((byte) 18), (byte) 2).invoke();
            return z ? I(f2Var) : f2Var;
        }
        if (F >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        long[] jArr = new long[(int) F];
        new q3(spliterator, aVar, jArr).invoke();
        return new l3(jArr);
    }

    public static j2 C(f7 f7Var, h2 h2Var, h2 h2Var2) {
        int i = i2.a[f7Var.ordinal()];
        if (i == 1) {
            return new s2(h2Var, h2Var2);
        }
        if (i == 2) {
            return new p2((d2) h2Var, (d2) h2Var2);
        }
        if (i == 3) {
            return new q2((f2) h2Var, (f2) h2Var2);
        }
        if (i == 4) {
            return new o2((b2) h2Var, (b2) h2Var2);
        }
        throw new IllegalStateException("Unknown shape " + f7Var);
    }

    public static w1 D(long j) {
        return (j < 0 || j >= 2147483639) ? new v2() : new u2(j);
    }

    public static a3 E(f7 f7Var) {
        int i = i2.a[f7Var.ordinal()];
        if (i == 1) {
            return a;
        }
        if (i == 2) {
            return b;
        }
        if (i == 3) {
            return c;
        }
        if (i == 4) {
            return d;
        }
        throw new IllegalStateException("Unknown shape " + f7Var);
    }

    public static h2 F(h2 h2Var, IntFunction intFunction) {
        if (h2Var.h() <= 0) {
            return h2Var;
        }
        long count = h2Var.count();
        if (count >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count);
        new w3(h2Var, objArr, (byte) 1).invoke();
        return new k2(objArr);
    }

    public static b2 G(b2 b2Var) {
        if (b2Var.h() <= 0) {
            return b2Var;
        }
        long count = b2Var.count();
        if (count >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        double[] dArr = new double[(int) count];
        new u3(b2Var, dArr, (byte) 0).invoke();
        return new t2(dArr);
    }

    public static d2 H(d2 d2Var) {
        if (d2Var.h() <= 0) {
            return d2Var;
        }
        long count = d2Var.count();
        if (count >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        int[] iArr = new int[(int) count];
        new v3(d2Var, iArr, (byte) 0).invoke();
        return new c3(iArr);
    }

    public static f2 I(f2 f2Var) {
        if (f2Var.h() <= 0) {
            return f2Var;
        }
        long count = f2Var.count();
        if (count >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        long[] jArr = new long[(int) count];
        new u3(f2Var, jArr, (byte) 0).invoke();
        return new l3(jArr);
    }

    public static Set J(Set set) {
        if (set == null || set.isEmpty()) {
            return set;
        }
        HashSet hashSet = new HashSet();
        Object next = set.iterator().next();
        if (next instanceof g) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    g gVar = (g) it.next();
                    hashSet.add(gVar == null ? null : gVar == g.CONCURRENT ? Collector.Characteristics.CONCURRENT : gVar == g.UNORDERED ? Collector.Characteristics.UNORDERED : Collector.Characteristics.IDENTITY_FINISH);
                } catch (ClassCastException e2) {
                    j$.util.g.a(e2, "java.util.stream.Collector.Characteristics");
                    throw null;
                }
            }
        } else {
            if (!(next instanceof Collector.Characteristics)) {
                j$.util.g.a(next.getClass(), "java.util.stream.Collector.Characteristics");
                throw null;
            }
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                try {
                    Collector.Characteristics characteristics = (Collector.Characteristics) it2.next();
                    hashSet.add(characteristics == null ? null : characteristics == Collector.Characteristics.CONCURRENT ? g.CONCURRENT : characteristics == Collector.Characteristics.UNORDERED ? g.UNORDERED : g.IDENTITY_FINISH);
                } catch (ClassCastException e3) {
                    j$.util.g.a(e3, "java.util.stream.Collector.Characteristics");
                    throw null;
                }
            }
        }
        return hashSet;
    }

    public static j$.time.v K(Function function) {
        j$.time.v vVar = new j$.time.v((byte) 6);
        vVar.b = function;
        return vVar;
    }

    public static x1 L(long j) {
        return (j < 0 || j >= 2147483639) ? new e3() : new d3(j);
    }

    public static y1 M(long j) {
        return (j < 0 || j >= 2147483639) ? new n3() : new m3(j);
    }

    public static j$.util.function.a N(u1 u1Var) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(u1Var);
        return new j$.util.function.a(f7.DOUBLE_VALUE, u1Var, new o1(u1Var, (byte) 2));
    }

    public static j$.util.function.a O(u1 u1Var) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(u1Var);
        return new j$.util.function.a(f7.INT_VALUE, u1Var, new o1(u1Var, (byte) 1));
    }

    public static j$.util.function.a P(u1 u1Var) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(u1Var);
        return new j$.util.function.a(f7.LONG_VALUE, u1Var, new o1(u1Var, (byte) 0));
    }

    public static j$.util.function.a Q(u1 u1Var, Predicate predicate) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(u1Var);
        return new j$.util.function.a(f7.REFERENCE, u1Var, new j$.util.function.a((Object) u1Var, (Object) predicate, (byte) 3));
    }

    public static void d() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static void e(m5 m5Var, Double d2) {
        if (n8.a) {
            n8.a(m5Var.getClass(), "{0} calling Sink.OfDouble.accept(Double)");
            throw null;
        }
        m5Var.accept(d2.doubleValue());
    }

    public static void g(n5 n5Var, Integer num) {
        if (n8.a) {
            n8.a(n5Var.getClass(), "{0} calling Sink.OfInt.accept(Integer)");
            throw null;
        }
        n5Var.accept(num.intValue());
    }

    public static void i(o5 o5Var, Long l) {
        if (n8.a) {
            n8.a(o5Var.getClass(), "{0} calling Sink.OfLong.accept(Long)");
            throw null;
        }
        o5Var.accept(l.longValue());
    }

    public static void k() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static void l() {
        throw new IllegalStateException("called wrong accept method");
    }

    public static Object[] m(g2 g2Var, IntFunction intFunction) {
        if (n8.a) {
            n8.a(g2Var.getClass(), "{0} calling Node.OfPrimitive.asArray");
            throw null;
        }
        if (g2Var.count() >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        Object[] objArr = (Object[]) intFunction.apply((int) g2Var.count());
        g2Var.f(objArr, 0);
        return objArr;
    }

    public static void n(b2 b2Var, Double[] dArr, int i) {
        if (n8.a) {
            n8.a(b2Var.getClass(), "{0} calling Node.OfDouble.copyInto(Double[], int)");
            throw null;
        }
        double[] dArr2 = (double[]) b2Var.b();
        for (int i2 = 0; i2 < dArr2.length; i2++) {
            dArr[i + i2] = Double.valueOf(dArr2[i2]);
        }
    }

    public static void o(d2 d2Var, Integer[] numArr, int i) {
        if (n8.a) {
            n8.a(d2Var.getClass(), "{0} calling Node.OfInt.copyInto(Integer[], int)");
            throw null;
        }
        int[] iArr = (int[]) d2Var.b();
        for (int i2 = 0; i2 < iArr.length; i2++) {
            numArr[i + i2] = Integer.valueOf(iArr[i2]);
        }
    }

    public static void p(f2 f2Var, Long[] lArr, int i) {
        if (n8.a) {
            n8.a(f2Var.getClass(), "{0} calling Node.OfInt.copyInto(Long[], int)");
            throw null;
        }
        long[] jArr = (long[]) f2Var.b();
        for (int i2 = 0; i2 < jArr.length; i2++) {
            lArr[i + i2] = Long.valueOf(jArr[i2]);
        }
    }

    public static void q(b2 b2Var, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            b2Var.d((DoubleConsumer) consumer);
        } else {
            if (n8.a) {
                n8.a(b2Var.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((j$.util.u0) b2Var.spliterator()).forEachRemaining(consumer);
        }
    }

    public static void r(d2 d2Var, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            d2Var.d((IntConsumer) consumer);
        } else {
            if (n8.a) {
                n8.a(d2Var.getClass(), "{0} calling Node.OfInt.forEachRemaining(Consumer)");
                throw null;
            }
            ((Spliterator.OfInt) d2Var.spliterator()).forEachRemaining(consumer);
        }
    }

    public static void s(f2 f2Var, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            f2Var.d((LongConsumer) consumer);
        } else {
            if (n8.a) {
                n8.a(f2Var.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((j$.util.z0) f2Var.spliterator()).forEachRemaining(consumer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b2 t(b2 b2Var, long j, long j2) {
        if (j == 0 && j2 == b2Var.count()) {
            return b2Var;
        }
        long j3 = j2 - j;
        j$.util.u0 u0Var = (j$.util.u0) b2Var.spliterator();
        w1 D = D(j3);
        D.n(j3);
        Object[] objArr = 0;
        for (int i = 0; i < j && u0Var.tryAdvance(new a2(objArr == true ? 1 : 0)); i++) {
        }
        if (j2 == b2Var.count()) {
            u0Var.forEachRemaining((DoubleConsumer) D);
        } else {
            for (int i2 = 0; i2 < j3 && u0Var.tryAdvance((DoubleConsumer) D); i2++) {
            }
        }
        D.end();
        return D.build();
    }

    public static d2 u(d2 d2Var, long j, long j2) {
        if (j == 0 && j2 == d2Var.count()) {
            return d2Var;
        }
        long j3 = j2 - j;
        Spliterator.OfInt ofInt = (Spliterator.OfInt) d2Var.spliterator();
        x1 L = L(j3);
        L.n(j3);
        for (int i = 0; i < j && ofInt.tryAdvance((IntConsumer) new c2((byte) 0)); i++) {
        }
        if (j2 == d2Var.count()) {
            ofInt.forEachRemaining((IntConsumer) L);
        } else {
            for (int i2 = 0; i2 < j3 && ofInt.tryAdvance((IntConsumer) L); i2++) {
            }
        }
        L.end();
        return L.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f2 v(f2 f2Var, long j, long j2) {
        if (j == 0 && j2 == f2Var.count()) {
            return f2Var;
        }
        long j3 = j2 - j;
        j$.util.z0 z0Var = (j$.util.z0) f2Var.spliterator();
        y1 M = M(j3);
        M.n(j3);
        Object[] objArr = 0;
        for (int i = 0; i < j && z0Var.tryAdvance(new e2(objArr == true ? 1 : 0)); i++) {
        }
        if (j2 == f2Var.count()) {
            z0Var.forEachRemaining((LongConsumer) M);
        } else {
            for (int i2 = 0; i2 < j3 && z0Var.tryAdvance((LongConsumer) M); i2++) {
            }
        }
        M.end();
        return M.build();
    }

    public static h2 w(h2 h2Var, long j, long j2, IntFunction intFunction) {
        if (j == 0 && j2 == h2Var.count()) {
            return h2Var;
        }
        Spliterator spliterator = h2Var.spliterator();
        long j3 = j2 - j;
        z1 x = x(j3, intFunction);
        x.n(j3);
        for (int i = 0; i < j && spliterator.tryAdvance(new d1((byte) 11)); i++) {
        }
        if (j2 == h2Var.count()) {
            spliterator.forEachRemaining(x);
        } else {
            for (int i2 = 0; i2 < j3 && spliterator.tryAdvance(x); i2++) {
            }
        }
        x.end();
        return x.build();
    }

    public static z1 x(long j, IntFunction intFunction) {
        return (j < 0 || j >= 2147483639) ? new t3() : new b3(j, intFunction);
    }

    public static h2 y(a aVar, Spliterator spliterator, boolean z, IntFunction intFunction) {
        long F = aVar.F(spliterator);
        if (F < 0 || !spliterator.hasCharacteristics(TLObject.FLAG_14)) {
            n0 n0Var = new n0();
            n0Var.a = intFunction;
            h2 h2Var = (h2) new m2(aVar, spliterator, n0Var, new d1((byte) 19), (byte) 3).invoke();
            return z ? F(h2Var, intFunction) : h2Var;
        }
        if (F >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        Object[] objArr = (Object[]) intFunction.apply((int) F);
        new r3(spliterator, aVar, objArr).invoke();
        return new k2(objArr);
    }

    public static b2 z(a aVar, Spliterator spliterator, boolean z) {
        long F = aVar.F(spliterator);
        if (F < 0 || !spliterator.hasCharacteristics(TLObject.FLAG_14)) {
            b2 b2Var = (b2) new m2(aVar, spliterator, new d1((byte) 13), new d1((byte) 14), (byte) 0).invoke();
            return z ? G(b2Var) : b2Var;
        }
        if (F >= 2147483639) {
            j$.time.g.c("Stream size exceeds max array size");
            return null;
        }
        double[] dArr = new double[(int) F];
        new o3(spliterator, aVar, dArr).invoke();
        return new t2(dArr);
    }

    public abstract s4 R();

    @Override // j$.util.stream.l8
    public Object a(a aVar, Spliterator spliterator) {
        s4 R = R();
        aVar.Q(spliterator, R);
        return R.get();
    }

    @Override // j$.util.stream.l8
    public Object b(a aVar, Spliterator spliterator) {
        return ((s4) new z4(this, aVar, spliterator).invoke()).get();
    }

    @Override // j$.util.stream.l8
    public int c() {
        return 0;
    }
}
