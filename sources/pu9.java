// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pu9 {
    public static final pu9 a;
    public static final pu9 b;
    public static final /* synthetic */ pu9[] c;

    static {
        pu9 pu9Var = new pu9("LINE", 0);
        a = pu9Var;
        pu9 pu9Var2 = new pu9("TAB", 1);
        b = pu9Var2;
        c = new pu9[]{pu9Var, pu9Var2};
    }

    public static pu9 valueOf(String str) {
        return (pu9) Enum.valueOf(pu9.class, str);
    }

    public static pu9[] values() {
        return (pu9[]) c.clone();
    }
}
