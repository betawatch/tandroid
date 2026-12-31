// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mye {
    public static final lye Companion = new lye();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ mye(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            u6i.a(i, 1, kye.a.d());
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
        return (obj instanceof mye) && this.a == ((mye) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public mye(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
