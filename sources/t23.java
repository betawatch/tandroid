// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t23 {
    public static final t23 a;
    public static final t23 b;
    public static final /* synthetic */ t23[] c;

    static {
        t23 t23Var = new t23("DEFAULT", 0);
        a = t23Var;
        t23 t23Var2 = new t23("LAZY", 1);
        t23 t23Var3 = new t23("ATOMIC", 2);
        b = t23Var3;
        c = new t23[]{t23Var, t23Var2, t23Var3, new t23("UNDISPATCHED", 3)};
    }

    public static t23 valueOf(String str) {
        return (t23) Enum.valueOf(t23.class, str);
    }

    public static t23[] values() {
        return (t23[]) c.clone();
    }
}
