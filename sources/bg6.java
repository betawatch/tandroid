// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bg6 {
    public static final bg6 a;
    public static final bg6 b;
    public static final bg6 c;
    public static final bg6 d;
    public static final bg6 e;
    public static final /* synthetic */ bg6[] f;

    static {
        bg6 bg6Var = new bg6("DESTROYED", 0);
        a = bg6Var;
        bg6 bg6Var2 = new bg6("INITIALIZED", 1);
        b = bg6Var2;
        bg6 bg6Var3 = new bg6("CREATED", 2);
        c = bg6Var3;
        bg6 bg6Var4 = new bg6("STARTED", 3);
        d = bg6Var4;
        bg6 bg6Var5 = new bg6("RESUMED", 4);
        e = bg6Var5;
        f = new bg6[]{bg6Var, bg6Var2, bg6Var3, bg6Var4, bg6Var5};
    }

    public static bg6 valueOf(String str) {
        return (bg6) Enum.valueOf(bg6.class, str);
    }

    public static bg6[] values() {
        return (bg6[]) f.clone();
    }
}
