// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ufa {
    public static final ufa a;
    public static final ufa b;
    public static final /* synthetic */ ufa[] c;

    static {
        ufa ufaVar = new ufa("CRASHLYTICS", 0);
        a = ufaVar;
        ufa ufaVar2 = new ufa("PERFORMANCE", 1);
        b = ufaVar2;
        c = new ufa[]{ufaVar, ufaVar2, new ufa("MATT_SAYS_HI", 2)};
    }

    public static ufa valueOf(String str) {
        return (ufa) Enum.valueOf(ufa.class, str);
    }

    public static ufa[] values() {
        return (ufa[]) c.clone();
    }
}
