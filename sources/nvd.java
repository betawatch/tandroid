// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
