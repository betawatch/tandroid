// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pz9 {
    public static final pz9 a;
    public static final pz9 b;
    public static final /* synthetic */ pz9[] c;

    static {
        pz9 pz9Var = new pz9("LINE", 0);
        a = pz9Var;
        pz9 pz9Var2 = new pz9("TAB", 1);
        b = pz9Var2;
        c = new pz9[]{pz9Var, pz9Var2};
    }

    public static pz9 valueOf(String str) {
        return (pz9) Enum.valueOf(pz9.class, str);
    }

    public static pz9[] values() {
        return (pz9[]) c.clone();
    }
}
