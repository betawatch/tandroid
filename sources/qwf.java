// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class qwf {
    public static bqf a;

    public static int a(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static long b(long j, long j2, long j3) {
        long j4 = (j ^ j2) * j3;
        long j5 = (j2 ^ (j4 ^ (j4 >>> 47))) * j3;
        return (j5 ^ (j5 >>> 47)) * j3;
    }

    public static long c(byte[] bArr) {
        byte[] bArr2 = bArr;
        int length = bArr2.length;
        if (length < 0 || length > bArr2.length) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("Out of bound index with offput: 0 and length: ");
            sb.append(length);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        char c = '/';
        char c2 = 0;
        if (length <= 32) {
            if (length > 16) {
                long j = (length << 1) - 7286425919675154353L;
                long f = f(0, bArr2) * (-5435081209227447693L);
                long f2 = f(8, bArr2);
                long f3 = f(length - 8, bArr2) * j;
                return b(Long.rotateRight(f3, 30) + Long.rotateRight(f + f2, 43) + (f(length - 16, bArr2) * (-7286425919675154353L)), Long.rotateRight(f2 - 7286425919675154353L, 18) + f + f3, j);
            }
            if (length >= 8) {
                long j2 = (length << 1) - 7286425919675154353L;
                long f4 = f(0, bArr2) - 7286425919675154353L;
                long f5 = f(length - 8, bArr2);
                return b((Long.rotateRight(f5, 37) * j2) + f4, (Long.rotateRight(f4, 25) + f5) * j2, j2);
            }
            if (length >= 4) {
                return b(length + ((a(0, bArr2) & 4294967295L) << 3), a(length - 4, bArr2) & 4294967295L, (length << 1) - 7286425919675154353L);
            }
            if (length <= 0) {
                return -7286425919675154353L;
            }
            long j3 = (((bArr2[0] & 255) + ((bArr2[length >> 1] & 255) << 8)) * (-7286425919675154353L)) ^ ((length + ((bArr2[length - 1] & 255) << 2)) * (-4348849565147123417L));
            return (j3 ^ (j3 >>> 47)) * (-7286425919675154353L);
        }
        char c3 = '@';
        if (length <= 64) {
            long j4 = (length << 1) - 7286425919675154353L;
            long f6 = f(0, bArr2) * (-7286425919675154353L);
            long f7 = f(8, bArr2);
            long f8 = f(length - 8, bArr2) * j4;
            long rotateRight = Long.rotateRight(f8, 30) + Long.rotateRight(f6 + f7, 43) + (f(length - 16, bArr2) * (-7286425919675154353L));
            long b = b(rotateRight, Long.rotateRight(f7 - 7286425919675154353L, 18) + f6 + f8, j4);
            long f9 = f(16, bArr2) * j4;
            long f10 = f(24, bArr2);
            long f11 = (f(length - 32, bArr2) + rotateRight) * j4;
            return b(Long.rotateRight(f11, 30) + Long.rotateRight(f9 + f10, 43) + ((f(length - 24, bArr2) + b) * j4), Long.rotateRight(f10 + f6, 18) + f9 + f11, j4);
        }
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long f12 = f(0, bArr2) + 95310865018149119L;
        int i = length - 1;
        int i2 = (i / 64) << 6;
        int i3 = i & 63;
        int i4 = i2 + i3;
        int i5 = i4 - 63;
        long j5 = 2480279821605975764L;
        long j6 = 1390051526045402406L;
        int i6 = i3;
        int i7 = 0;
        while (true) {
            char c4 = c2;
            long rotateRight2 = Long.rotateRight(f(i7 + 8, bArr2) + f12 + j5 + jArr[c2], 37) * (-5435081209227447693L);
            long rotateRight3 = Long.rotateRight(f(i7 + 48, bArr2) + j5 + jArr[1], 42) * (-5435081209227447693L);
            long j7 = rotateRight2 ^ jArr2[1];
            char c5 = c3;
            long f13 = f(i7 + 40, bArr2) + jArr[c4] + rotateRight3;
            long rotateRight4 = Long.rotateRight(j6 + jArr2[c4], 33) * (-5435081209227447693L);
            char c6 = c;
            int i8 = i6;
            e(bArr2, i7, jArr[1] * (-5435081209227447693L), j7 + jArr2[c4], jArr);
            int i9 = i7;
            long[] jArr3 = jArr;
            e(bArr2, i9 + 32, rotateRight4 + jArr2[1], f(i9 + 16, bArr2) + f13, jArr2);
            i7 = i9 + 64;
            if (i7 == i2) {
                long j8 = ((j7 & 255) << 1) - 5435081209227447693L;
                long j9 = jArr2[c4] + i8;
                jArr2[c4] = j9;
                long j10 = jArr3[c4] + j9;
                jArr3[c4] = j10;
                jArr2[c4] = jArr2[c4] + j10;
                long rotateRight5 = Long.rotateRight(f(i4 - 55, bArr2) + rotateRight4 + f13 + jArr3[c4], 37) * j8;
                long rotateRight6 = Long.rotateRight(f(i4 - 15, bArr2) + f13 + jArr3[1], 42) * j8;
                long j11 = rotateRight5 ^ (jArr2[1] * 9);
                long f14 = f(i4 - 23, bArr2) + (jArr3[c4] * 9) + rotateRight6;
                long rotateRight7 = Long.rotateRight(j7 + jArr2[c4], 33) * j8;
                e(bArr2, i5, jArr3[1] * j8, jArr2[c4] + j11, jArr3);
                e(bArr2, i4 - 31, jArr2[1] + rotateRight7, f(i4 - 47, bArr2) + f14, jArr2);
                return b(((f14 ^ (f14 >>> c6)) * (-4348849565147123417L)) + b(jArr3[c4], jArr2[c4], j8) + j11, b(jArr3[1], jArr2[1], j8) + rotateRight7, j8);
            }
            bArr2 = bArr;
            f12 = rotateRight4;
            jArr = jArr3;
            c2 = c4;
            j6 = j7;
            c3 = c5;
            j5 = f13;
            i6 = i8;
            c = c6;
        }
    }

    public static synchronized evf d(luf lufVar) {
        evf evfVar;
        synchronized (qwf.class) {
            bqf bqfVar = a;
            if (bqfVar == null) {
                bqfVar = new bqf((byte) 2);
                a = bqfVar;
            }
            evfVar = (evf) bqfVar.c(lufVar);
        }
        return evfVar;
    }

    public static void e(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long f = f(i, bArr);
        long f2 = f(i + 8, bArr);
        long f3 = f(i + 16, bArr);
        long f4 = f(i + 24, bArr);
        long j3 = j + f;
        long j4 = f2 + j3 + f3;
        long rotateRight = Long.rotateRight(j4, 44) + Long.rotateRight(j2 + j3 + f4, 21);
        jArr[0] = j4 + f4;
        jArr[1] = rotateRight + j3;
    }

    public static long f(int i, byte[] bArr) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i, 8);
        wrap.order(ByteOrder.LITTLE_ENDIAN);
        return wrap.getLong();
    }

    public static synchronized evf g() {
        evf d;
        synchronized (qwf.class) {
            d = d(new luf());
        }
        return d;
    }
}
