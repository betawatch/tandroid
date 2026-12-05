// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d39 {
    public static final d39 a;
    public static final /* synthetic */ d39[] b;

    static {
        d39 d39Var = new d39("DEFAULT", 0);
        a = d39Var;
        b = new d39[]{d39Var, new d39("SIGNED", 1), new d39("FIXED", 2)};
    }

    public static d39 valueOf(String str) {
        return (d39) Enum.valueOf(d39.class, str);
    }

    public static d39[] values() {
        return (d39[]) b.clone();
    }
}
