// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ffa {
    public static final ffa a;
    public static final ffa b;
    public static final /* synthetic */ ffa[] c;

    static {
        ffa ffaVar = new ffa("CRASHLYTICS", 0);
        a = ffaVar;
        ffa ffaVar2 = new ffa("PERFORMANCE", 1);
        b = ffaVar2;
        c = new ffa[]{ffaVar, ffaVar2, new ffa("MATT_SAYS_HI", 2)};
    }

    public static ffa valueOf(String str) {
        return (ffa) Enum.valueOf(ffa.class, str);
    }

    public static ffa[] values() {
        return (ffa[]) c.clone();
    }
}
