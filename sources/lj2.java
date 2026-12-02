// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
