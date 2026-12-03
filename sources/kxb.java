// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kxb {
    public static final jxb Companion = new jxb();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ kxb(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            o2f.a(i, 1, ixb.a.d());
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
        return (obj instanceof kxb) && this.a == ((kxb) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public kxb(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
