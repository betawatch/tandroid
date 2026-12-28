// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pme {
    public static final ome Companion = new ome();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ pme(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            xuh.a(i, 1, nme.a.d());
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
        return (obj instanceof pme) && this.a == ((pme) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public pme(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
