// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jv8 {
    public static final jv8 a;
    public static final jv8 b;
    public static final jv8 c;
    public static final /* synthetic */ jv8[] d;

    static {
        jv8 jv8Var = new jv8("DEFAULT", 0);
        a = jv8Var;
        jv8 jv8Var2 = new jv8("VERY_LOW", 1);
        b = jv8Var2;
        jv8 jv8Var3 = new jv8("HIGHEST", 2);
        c = jv8Var3;
        d = new jv8[]{jv8Var, jv8Var2, jv8Var3};
    }

    public static jv8 valueOf(String str) {
        return (jv8) Enum.valueOf(jv8.class, str);
    }

    public static jv8[] values() {
        return (jv8[]) d.clone();
    }
}
