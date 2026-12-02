// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class lj2 {
    public static final lj2 a;
    public static final /* synthetic */ lj2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    lj2 EF0;

    static {
        lj2 lj2Var = new lj2("NONE", 0);
        lj2 lj2Var2 = new lj2("ALL_JSON_OBJECTS", 1);
        lj2 lj2Var3 = new lj2("POLYMORPHIC", 2);
        a = lj2Var3;
        b = new lj2[]{lj2Var, lj2Var2, lj2Var3};
    }

    public static lj2 valueOf(String str) {
        return (lj2) Enum.valueOf(lj2.class, str);
    }

    public static lj2[] values() {
        return (lj2[]) b.clone();
    }
}
