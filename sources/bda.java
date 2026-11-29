// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bda {
    public static final bda a;
    public static final bda b;
    public static final /* synthetic */ bda[] c;

    static {
        bda bdaVar = new bda("CRASHLYTICS", 0);
        a = bdaVar;
        bda bdaVar2 = new bda("PERFORMANCE", 1);
        b = bdaVar2;
        c = new bda[]{bdaVar, bdaVar2, new bda("MATT_SAYS_HI", 2)};
    }

    public static bda valueOf(String str) {
        return (bda) Enum.valueOf(bda.class, str);
    }

    public static bda[] values() {
        return (bda[]) c.clone();
    }
}
