// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v0d extends Exception {
    public v0d(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : yz6.l(j, " @"), th);
    }

    public static v0d a(Exception exc, long j) {
        return exc instanceof v0d ? (v0d) exc : new v0d(exc, j);
    }

    public v0d(String str) {
        super(str.concat(" @UNSET"));
    }

    public v0d(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
