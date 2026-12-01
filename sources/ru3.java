// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ru3 {
    public static final ru3 a;
    public static final ru3 b;
    public static final ru3 c;
    public static final /* synthetic */ ru3[] d;

    static {
        ru3 ru3Var = new ru3("NONE", 0);
        a = ru3Var;
        ru3 ru3Var2 = new ru3("VERTICAL", 1);
        b = ru3Var2;
        ru3 ru3Var3 = new ru3("FULL", 2);
        c = ru3Var3;
        d = new ru3[]{ru3Var, ru3Var2, ru3Var3};
    }

    public static ru3 valueOf(String str) {
        return (ru3) Enum.valueOf(ru3.class, str);
    }

    public static ru3[] values() {
        return (ru3[]) d.clone();
    }
}
