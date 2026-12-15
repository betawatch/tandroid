// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class eg9 {
    public static final eg9 a;
    public static final eg9 b;
    public static final /* synthetic */ eg9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    eg9 EF0;

    static {
        eg9 eg9Var = new eg9("FULL_BACKGROUND", 0);
        eg9 eg9Var2 = new eg9("SECTION_COLOR_BACKGROUND", 1);
        eg9 eg9Var3 = new eg9("OPTIMIZED_BACKGROUND", 2);
        a = eg9Var3;
        eg9 eg9Var4 = new eg9("DRAW_VERTICES", 3);
        b = eg9Var4;
        c = new eg9[]{eg9Var, eg9Var2, eg9Var3, eg9Var4};
    }

    public static eg9 valueOf(String str) {
        return (eg9) Enum.valueOf(eg9.class, str);
    }

    public static eg9[] values() {
        return (eg9[]) c.clone();
    }
}
