// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ar5 {
    public static final ar5 a;
    public static final ar5 b;
    public static final /* synthetic */ ar5[] c;

    static {
        ar5 ar5Var = new ar5("BACK", 0);
        a = ar5Var;
        ar5 ar5Var2 = new ar5("MENU", 1);
        b = ar5Var2;
        c = new ar5[]{ar5Var, ar5Var2};
    }

    public static ar5 valueOf(String str) {
        return (ar5) Enum.valueOf(ar5.class, str);
    }

    public static ar5[] values() {
        return (ar5[]) c.clone();
    }
}
