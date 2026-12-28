// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class laf extends Exception {
    public laf(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : ss6.n(j, " @"), th);
    }

    public static laf a(Exception exc, long j) {
        return exc instanceof laf ? (laf) exc : new laf(exc, j);
    }

    public laf(String str) {
        super(str.concat(" @UNSET"));
    }

    public laf(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
