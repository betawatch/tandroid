// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dwf {
    public static final dwf a;
    public static final /* synthetic */ dwf[] b;

    static {
        dwf dwfVar = new dwf("DEFAULT", 0);
        a = dwfVar;
        b = new dwf[]{dwfVar, new dwf("SIGNED", 1), new dwf("FIXED", 2)};
    }

    public static dwf[] values() {
        return (dwf[]) b.clone();
    }
}
