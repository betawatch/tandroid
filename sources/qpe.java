// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qpe {
    public static final ppe Companion = new ppe();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ qpe(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            lyh.a(i, 1, ope.a.d());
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
        return (obj instanceof qpe) && this.a == ((qpe) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public qpe(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
