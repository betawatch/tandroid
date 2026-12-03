// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
