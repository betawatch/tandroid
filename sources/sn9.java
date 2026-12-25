// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sn9 {
    public static final sn9 a;
    public static final sn9 b;
    public static final /* synthetic */ sn9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    sn9 EF0;

    static {
        sn9 sn9Var = new sn9("FULL_BACKGROUND", 0);
        sn9 sn9Var2 = new sn9("SECTION_COLOR_BACKGROUND", 1);
        sn9 sn9Var3 = new sn9("OPTIMIZED_BACKGROUND", 2);
        a = sn9Var3;
        sn9 sn9Var4 = new sn9("DRAW_VERTICES", 3);
        b = sn9Var4;
        c = new sn9[]{sn9Var, sn9Var2, sn9Var3, sn9Var4};
    }

    public static sn9 valueOf(String str) {
        return (sn9) Enum.valueOf(sn9.class, str);
    }

    public static sn9[] values() {
        return (sn9[]) c.clone();
    }
}
