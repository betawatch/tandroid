// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
