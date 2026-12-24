// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jcc {
    public static final icc Companion = new icc();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ jcc(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            wkf.a(i, 1, hcc.a.d());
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
        return (obj instanceof jcc) && this.a == ((jcc) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public jcc(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
