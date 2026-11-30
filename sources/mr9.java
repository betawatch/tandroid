// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mr9 {
    public static final mr9 a;
    public static final mr9 b;
    public static final /* synthetic */ mr9[] c;

    static {
        mr9 mr9Var = new mr9("FRONT", 0);
        a = mr9Var;
        mr9 mr9Var2 = new mr9("BACK", 1);
        b = mr9Var2;
        c = new mr9[]{mr9Var, mr9Var2};
    }

    public static mr9 valueOf(String str) {
        return (mr9) Enum.valueOf(mr9.class, str);
    }

    public static mr9[] values() {
        return (mr9[]) c.clone();
    }
}
