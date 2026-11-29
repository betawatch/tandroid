// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ur9 {
    public static final ur9 a;
    public static final ur9 b;
    public static final /* synthetic */ ur9[] c;

    static {
        ur9 ur9Var = new ur9("FRONT", 0);
        a = ur9Var;
        ur9 ur9Var2 = new ur9("BACK", 1);
        b = ur9Var2;
        c = new ur9[]{ur9Var, ur9Var2};
    }

    public static ur9 valueOf(String str) {
        return (ur9) Enum.valueOf(ur9.class, str);
    }

    public static ur9[] values() {
        return (ur9[]) c.clone();
    }
}
