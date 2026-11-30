// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fca {
    public static final eca Companion = new eca();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ fca(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            tye.a(i, 15, dca.a.d());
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
        if (!(obj instanceof fca)) {
            return false;
        }
        fca fcaVar = (fca) obj;
        return us5.a(this.a, fcaVar.a) && us5.a(this.b, fcaVar.b) && this.c == fcaVar.c && this.d == fcaVar.d;
    }

    public final int hashCode() {
        int j = (ks2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public fca(long j, String str, String str2, int i) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
