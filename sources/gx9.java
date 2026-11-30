// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gx9 {
    public static final gx9 a;
    public static final gx9 b;
    public static final /* synthetic */ gx9[] c;

    static {
        gx9 gx9Var = new gx9("LINE", 0);
        a = gx9Var;
        gx9 gx9Var2 = new gx9("TAB", 1);
        b = gx9Var2;
        c = new gx9[]{gx9Var, gx9Var2};
    }

    public static gx9 valueOf(String str) {
        return (gx9) Enum.valueOf(gx9.class, str);
    }

    public static gx9[] values() {
        return (gx9[]) c.clone();
    }
}
