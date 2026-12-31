// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kda {
    public static final jda Companion = new jda();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ kda(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            u6i.a(i, 15, ida.a.d());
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
        if (!(obj instanceof kda)) {
            return false;
        }
        kda kdaVar = (kda) obj;
        return lv5.a(this.a, kdaVar.a) && lv5.a(this.b, kdaVar.b) && this.c == kdaVar.c && this.d == kdaVar.d;
    }

    public final int hashCode() {
        int k = (os2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public kda(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
