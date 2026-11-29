// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s99 {
    public static final s99 a;
    public static final s99 b;
    public static final /* synthetic */ s99[] c;

    /* JADX INFO: Fake field, exist only in values array */
    s99 EF0;

    static {
        s99 s99Var = new s99("FULL_BACKGROUND", 0);
        s99 s99Var2 = new s99("SECTION_COLOR_BACKGROUND", 1);
        s99 s99Var3 = new s99("OPTIMIZED_BACKGROUND", 2);
        a = s99Var3;
        s99 s99Var4 = new s99("DRAW_VERTICES", 3);
        b = s99Var4;
        c = new s99[]{s99Var, s99Var2, s99Var3, s99Var4};
    }

    public static s99 valueOf(String str) {
        return (s99) Enum.valueOf(s99.class, str);
    }

    public static s99[] values() {
        return (s99[]) c.clone();
    }
}
