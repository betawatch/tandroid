// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i29 {
    public static final i29 a;
    public static final i29 b;
    public static final i29 c;
    public static final /* synthetic */ i29[] d;

    static {
        i29 i29Var = new i29("DEFAULT", 0);
        a = i29Var;
        i29 i29Var2 = new i29("VERY_LOW", 1);
        b = i29Var2;
        i29 i29Var3 = new i29("HIGHEST", 2);
        c = i29Var3;
        d = new i29[]{i29Var, i29Var2, i29Var3};
    }

    public static i29 valueOf(String str) {
        return (i29) Enum.valueOf(i29.class, str);
    }

    public static i29[] values() {
        return (i29[]) d.clone();
    }
}
