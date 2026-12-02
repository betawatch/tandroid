// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class swb {
    public static final rwb Companion = new rwb();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ swb(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            r1f.a(i, 1, qwb.a.d());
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
        return (obj instanceof swb) && this.a == ((swb) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public swb(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
