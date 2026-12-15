// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tk2 {
    public static final tk2 a;
    public static final /* synthetic */ tk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    tk2 EF0;

    static {
        tk2 tk2Var = new tk2("NONE", 0);
        tk2 tk2Var2 = new tk2("ALL_JSON_OBJECTS", 1);
        tk2 tk2Var3 = new tk2("POLYMORPHIC", 2);
        a = tk2Var3;
        b = new tk2[]{tk2Var, tk2Var2, tk2Var3};
    }

    public static tk2 valueOf(String str) {
        return (tk2) Enum.valueOf(tk2.class, str);
    }

    public static tk2[] values() {
        return (tk2[]) b.clone();
    }
}
