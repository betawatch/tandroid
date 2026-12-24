// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class l03 {
    public static final l03 a;
    public static final l03 b;
    public static final /* synthetic */ l03[] c;

    static {
        l03 l03Var = new l03("DEFAULT", 0);
        a = l03Var;
        l03 l03Var2 = new l03("LAZY", 1);
        l03 l03Var3 = new l03("ATOMIC", 2);
        b = l03Var3;
        c = new l03[]{l03Var, l03Var2, l03Var3, new l03("UNDISPATCHED", 3)};
    }

    public static l03 valueOf(String str) {
        return (l03) Enum.valueOf(l03.class, str);
    }

    public static l03[] values() {
        return (l03[]) c.clone();
    }
}
