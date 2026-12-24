// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class so9 {
    public static final so9 a;
    public static final so9 b;
    public static final /* synthetic */ so9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    so9 EF0;

    static {
        so9 so9Var = new so9("FULL_BACKGROUND", 0);
        so9 so9Var2 = new so9("SECTION_COLOR_BACKGROUND", 1);
        so9 so9Var3 = new so9("OPTIMIZED_BACKGROUND", 2);
        a = so9Var3;
        so9 so9Var4 = new so9("DRAW_VERTICES", 3);
        b = so9Var4;
        c = new so9[]{so9Var, so9Var2, so9Var3, so9Var4};
    }

    public static so9 valueOf(String str) {
        return (so9) Enum.valueOf(so9.class, str);
    }

    public static so9[] values() {
        return (so9[]) c.clone();
    }
}
