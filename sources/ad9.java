// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ad9 {
    public static final ad9 a;
    public static final /* synthetic */ ad9[] b;

    static {
        ad9 ad9Var = new ad9("DEFAULT", 0);
        a = ad9Var;
        b = new ad9[]{ad9Var, new ad9("SIGNED", 1), new ad9("FIXED", 2)};
    }

    public static ad9 valueOf(String str) {
        return (ad9) Enum.valueOf(ad9.class, str);
    }

    public static ad9[] values() {
        return (ad9[]) b.clone();
    }
}
