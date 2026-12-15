// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kw3 {
    public static final kw3 a;
    public static final kw3 b;
    public static final kw3 c;
    public static final /* synthetic */ kw3[] d;

    static {
        kw3 kw3Var = new kw3("NONE", 0);
        a = kw3Var;
        kw3 kw3Var2 = new kw3("VERTICAL", 1);
        b = kw3Var2;
        kw3 kw3Var3 = new kw3("FULL", 2);
        c = kw3Var3;
        d = new kw3[]{kw3Var, kw3Var2, kw3Var3};
    }

    public static kw3 valueOf(String str) {
        return (kw3) Enum.valueOf(kw3.class, str);
    }

    public static kw3[] values() {
        return (kw3[]) d.clone();
    }
}
