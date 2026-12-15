// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class u59 {
    public static final u59 a;
    public static final /* synthetic */ u59[] b;

    static {
        u59 u59Var = new u59("DEFAULT", 0);
        a = u59Var;
        b = new u59[]{u59Var, new u59("SIGNED", 1), new u59("FIXED", 2)};
    }

    public static u59 valueOf(String str) {
        return (u59) Enum.valueOf(u59.class, str);
    }

    public static u59[] values() {
        return (u59[]) b.clone();
    }
}
