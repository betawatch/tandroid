// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u96 {
    public static final u96 a;
    public static final u96 b;
    public static final u96 c;
    public static final u96 d;
    public static final u96 e;
    public static final /* synthetic */ u96[] f;

    static {
        u96 u96Var = new u96("DESTROYED", 0);
        a = u96Var;
        u96 u96Var2 = new u96("INITIALIZED", 1);
        b = u96Var2;
        u96 u96Var3 = new u96("CREATED", 2);
        c = u96Var3;
        u96 u96Var4 = new u96("STARTED", 3);
        d = u96Var4;
        u96 u96Var5 = new u96("RESUMED", 4);
        e = u96Var5;
        f = new u96[]{u96Var, u96Var2, u96Var3, u96Var4, u96Var5};
    }

    public static u96 valueOf(String str) {
        return (u96) Enum.valueOf(u96.class, str);
    }

    public static u96[] values() {
        return (u96[]) f.clone();
    }
}
