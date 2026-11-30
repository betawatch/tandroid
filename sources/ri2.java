// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ri2 {
    public static final ri2 a;
    public static final /* synthetic */ ri2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ri2 EF0;

    static {
        ri2 ri2Var = new ri2("NONE", 0);
        ri2 ri2Var2 = new ri2("ALL_JSON_OBJECTS", 1);
        ri2 ri2Var3 = new ri2("POLYMORPHIC", 2);
        a = ri2Var3;
        b = new ri2[]{ri2Var, ri2Var2, ri2Var3};
    }

    public static ri2 valueOf(String str) {
        return (ri2) Enum.valueOf(ri2.class, str);
    }

    public static ri2[] values() {
        return (ri2[]) b.clone();
    }
}
