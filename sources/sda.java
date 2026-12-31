// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sda {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final f73 e;
    public final String f;
    public final String g;

    public sda(String str, String str2, int i, long j, f73 f73Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = f73Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sda)) {
            return false;
        }
        sda sdaVar = (sda) obj;
        return lv5.a(this.a, sdaVar.a) && lv5.a(this.b, sdaVar.b) && this.c == sdaVar.c && this.d == sdaVar.d && this.e.equals(sdaVar.e) && this.f.equals(sdaVar.f) && lv5.a(this.g, sdaVar.g);
    }

    public final int hashCode() {
        int k = (os2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return this.g.hashCode() + os2.k((this.e.hashCode() + ((k + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
