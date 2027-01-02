// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a21 {
    public static final a21 a;
    public static final a21 b;
    public static final a21 c;
    public static final /* synthetic */ a21[] d;

    static {
        a21 a21Var = new a21("SUSPEND", 0);
        a = a21Var;
        a21 a21Var2 = new a21("DROP_OLDEST", 1);
        b = a21Var2;
        a21 a21Var3 = new a21("DROP_LATEST", 2);
        c = a21Var3;
        d = new a21[]{a21Var, a21Var2, a21Var3};
    }

    public static a21 valueOf(String str) {
        return (a21) Enum.valueOf(a21.class, str);
    }

    public static a21[] values() {
        return (a21[]) d.clone();
    }
}
