// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hk2 {
    public static final hk2 a;
    public static final /* synthetic */ hk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    hk2 EF0;

    static {
        hk2 hk2Var = new hk2("NONE", 0);
        hk2 hk2Var2 = new hk2("ALL_JSON_OBJECTS", 1);
        hk2 hk2Var3 = new hk2("POLYMORPHIC", 2);
        a = hk2Var3;
        b = new hk2[]{hk2Var, hk2Var2, hk2Var3};
    }

    public static hk2 valueOf(String str) {
        return (hk2) Enum.valueOf(hk2.class, str);
    }

    public static hk2[] values() {
        return (hk2[]) b.clone();
    }
}
