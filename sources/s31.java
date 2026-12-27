// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s31 {
    public static final s31 a;
    public static final s31 b;
    public static final s31 c;
    public static final /* synthetic */ s31[] d;

    static {
        s31 s31Var = new s31("SUSPEND", 0);
        a = s31Var;
        s31 s31Var2 = new s31("DROP_OLDEST", 1);
        b = s31Var2;
        s31 s31Var3 = new s31("DROP_LATEST", 2);
        c = s31Var3;
        d = new s31[]{s31Var, s31Var2, s31Var3};
    }

    public static s31 valueOf(String str) {
        return (s31) Enum.valueOf(s31.class, str);
    }

    public static s31[] values() {
        return (s31[]) d.clone();
    }
}
