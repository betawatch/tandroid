// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nv8 {
    public static final nv8 a;
    public static final nv8 b;
    public static final nv8 c;
    public static final /* synthetic */ nv8[] d;

    static {
        nv8 nv8Var = new nv8("DEFAULT", 0);
        a = nv8Var;
        nv8 nv8Var2 = new nv8("VERY_LOW", 1);
        b = nv8Var2;
        nv8 nv8Var3 = new nv8("HIGHEST", 2);
        c = nv8Var3;
        d = new nv8[]{nv8Var, nv8Var2, nv8Var3};
    }

    public static nv8 valueOf(String str) {
        return (nv8) Enum.valueOf(nv8.class, str);
    }

    public static nv8[] values() {
        return (nv8[]) d.clone();
    }
}
