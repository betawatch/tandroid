// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cm5 {
    public static final cm5 a;
    public static final cm5 b;
    public static final /* synthetic */ cm5[] c;

    static {
        cm5 cm5Var = new cm5("BACK", 0);
        a = cm5Var;
        cm5 cm5Var2 = new cm5("MENU", 1);
        b = cm5Var2;
        c = new cm5[]{cm5Var, cm5Var2};
    }

    public static cm5 valueOf(String str) {
        return (cm5) Enum.valueOf(cm5.class, str);
    }

    public static cm5[] values() {
        return (cm5[]) c.clone();
    }
}
