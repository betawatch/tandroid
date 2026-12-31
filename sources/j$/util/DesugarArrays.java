package j$.util;

import j$.util.Spliterator;
import j$.util.stream.IntStream;
import j$.util.stream.LongStream;
import j$.util.stream.Stream;
import j$.util.stream.e7;
import j$.util.stream.j8;

/* loaded from: classes4.dex */
public final /* synthetic */ class DesugarArrays {
    public static i1 a(Object[] objArr, int i, int i2) {
        Spliterators.a(((Object[]) Objects.requireNonNull(objArr)).length, i, i2);
        return new i1(objArr, i, i2, 1040);
    }

    public static q1 b(long[] jArr, int i, int i2) {
        Spliterators.a(((long[]) Objects.requireNonNull(jArr)).length, i, i2);
        return new q1(jArr, i, i2, 1040);
    }

    public static IntStream stream(int[] iArr) {
        Spliterator.OfInt spliterator = Spliterators.spliterator(iArr, 0, iArr.length, 1040);
        return new j$.util.stream.z0(spliterator, e7.l(spliterator), false);
    }

    public static <T> Stream<T> stream(T[] tArr) {
        return j8.a(a(tArr, 0, tArr.length), false);
    }

    public static LongStream stream(long[] jArr) {
        q1 b = b(jArr, 0, jArr.length);
        return new j$.util.stream.i1(b, e7.l(b), false);
    }
}
