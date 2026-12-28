// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dv8 {
    public static final dv8 a;
    public static final dv8 b;
    public static final dv8 c;
    public static final /* synthetic */ dv8[] d;

    static {
        dv8 dv8Var = new dv8("DEFAULT", 0);
        a = dv8Var;
        dv8 dv8Var2 = new dv8("VERY_LOW", 1);
        b = dv8Var2;
        dv8 dv8Var3 = new dv8("HIGHEST", 2);
        c = dv8Var3;
        d = new dv8[]{dv8Var, dv8Var2, dv8Var3};
    }

    public static dv8 valueOf(String str) {
        return (dv8) Enum.valueOf(dv8.class, str);
    }

    public static dv8[] values() {
        return (dv8[]) d.clone();
    }
}
