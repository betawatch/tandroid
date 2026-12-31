// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kmf extends Exception {
    public kmf(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : zo6.n(j, " @"), th);
    }

    public static kmf a(Exception exc, long j) {
        return exc instanceof kmf ? (kmf) exc : new kmf(exc, j);
    }

    public kmf(String str) {
        super(str.concat(" @UNSET"));
    }

    public kmf(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
