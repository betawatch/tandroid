// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pv8 {
    public static final pv8 a;
    public static final pv8 b;
    public static final pv8 c;
    public static final /* synthetic */ pv8[] d;

    static {
        pv8 pv8Var = new pv8("DEFAULT", 0);
        a = pv8Var;
        pv8 pv8Var2 = new pv8("VERY_LOW", 1);
        b = pv8Var2;
        pv8 pv8Var3 = new pv8("HIGHEST", 2);
        c = pv8Var3;
        d = new pv8[]{pv8Var, pv8Var2, pv8Var3};
    }

    public static pv8 valueOf(String str) {
        return (pv8) Enum.valueOf(pv8.class, str);
    }

    public static pv8[] values() {
        return (pv8[]) d.clone();
    }
}
