// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kc9 {
    public static final kc9 a;
    public static final kc9 b;
    public static final /* synthetic */ kc9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    kc9 EF0;

    static {
        kc9 kc9Var = new kc9("FULL_BACKGROUND", 0);
        kc9 kc9Var2 = new kc9("SECTION_COLOR_BACKGROUND", 1);
        kc9 kc9Var3 = new kc9("OPTIMIZED_BACKGROUND", 2);
        a = kc9Var3;
        kc9 kc9Var4 = new kc9("DRAW_VERTICES", 3);
        b = kc9Var4;
        c = new kc9[]{kc9Var, kc9Var2, kc9Var3, kc9Var4};
    }

    public static kc9 valueOf(String str) {
        return (kc9) Enum.valueOf(kc9.class, str);
    }

    public static kc9[] values() {
        return (kc9[]) c.clone();
    }
}
