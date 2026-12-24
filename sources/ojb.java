// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ojb implements kp3 {
    public final long E;
    public int F;
    public boolean G;
    public long H;
    public final mjb a;
    public float[] b;
    public int c;
    public final long d;
    public final long e;
    public final long f;
    public final long h;
    public final Long n;
    public final long[] r;
    public final long[] s;
    public final AtomicBoolean w;
    public long x;
    public final float[] y;

    public ojb(mjb mjbVar, float[] fArr, long j, long j2, long j3, Long l, long j4, long[] jArr, long[] jArr2, AtomicBoolean atomicBoolean) {
        this.H = Long.MAX_VALUE;
        this.a = mjbVar;
        this.b = fArr;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.n = l;
        this.h = j4;
        this.r = jArr;
        this.s = jArr2;
        this.w = atomicBoolean;
        this.E = j3 - 2000;
        this.y = l == null ? new float[64000] : null;
        if (l != null) {
            this.G = true;
            this.H = Math.max(0L, ((l.longValue() + 1500) - j) << 4);
        }
    }

    public final void a(boolean z) {
        int i;
        if (this.G) {
            return;
        }
        this.G = true;
        long j = this.x / 16;
        long j2 = this.d;
        long j3 = j + j2;
        long[] jArr = this.s;
        if (z && j3 < this.h - 1000) {
            jArr[0] = j3;
        }
        long j4 = jArr[0];
        long j5 = this.f;
        if (j4 > 2000 + j5) {
            Long l = this.n;
            if (l != null) {
                j4 = l.longValue();
            } else {
                j4 = (this.y == null || (i = this.F) <= 0) ? j5 : (wjb.p(0, i, r13) / 16) + this.E;
            }
        }
        long max = Math.max(this.e, Math.min(j3, j4));
        this.r[0] = max;
        this.H = Math.max(0L, ((max + 1500) - j2) << 4);
    }

    public final void b(int i, int i2, float[] fArr) {
        float[] fArr2 = this.y;
        if (fArr2 == null || this.G) {
            return;
        }
        long j = this.x;
        long j2 = (this.E - this.d) << 4;
        long length = fArr2.length + j2;
        long max = Math.max(j, j2);
        long j3 = i2 + j;
        long min = Math.min(j3, length);
        if (min > max) {
            int i3 = i + ((int) (max - j));
            int i4 = (int) (max - j2);
            int i5 = (int) (min - max);
            System.arraycopy(fArr, i3, fArr2, i4, i5);
            this.F = Math.max(this.F, i4 + i5);
        }
        if (j3 >= length) {
            a(false);
        }
    }

    @Override // kp3
    public final int c(int i, int i2, float[] fArr) {
        int i3;
        if (!this.w.get()) {
            long j = this.x;
            long j2 = this.H;
            if (j < j2) {
                int min = (int) Math.min(i2, j2 - j);
                float[] fArr2 = this.b;
                if (fArr2 != null && (i3 = this.c) < fArr2.length) {
                    int min2 = Math.min(min, fArr2.length - i3);
                    System.arraycopy(this.b, this.c, fArr, i, min2);
                    int i4 = this.c + min2;
                    this.c = i4;
                    if (i4 >= this.b.length) {
                        this.b = null;
                    }
                    b(i, min2, fArr);
                    this.x += min2;
                    return min2;
                }
                int c = this.a.c(i, min, fArr);
                if (c <= 0) {
                    a(true);
                    return 0;
                }
                b(i, c, fArr);
                long j3 = this.x + c;
                this.x = j3;
                long j4 = this.H;
                if (j3 <= j4) {
                    return c;
                }
                this.x = j4;
                return Math.max(0, c - ((int) (j3 - j4)));
            }
        }
        return 0;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
