// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
