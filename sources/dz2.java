// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dz2 {
    public static final dz2 a;
    public static final dz2 b;
    public static final /* synthetic */ dz2[] c;

    static {
        dz2 dz2Var = new dz2("DEFAULT", 0);
        a = dz2Var;
        dz2 dz2Var2 = new dz2("LAZY", 1);
        dz2 dz2Var3 = new dz2("ATOMIC", 2);
        b = dz2Var3;
        c = new dz2[]{dz2Var, dz2Var2, dz2Var3, new dz2("UNDISPATCHED", 3)};
    }

    public static dz2 valueOf(String str) {
        return (dz2) Enum.valueOf(dz2.class, str);
    }

    public static dz2[] values() {
        return (dz2[]) c.clone();
    }
}
