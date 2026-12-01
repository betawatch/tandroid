// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e19 {
    public static final e19 a;
    public static final /* synthetic */ e19[] b;

    static {
        e19 e19Var = new e19("DEFAULT", 0);
        a = e19Var;
        b = new e19[]{e19Var, new e19("SIGNED", 1), new e19("FIXED", 2)};
    }

    public static e19 valueOf(String str) {
        return (e19) Enum.valueOf(e19.class, str);
    }

    public static e19[] values() {
        return (e19[]) b.clone();
    }
}
