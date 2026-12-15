// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class m40 {
    public static final m40 a;
    public static final m40 b;
    public static final /* synthetic */ m40[] c;

    static {
        m40 m40Var = new m40("DISABLED", 0);
        a = m40Var;
        m40 m40Var2 = new m40("RNNOISE", 1);
        b = m40Var2;
        c = new m40[]{m40Var, m40Var2};
    }

    public static m40 valueOf(String str) {
        return (m40) Enum.valueOf(m40.class, str);
    }

    public static m40[] values() {
        return (m40[]) c.clone();
    }
}
