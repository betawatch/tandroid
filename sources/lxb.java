// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lxb {
    public static final kxb Companion = new kxb();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ lxb(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            p2f.a(i, 1, jxb.a.d());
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
        return (obj instanceof lxb) && this.a == ((lxb) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public lxb(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
