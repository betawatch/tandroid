// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jhd {
    public static final jhd a;
    public static final /* synthetic */ jhd[] b;

    static {
        jhd jhdVar = new jhd("DEFAULT", 0);
        a = jhdVar;
        b = new jhd[]{jhdVar, new jhd("SIGNED", 1), new jhd("FIXED", 2)};
    }

    public static jhd[] values() {
        return (jhd[]) b.clone();
    }
}
