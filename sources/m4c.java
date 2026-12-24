// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class m4c {
    public static final l4c Companion = new l4c();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ m4c(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            paf.a(i, 1, k4c.a.d());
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
