// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lvb {
    public static final kvb Companion = new kvb();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ lvb(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            n0f.a(i, 1, jvb.a.d());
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
        return (obj instanceof lvb) && this.a == ((lvb) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public lvb(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
