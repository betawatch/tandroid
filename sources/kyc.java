// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kyc extends Exception {
    public kyc(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : ny6.l(j, " @"), th);
    }

    public static kyc a(Exception exc, long j) {
        return exc instanceof kyc ? (kyc) exc : new kyc(exc, j);
    }

    public kyc(String str) {
        super(str.concat(" @UNSET"));
    }

    public kyc(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
