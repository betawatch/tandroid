// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cz5 {
    public static final cz5 a;
    public static final cz5 b;
    public static final cz5 c;
    public static final cz5 d;
    public static final /* synthetic */ cz5[] e;

    static {
        cz5 cz5Var = new cz5("STATE_FULLY_HIDDEN", 0);
        a = cz5Var;
        cz5 cz5Var2 = new cz5("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = cz5Var2;
        cz5 cz5Var3 = new cz5("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = cz5Var3;
        cz5 cz5Var4 = new cz5("STATE_FULLY_VISIBLE", 3);
        d = cz5Var4;
        e = new cz5[]{cz5Var, cz5Var2, cz5Var3, cz5Var4};
    }

    public static cz5 valueOf(String str) {
        return (cz5) Enum.valueOf(cz5.class, str);
    }

    public static cz5[] values() {
        return (cz5[]) e.clone();
    }
}
