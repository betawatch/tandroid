// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hac {
    public static final gac Companion = new gac();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ hac(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            jif.a(i, 1, fac.a.d());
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
        return (obj instanceof hac) && this.a == ((hac) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public hac(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
