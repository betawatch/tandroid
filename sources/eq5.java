// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eq5 {
    public static final eq5 a;
    public static final eq5 b;
    public static final /* synthetic */ eq5[] c;

    static {
        eq5 eq5Var = new eq5("BACK", 0);
        a = eq5Var;
        eq5 eq5Var2 = new eq5("MENU", 1);
        b = eq5Var2;
        c = new eq5[]{eq5Var, eq5Var2};
    }

    public static eq5 valueOf(String str) {
        return (eq5) Enum.valueOf(eq5.class, str);
    }

    public static eq5[] values() {
        return (eq5[]) c.clone();
    }
}
