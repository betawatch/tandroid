// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n23 {
    public static final n23 a;
    public static final n23 b;
    public static final /* synthetic */ n23[] c;

    static {
        n23 n23Var = new n23("DEFAULT", 0);
        a = n23Var;
        n23 n23Var2 = new n23("LAZY", 1);
        n23 n23Var3 = new n23("ATOMIC", 2);
        b = n23Var3;
        c = new n23[]{n23Var, n23Var2, n23Var3, new n23("UNDISPATCHED", 3)};
    }

    public static n23 valueOf(String str) {
        return (n23) Enum.valueOf(n23.class, str);
    }

    public static n23[] values() {
        return (n23[]) c.clone();
    }
}
