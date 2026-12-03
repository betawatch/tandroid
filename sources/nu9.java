// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class nu9 {
    public static final nu9 a;
    public static final nu9 b;
    public static final nu9 c;
    public static final /* synthetic */ nu9[] d;

    static {
        nu9 nu9Var = new nu9("HIGH", 0);
        a = nu9Var;
        nu9 nu9Var2 = new nu9("MEDIUM", 1);
        b = nu9Var2;
        nu9 nu9Var3 = new nu9("LOW", 2);
        c = nu9Var3;
        d = new nu9[]{nu9Var, nu9Var2, nu9Var3};
    }

    public static nu9 valueOf(String str) {
        return (nu9) Enum.valueOf(nu9.class, str);
    }

    public static nu9[] values() {
        return (nu9[]) d.clone();
    }
}
