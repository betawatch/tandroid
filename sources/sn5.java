// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sn5 {
    public static final sn5 a;
    public static final sn5 b;
    public static final /* synthetic */ sn5[] c;

    static {
        sn5 sn5Var = new sn5("BACK", 0);
        a = sn5Var;
        sn5 sn5Var2 = new sn5("MENU", 1);
        b = sn5Var2;
        c = new sn5[]{sn5Var, sn5Var2};
    }

    public static sn5 valueOf(String str) {
        return (sn5) Enum.valueOf(sn5.class, str);
    }

    public static sn5[] values() {
        return (sn5[]) c.clone();
    }
}
