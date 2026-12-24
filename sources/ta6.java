// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ta6 {
    public static final ta6 a;
    public static final ta6 b;
    public static final ta6 c;
    public static final ta6 d;
    public static final /* synthetic */ ta6[] e;

    static {
        ta6 ta6Var = new ta6("STATE_FULLY_HIDDEN", 0);
        a = ta6Var;
        ta6 ta6Var2 = new ta6("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = ta6Var2;
        ta6 ta6Var3 = new ta6("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = ta6Var3;
        ta6 ta6Var4 = new ta6("STATE_FULLY_VISIBLE", 3);
        d = ta6Var4;
        e = new ta6[]{ta6Var, ta6Var2, ta6Var3, ta6Var4};
    }

    public static ta6 valueOf(String str) {
        return (ta6) Enum.valueOf(ta6.class, str);
    }

    public static ta6[] values() {
        return (ta6[]) e.clone();
    }
}
