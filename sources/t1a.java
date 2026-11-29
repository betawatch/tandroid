// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t1a {
    public static final t1a c;
    public static final t1a d;
    public static final t1a e;
    public static final t1a f;
    public final long a;
    public final long b;

    static {
        t1a t1aVar = new t1a(0L, 0L);
        c = t1aVar;
        d = new t1a(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new t1a(Long.MAX_VALUE, 0L);
        new t1a(0L, Long.MAX_VALUE);
        f = t1aVar;
    }

    public t1a(long j, long j2) {
        kze.f(j >= 0);
        kze.f(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public final long a(long j, long j2, long j3) {
        long j4 = this.a;
        long j5 = this.b;
        if (j4 == 0 && j5 == 0) {
            return j;
        }
        String str = ifc.a;
        long j6 = j - j4;
        long j7 = (((j4 ^ j) > 0L ? 1 : ((j4 ^ j) == 0L ? 0 : -1)) >= 0) | (((j ^ j6) > 0L ? 1 : ((j ^ j6) == 0L ? 0 : -1)) >= 0) ? j6 : ((j6 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j7 == Long.MIN_VALUE && j6 != Long.MIN_VALUE) || (j7 == Long.MAX_VALUE && j6 != Long.MAX_VALUE)) {
            j7 = Long.MIN_VALUE;
        }
        long a = ifc.a(j, j5);
        boolean z = j7 <= j2 && j2 <= a;
        boolean z2 = j7 <= j3 && j3 <= a;
        if (z) {
            if (!z2 || Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
        } else if (!z2) {
            return j7;
        }
        return j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t1a.class == obj.getClass()) {
            t1a t1aVar = (t1a) obj;
            if (this.a == t1aVar.a && this.b == t1aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
