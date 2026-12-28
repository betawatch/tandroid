// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class if9 {
    public static final if9 a;
    public static final if9 b;
    public static final /* synthetic */ if9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    if9 EF0;

    static {
        if9 if9Var = new if9("FULL_BACKGROUND", 0);
        if9 if9Var2 = new if9("SECTION_COLOR_BACKGROUND", 1);
        if9 if9Var3 = new if9("OPTIMIZED_BACKGROUND", 2);
        a = if9Var3;
        if9 if9Var4 = new if9("DRAW_VERTICES", 3);
        b = if9Var4;
        c = new if9[]{if9Var, if9Var2, if9Var3, if9Var4};
    }

    public static if9 valueOf(String str) {
        return (if9) Enum.valueOf(if9.class, str);
    }

    public static if9[] values() {
        return (if9[]) c.clone();
    }
}
