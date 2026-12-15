// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class s59 {
    public static final s59 a;
    public static final /* synthetic */ s59[] b;

    static {
        s59 s59Var = new s59("DEFAULT", 0);
        a = s59Var;
        b = new s59[]{s59Var, new s59("SIGNED", 1), new s59("FIXED", 2)};
    }

    public static s59 valueOf(String str) {
        return (s59) Enum.valueOf(s59.class, str);
    }

    public static s59[] values() {
        return (s59[]) b.clone();
    }
}
