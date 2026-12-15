// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class o03 {
    public static final o03 a;
    public static final o03 b;
    public static final /* synthetic */ o03[] c;

    static {
        o03 o03Var = new o03("DEFAULT", 0);
        a = o03Var;
        o03 o03Var2 = new o03("LAZY", 1);
        o03 o03Var3 = new o03("ATOMIC", 2);
        b = o03Var3;
        c = new o03[]{o03Var, o03Var2, o03Var3, new o03("UNDISPATCHED", 3)};
    }

    public static o03 valueOf(String str) {
        return (o03) Enum.valueOf(o03.class, str);
    }

    public static o03[] values() {
        return (o03[]) c.clone();
    }
}
