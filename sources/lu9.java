// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lu9 {
    public static final lu9 a;
    public static final lu9 b;
    public static final /* synthetic */ lu9[] c;

    static {
        lu9 lu9Var = new lu9("FRONT", 0);
        a = lu9Var;
        lu9 lu9Var2 = new lu9("BACK", 1);
        b = lu9Var2;
        c = new lu9[]{lu9Var, lu9Var2};
    }

    public static lu9 valueOf(String str) {
        return (lu9) Enum.valueOf(lu9.class, str);
    }

    public static lu9[] values() {
        return (lu9[]) c.clone();
    }
}
