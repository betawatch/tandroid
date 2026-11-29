// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qj2 {
    public static final qj2 a;
    public static final /* synthetic */ qj2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    qj2 EF0;

    static {
        qj2 qj2Var = new qj2("NONE", 0);
        qj2 qj2Var2 = new qj2("ALL_JSON_OBJECTS", 1);
        qj2 qj2Var3 = new qj2("POLYMORPHIC", 2);
        a = qj2Var3;
        b = new qj2[]{qj2Var, qj2Var2, qj2Var3};
    }

    public static qj2 valueOf(String str) {
        return (qj2) Enum.valueOf(qj2.class, str);
    }

    public static qj2[] values() {
        return (qj2[]) b.clone();
    }
}
