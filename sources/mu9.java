// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class mu9 {
    public static final mu9 a;
    public static final mu9 b;
    public static final mu9 c;
    public static final /* synthetic */ mu9[] d;

    static {
        mu9 mu9Var = new mu9("HIGH", 0);
        a = mu9Var;
        mu9 mu9Var2 = new mu9("MEDIUM", 1);
        b = mu9Var2;
        mu9 mu9Var3 = new mu9("LOW", 2);
        c = mu9Var3;
        d = new mu9[]{mu9Var, mu9Var2, mu9Var3};
    }

    public static mu9 valueOf(String str) {
        return (mu9) Enum.valueOf(mu9.class, str);
    }

    public static mu9[] values() {
        return (mu9[]) d.clone();
    }
}
