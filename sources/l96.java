// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l96 {
    public static final l96 a;
    public static final l96 b;
    public static final l96 c;
    public static final l96 d;
    public static final /* synthetic */ l96[] e;

    static {
        l96 l96Var = new l96("STATE_FULLY_HIDDEN", 0);
        a = l96Var;
        l96 l96Var2 = new l96("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = l96Var2;
        l96 l96Var3 = new l96("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = l96Var3;
        l96 l96Var4 = new l96("STATE_FULLY_VISIBLE", 3);
        d = l96Var4;
        e = new l96[]{l96Var, l96Var2, l96Var3, l96Var4};
    }

    public static l96 valueOf(String str) {
        return (l96) Enum.valueOf(l96.class, str);
    }

    public static l96[] values() {
        return (l96[]) e.clone();
    }
}
