// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nvd {
    public static final mvd Companion = new mvd();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ nvd(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            e4h.a(i, 1, lvd.a.d());
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.c = j / 1000;
        } else {
            this.c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nvd) && this.a == ((nvd) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public nvd(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
