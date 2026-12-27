// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m23 {
    public static final m23 a;
    public static final m23 b;
    public static final /* synthetic */ m23[] c;

    static {
        m23 m23Var = new m23("DEFAULT", 0);
        a = m23Var;
        m23 m23Var2 = new m23("LAZY", 1);
        m23 m23Var3 = new m23("ATOMIC", 2);
        b = m23Var3;
        c = new m23[]{m23Var, m23Var2, m23Var3, new m23("UNDISPATCHED", 3)};
    }

    public static m23 valueOf(String str) {
        return (m23) Enum.valueOf(m23.class, str);
    }

    public static m23[] values() {
        return (m23[]) c.clone();
    }
}
