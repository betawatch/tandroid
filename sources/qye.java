// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qye {
    public static final pye Companion = new pye();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ qye(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            y6i.a(i, 1, oye.a.d());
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
        return (obj instanceof qye) && this.a == ((qye) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public qye(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
