// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ae9 {
    public static final ae9 a;
    public static final /* synthetic */ ae9[] b;

    static {
        ae9 ae9Var = new ae9("DEFAULT", 0);
        a = ae9Var;
        b = new ae9[]{ae9Var, new ae9("SIGNED", 1), new ae9("FIXED", 2)};
    }

    public static ae9 valueOf(String str) {
        return (ae9) Enum.valueOf(ae9.class, str);
    }

    public static ae9[] values() {
        return (ae9[]) b.clone();
    }
}
