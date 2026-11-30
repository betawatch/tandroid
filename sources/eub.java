// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eub {
    public static final dub Companion = new dub();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ eub(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            tye.a(i, 1, cub.a.d());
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
        return (obj instanceof eub) && this.a == ((eub) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public eub(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
