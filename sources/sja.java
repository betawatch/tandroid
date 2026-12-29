// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sja {
    public static final rja Companion = new rja();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ sja(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            lyh.a(i, 15, qja.a.d());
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
        if (!(obj instanceof sja)) {
            return false;
        }
        sja sjaVar = (sja) obj;
        return vy5.a(this.a, sjaVar.a) && vy5.a(this.b, sjaVar.b) && this.c == sjaVar.c && this.d == sjaVar.d;
    }

    public final int hashCode() {
        int k = (eu2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public sja(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
