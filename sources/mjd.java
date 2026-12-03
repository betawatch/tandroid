// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mjd {
    public static final mjd a;
    public static final /* synthetic */ mjd[] b;

    static {
        mjd mjdVar = new mjd("DEFAULT", 0);
        a = mjdVar;
        b = new mjd[]{mjdVar, new mjd("SIGNED", 1), new mjd("FIXED", 2)};
    }

    public static mjd[] values() {
        return (mjd[]) b.clone();
    }
}
