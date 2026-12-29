// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ah9 {
    public static final ah9 a;
    public static final ah9 b;
    public static final /* synthetic */ ah9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    ah9 EF0;

    static {
        ah9 ah9Var = new ah9("FULL_BACKGROUND", 0);
        ah9 ah9Var2 = new ah9("SECTION_COLOR_BACKGROUND", 1);
        ah9 ah9Var3 = new ah9("OPTIMIZED_BACKGROUND", 2);
        a = ah9Var3;
        ah9 ah9Var4 = new ah9("DRAW_VERTICES", 3);
        b = ah9Var4;
        c = new ah9[]{ah9Var, ah9Var2, ah9Var3, ah9Var4};
    }

    public static ah9 valueOf(String str) {
        return (ah9) Enum.valueOf(ah9.class, str);
    }

    public static ah9[] values() {
        return (ah9[]) c.clone();
    }
}
