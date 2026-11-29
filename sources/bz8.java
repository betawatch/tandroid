// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bz8 {
    public static final bz8 a;
    public static final /* synthetic */ bz8[] b;

    static {
        bz8 bz8Var = new bz8("DEFAULT", 0);
        a = bz8Var;
        b = new bz8[]{bz8Var, new bz8("SIGNED", 1), new bz8("FIXED", 2)};
    }

    public static bz8 valueOf(String str) {
        return (bz8) Enum.valueOf(bz8.class, str);
    }

    public static bz8[] values() {
        return (bz8[]) b.clone();
    }
}
