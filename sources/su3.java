// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class su3 {
    public static final su3 a;
    public static final su3 b;
    public static final su3 c;
    public static final /* synthetic */ su3[] d;

    static {
        su3 su3Var = new su3("NONE", 0);
        a = su3Var;
        su3 su3Var2 = new su3("VERTICAL", 1);
        b = su3Var2;
        su3 su3Var3 = new su3("FULL", 2);
        c = su3Var3;
        d = new su3[]{su3Var, su3Var2, su3Var3};
    }

    public static su3 valueOf(String str) {
        return (su3) Enum.valueOf(su3.class, str);
    }

    public static su3[] values() {
        return (su3[]) d.clone();
    }
}
