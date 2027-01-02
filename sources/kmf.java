// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kmf extends Exception {
    public kmf(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : tm6.o(j, " @"), th);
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
