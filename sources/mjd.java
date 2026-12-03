// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
