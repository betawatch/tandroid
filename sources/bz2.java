// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bz2 {
    public static final bz2 a;
    public static final bz2 b;
    public static final /* synthetic */ bz2[] c;

    static {
        bz2 bz2Var = new bz2("DEFAULT", 0);
        a = bz2Var;
        bz2 bz2Var2 = new bz2("LAZY", 1);
        bz2 bz2Var3 = new bz2("ATOMIC", 2);
        b = bz2Var3;
        c = new bz2[]{bz2Var, bz2Var2, bz2Var3, new bz2("UNDISPATCHED", 3)};
    }

    public static bz2 valueOf(String str) {
        return (bz2) Enum.valueOf(bz2.class, str);
    }

    public static bz2[] values() {
        return (bz2[]) c.clone();
    }
}
