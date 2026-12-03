// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nvd {
    public static final nvd a;
    public static final /* synthetic */ nvd[] b;

    static {
        nvd nvdVar = new nvd("DEFAULT", 0);
        a = nvdVar;
        b = new nvd[]{nvdVar, new nvd("SIGNED", 1), new nvd("FIXED", 2)};
    }

    public static nvd[] values() {
        return (nvd[]) b.clone();
    }
}
