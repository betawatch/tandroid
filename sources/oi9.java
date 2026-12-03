// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oi9 {
    public static final oi9 a;
    public static final oi9 b;
    public static final oi9 c;
    public static final /* synthetic */ oi9[] d;

    static {
        oi9 oi9Var = new oi9("BY_PRICE", 0);
        a = oi9Var;
        oi9 oi9Var2 = new oi9("BY_DATE", 1);
        b = oi9Var2;
        oi9 oi9Var3 = new oi9("BY_NUMBER", 2);
        c = oi9Var3;
        d = new oi9[]{oi9Var, oi9Var2, oi9Var3};
    }

    public static oi9 valueOf(String str) {
        return (oi9) Enum.valueOf(oi9.class, str);
    }

    public static oi9[] values() {
        return (oi9[]) d.clone();
    }
}
