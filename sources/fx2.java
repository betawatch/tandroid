// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fx2 {
    public static final fx2 a;
    public static final fx2 b;
    public static final /* synthetic */ fx2[] c;

    static {
        fx2 fx2Var = new fx2("DEFAULT", 0);
        a = fx2Var;
        fx2 fx2Var2 = new fx2("LAZY", 1);
        fx2 fx2Var3 = new fx2("ATOMIC", 2);
        b = fx2Var3;
        c = new fx2[]{fx2Var, fx2Var2, fx2Var3, new fx2("UNDISPATCHED", 3)};
    }

    public static fx2 valueOf(String str) {
        return (fx2) Enum.valueOf(fx2.class, str);
    }

    public static fx2[] values() {
        return (fx2[]) c.clone();
    }
}
