// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gr8 {
    public static final gr8 a;
    public static final gr8 b;
    public static final gr8 c;
    public static final /* synthetic */ gr8[] d;

    static {
        gr8 gr8Var = new gr8("DEFAULT", 0);
        a = gr8Var;
        gr8 gr8Var2 = new gr8("VERY_LOW", 1);
        b = gr8Var2;
        gr8 gr8Var3 = new gr8("HIGHEST", 2);
        c = gr8Var3;
        d = new gr8[]{gr8Var, gr8Var2, gr8Var3};
    }

    public static gr8 valueOf(String str) {
        return (gr8) Enum.valueOf(gr8.class, str);
    }

    public static gr8[] values() {
        return (gr8[]) d.clone();
    }
}
