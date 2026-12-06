// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dk2 {
    public static final dk2 a;
    public static final /* synthetic */ dk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    dk2 EF0;

    static {
        dk2 dk2Var = new dk2("NONE", 0);
        dk2 dk2Var2 = new dk2("ALL_JSON_OBJECTS", 1);
        dk2 dk2Var3 = new dk2("POLYMORPHIC", 2);
        a = dk2Var3;
        b = new dk2[]{dk2Var, dk2Var2, dk2Var3};
    }

    public static dk2 valueOf(String str) {
        return (dk2) Enum.valueOf(dk2.class, str);
    }

    public static dk2[] values() {
        return (dk2[]) b.clone();
    }
}
