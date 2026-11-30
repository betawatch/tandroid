// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j99 {
    public static final j99 a;
    public static final j99 b;
    public static final /* synthetic */ j99[] c;

    /* JADX INFO: Fake field, exist only in values array */
    j99 EF0;

    static {
        j99 j99Var = new j99("FULL_BACKGROUND", 0);
        j99 j99Var2 = new j99("SECTION_COLOR_BACKGROUND", 1);
        j99 j99Var3 = new j99("OPTIMIZED_BACKGROUND", 2);
        a = j99Var3;
        j99 j99Var4 = new j99("DRAW_VERTICES", 3);
        b = j99Var4;
        c = new j99[]{j99Var, j99Var2, j99Var3, j99Var4};
    }

    public static j99 valueOf(String str) {
        return (j99) Enum.valueOf(j99.class, str);
    }

    public static j99[] values() {
        return (j99[]) c.clone();
    }
}
