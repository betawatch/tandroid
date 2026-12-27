// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tw5 {
    public static final tw5 a;
    public static final tw5 b;
    public static final /* synthetic */ tw5[] c;

    static {
        tw5 tw5Var = new tw5("BACK", 0);
        a = tw5Var;
        tw5 tw5Var2 = new tw5("MENU", 1);
        b = tw5Var2;
        c = new tw5[]{tw5Var, tw5Var2};
    }

    public static tw5 valueOf(String str) {
        return (tw5) Enum.valueOf(tw5.class, str);
    }

    public static tw5[] values() {
        return (tw5[]) c.clone();
    }
}
