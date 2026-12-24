// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class m4c {
    public static final l4c Companion = new l4c();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ m4c(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            qaf.a(i, 1, k4c.a.d());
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
        return (obj instanceof m4c) && this.a == ((m4c) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public m4c(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
