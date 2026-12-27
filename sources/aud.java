// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aud {
    public static final ztd Companion = new ztd();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ aud(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            q2h.a(i, 1, ytd.a.d());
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
        return (obj instanceof aud) && this.a == ((aud) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public aud(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
