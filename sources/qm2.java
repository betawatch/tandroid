// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qm2 {
    public static final qm2 a;
    public static final /* synthetic */ qm2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    qm2 EF0;

    static {
        qm2 qm2Var = new qm2("NONE", 0);
        qm2 qm2Var2 = new qm2("ALL_JSON_OBJECTS", 1);
        qm2 qm2Var3 = new qm2("POLYMORPHIC", 2);
        a = qm2Var3;
        b = new qm2[]{qm2Var, qm2Var2, qm2Var3};
    }

    public static qm2 valueOf(String str) {
        return (qm2) Enum.valueOf(qm2.class, str);
    }

    public static qm2[] values() {
        return (qm2[]) b.clone();
    }
}
