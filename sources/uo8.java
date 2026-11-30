// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uo8 {
    public static final uo8 a;
    public static final uo8 b;
    public static final uo8 c;
    public static final /* synthetic */ uo8[] d;

    static {
        uo8 uo8Var = new uo8("DEFAULT", 0);
        a = uo8Var;
        uo8 uo8Var2 = new uo8("VERY_LOW", 1);
        b = uo8Var2;
        uo8 uo8Var3 = new uo8("HIGHEST", 2);
        c = uo8Var3;
        d = new uo8[]{uo8Var, uo8Var2, uo8Var3};
    }

    public static uo8 valueOf(String str) {
        return (uo8) Enum.valueOf(uo8.class, str);
    }

    public static uo8[] values() {
        return (uo8[]) d.clone();
    }
}
