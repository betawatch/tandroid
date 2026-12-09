// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c0c {
    public static final b0c Companion = new b0c();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ c0c(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            k5f.a(i, 1, a0c.a.d());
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
        return (obj instanceof c0c) && this.a == ((c0c) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public c0c(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
