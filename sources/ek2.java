// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ek2 {
    public static final ek2 a;
    public static final /* synthetic */ ek2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ek2 EF0;

    static {
        ek2 ek2Var = new ek2("NONE", 0);
        ek2 ek2Var2 = new ek2("ALL_JSON_OBJECTS", 1);
        ek2 ek2Var3 = new ek2("POLYMORPHIC", 2);
        a = ek2Var3;
        b = new ek2[]{ek2Var, ek2Var2, ek2Var3};
    }

    public static ek2 valueOf(String str) {
        return (ek2) Enum.valueOf(ek2.class, str);
    }

    public static ek2[] values() {
        return (ek2[]) b.clone();
    }
}
