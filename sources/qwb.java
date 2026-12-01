// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qwb {
    public static final pwb Companion = new pwb();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ qwb(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            q1f.a(i, 1, owb.a.d());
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
        return (obj instanceof qwb) && this.a == ((qwb) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public qwb(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
