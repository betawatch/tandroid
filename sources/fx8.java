// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fx8 {
    public static final fx8 a;
    public static final fx8 b;
    public static final fx8 c;
    public static final /* synthetic */ fx8[] d;

    static {
        fx8 fx8Var = new fx8("DEFAULT", 0);
        a = fx8Var;
        fx8 fx8Var2 = new fx8("VERY_LOW", 1);
        b = fx8Var2;
        fx8 fx8Var3 = new fx8("HIGHEST", 2);
        c = fx8Var3;
        d = new fx8[]{fx8Var, fx8Var2, fx8Var3};
    }

    public static fx8 valueOf(String str) {
        return (fx8) Enum.valueOf(fx8.class, str);
    }

    public static fx8[] values() {
        return (fx8[]) d.clone();
    }
}
