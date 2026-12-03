// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
