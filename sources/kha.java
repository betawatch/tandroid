// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kha {
    public static final jha Companion = new jha();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ kha(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            b5f.a(i, 15, iha.a.d());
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
        if (!(obj instanceof kha)) {
            return false;
        }
        kha khaVar = (kha) obj;
        return fx5.a(this.a, khaVar.a) && fx5.a(this.b, khaVar.b) && this.c == khaVar.c && this.d == khaVar.d;
    }

    public final int hashCode() {
        int i = (ku2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public kha(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
