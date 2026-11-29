// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ox9 {
    public static final ox9 a;
    public static final ox9 b;
    public static final /* synthetic */ ox9[] c;

    static {
        ox9 ox9Var = new ox9("LINE", 0);
        a = ox9Var;
        ox9 ox9Var2 = new ox9("TAB", 1);
        b = ox9Var2;
        c = new ox9[]{ox9Var, ox9Var2};
    }

    public static ox9 valueOf(String str) {
        return (ox9) Enum.valueOf(ox9.class, str);
    }

    public static ox9[] values() {
        return (ox9[]) c.clone();
    }
}
