// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rm2 {
    public static final rm2 a;
    public static final /* synthetic */ rm2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    rm2 EF0;

    static {
        rm2 rm2Var = new rm2("NONE", 0);
        rm2 rm2Var2 = new rm2("ALL_JSON_OBJECTS", 1);
        rm2 rm2Var3 = new rm2("POLYMORPHIC", 2);
        a = rm2Var3;
        b = new rm2[]{rm2Var, rm2Var2, rm2Var3};
    }

    public static rm2 valueOf(String str) {
        return (rm2) Enum.valueOf(rm2.class, str);
    }

    public static rm2[] values() {
        return (rm2[]) b.clone();
    }
}
