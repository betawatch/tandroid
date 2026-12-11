// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ju8 {
    public static final ju8 a;
    public static final ju8 b;
    public static final ju8 c;
    public static final /* synthetic */ ju8[] d;

    static {
        ju8 ju8Var = new ju8("DEFAULT", 0);
        a = ju8Var;
        ju8 ju8Var2 = new ju8("VERY_LOW", 1);
        b = ju8Var2;
        ju8 ju8Var3 = new ju8("HIGHEST", 2);
        c = ju8Var3;
        d = new ju8[]{ju8Var, ju8Var2, ju8Var3};
    }

    public static ju8 valueOf(String str) {
        return (ju8) Enum.valueOf(ju8.class, str);
    }

    public static ju8[] values() {
        return (ju8[]) d.clone();
    }
}
