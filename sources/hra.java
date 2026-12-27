// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hra {
    public static final gra Companion = new gra();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ hra(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            q2h.a(i, 15, fra.a.d());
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
        if (!(obj instanceof hra)) {
            return false;
        }
        hra hraVar = (hra) obj;
        return g46.a(this.a, hraVar.a) && g46.a(this.b, hraVar.b) && this.c == hraVar.c && this.d == hraVar.d;
    }

    public final int hashCode() {
        int k = (rw2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public hra(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
