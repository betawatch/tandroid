// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bzb {
    public static final azb Companion = new azb();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ bzb(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            l4f.a(i, 1, zyb.a.d());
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
        return (obj instanceof bzb) && this.a == ((bzb) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public bzb(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
