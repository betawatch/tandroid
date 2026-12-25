// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ora {
    public static final nra Companion = new nra();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ ora(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            pjf.a(i, 15, mra.a.d());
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
        if (!(obj instanceof ora)) {
            return false;
        }
        ora oraVar = (ora) obj;
        return n46.a(this.a, oraVar.a) && n46.a(this.b, oraVar.b) && this.c == oraVar.c && this.d == oraVar.d;
    }

    public final int hashCode() {
        int k = (yw2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public ora(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
