// default package

import android.util.LruCache;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class r98 {
    public final qw6 a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final q98 f;
    public final LruCache g = new LruCache(16);

    public r98(qw6 qw6Var) {
        this.a = qw6Var;
        byte[] g = qw6Var.g((int) Math.min(127L, qw6Var.c), 0L);
        if (g.length < 127 || g[0] != 80 || g[1] != 77 || g[2] != 84 || g[7] != 3) {
            nn6.o("not a PMTiles v3 archive");
            throw null;
        }
        long f = f(8, g);
        long f2 = f(16, g);
        this.b = f(40, g);
        this.c = f(56, g);
        this.d = g[97] & 255;
        this.e = g[98] & 255;
        byte b = g[99];
        byte b2 = g[100];
        byte b3 = g[101];
        c(v18.m1, g);
        c(v18.q1, g);
        c(v18.u1, g);
        c(v18.y1, g);
        this.f = d((int) f2, f);
    }

    public static byte[] b(byte[] bArr) {
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr), TLObject.FLAG_13);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length << 2);
            byte[] bArr2 = new byte[TLObject.FLAG_14];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPInputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
        } catch (Throwable th) {
            try {
                gZIPInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void c(int i, byte[] bArr) {
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 3];
    }

    public static long e(int i, int i2, int i3) {
        long j = 0;
        for (int i4 = 0; i4 < i; i4++) {
            j += 1 << (i4 << 1);
        }
        long j2 = i2;
        long j3 = i3;
        long j4 = 0;
        for (long j5 = (1 << i) / 2; j5 > 0; j5 /= 2) {
            long j6 = (j2 & j5) > 0 ? 1L : 0L;
            long j7 = (j3 & j5) > 0 ? 1L : 0L;
            j4 = (j5 * j5 * ((3 * j6) ^ j7)) + j4;
            if (j7 == 0) {
                if (j6 == 1) {
                    long j8 = j5 - 1;
                    j2 = j8 - j2;
                    j3 = j8 - j3;
                }
                long j9 = j3;
                j3 = j2;
                j2 = j9;
            }
        }
        return j + j4;
    }

    public static long f(int i, byte[] bArr) {
        long j = 0;
        for (int i2 = 7; i2 >= 0; i2--) {
            j = (j << 8) | (bArr[i + i2] & 255);
        }
        return j;
    }

    public static long g(byte[] bArr, int[] iArr) {
        long j = 0;
        int i = 0;
        do {
            int i2 = iArr[0];
            if (i2 >= bArr.length) {
                nn6.o("truncated varint");
                return 0L;
            }
            iArr[0] = i2 + 1;
            j |= (r6 & Byte.MAX_VALUE) << i;
            if ((bArr[i2] & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i <= 63);
        nn6.o("bad varint");
        return 0L;
    }

    public final byte[] a(int i, int i2, int i3) {
        q98 q98Var;
        long e = e(i, i2, i3);
        q98 q98Var2 = this.f;
        for (int i4 = 0; i4 < 4; i4++) {
            int length = q98Var2.a.length - 1;
            int i5 = -1;
            int i6 = 0;
            while (i6 <= length) {
                int i7 = (i6 + length) >>> 1;
                if (q98Var2.a[i7] <= e) {
                    i6 = i7 + 1;
                    i5 = i7;
                } else {
                    length = i7 - 1;
                }
            }
            if (i5 < 0) {
                return null;
            }
            int i8 = q98Var2.b[i5];
            if (i8 != 0) {
                if (e >= q98Var2.a[i5] + i8) {
                    return null;
                }
                byte[] g = this.a.g(q98Var2.c[i5], this.c + q98Var2.d[i5]);
                return this.e == 2 ? b(g) : g;
            }
            long j = this.b + q98Var2.d[i5];
            synchronized (this.g) {
                q98Var = (q98) this.g.get(Long.valueOf(j));
            }
            if (q98Var == null) {
                q98Var2 = d(q98Var2.c[i5], j);
                synchronized (this.g) {
                    this.g.put(Long.valueOf(j), q98Var2);
                }
            } else {
                q98Var2 = q98Var;
            }
        }
        return null;
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException
        */
    public final q98 d(int r11, long r12) {
        /*
            r10 = this;
            qw6 r0 = r10.a
            byte[] r11 = r0.g(r11, r12)
            int r10 = r10.d
            r12 = 2
            if (r10 != r12) goto Lf
            byte[] r11 = b(r11)
        Lf:
            r10 = 0
            int[] r12 = new int[]{r10}
            long r0 = g(r11, r12)
            int r13 = (int) r0
            q98 r0 = new q98
            r0.<init>(r13)
            r1 = 0
            r3 = r10
            r4 = r1
        L22:
            if (r3 >= r13) goto L30
            long r6 = g(r11, r12)
            long r4 = r4 + r6
            long[] r6 = r0.a
            r6[r3] = r4
            int r3 = r3 + 1
            goto L22
        L30:
            r3 = r10
        L31:
            if (r3 >= r13) goto L3f
            long r4 = g(r11, r12)
            int r4 = (int) r4
            int[] r5 = r0.b
            r5[r3] = r4
            int r3 = r3 + 1
            goto L31
        L3f:
            r3 = r10
        L40:
            int[] r4 = r0.c
            if (r3 >= r13) goto L4e
            long r5 = g(r11, r12)
            int r5 = (int) r5
            r4[r3] = r5
            int r3 = r3 + 1
            goto L40
        L4e:
            if (r10 >= r13) goto L6d
            long r5 = g(r11, r12)
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            long[] r7 = r0.d
            if (r3 != 0) goto L65
            if (r10 <= 0) goto L65
            int r3 = r10 + (-1)
            r5 = r7[r3]
            r3 = r4[r3]
            long r8 = (long) r3
            long r5 = r5 + r8
            goto L68
        L65:
            r8 = 1
            long r5 = r5 - r8
        L68:
            r7[r10] = r5
            int r10 = r10 + 1
            goto L4e
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r98.d(int, long):q98");
    }
}
