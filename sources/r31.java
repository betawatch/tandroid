// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r31 {
    public static final r31 a;
    public static final r31 b;
    public static final r31 c;
    public static final /* synthetic */ r31[] d;

    static {
        r31 r31Var = new r31("SUSPEND", 0);
        a = r31Var;
        r31 r31Var2 = new r31("DROP_OLDEST", 1);
        b = r31Var2;
        r31 r31Var3 = new r31("DROP_LATEST", 2);
        c = r31Var3;
        d = new r31[]{r31Var, r31Var2, r31Var3};
    }

    public static r31 valueOf(String str) {
        return (r31) Enum.valueOf(r31.class, str);
    }

    public static r31[] values() {
        return (r31[]) d.clone();
    }
}
