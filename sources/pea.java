// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pea {
    public static final oea Companion = new oea();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ pea(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            q1f.a(i, 15, nea.a.d());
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
        if (!(obj instanceof pea)) {
            return false;
        }
        pea peaVar = (pea) obj;
        return vu5.a(this.a, peaVar.a) && vu5.a(this.b, peaVar.b) && this.c == peaVar.c && this.d == peaVar.d;
    }

    public final int hashCode() {
        int j = (et2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public pea(long j, String str, String str2, int i) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
