// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qea {
    public static final pea Companion = new pea();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ qea(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            r1f.a(i, 15, oea.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qea)) {
            return false;
        }
        qea qeaVar = (qea) obj;
        return uu5.a(this.a, qeaVar.a) && uu5.a(this.b, qeaVar.b) && this.c == qeaVar.c && this.d == qeaVar.d;
    }

    public final int hashCode() {
        int j = (et2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public qea(long j, String str, String str2, int i) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
