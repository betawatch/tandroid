// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gfa {
    public static final gfa a;
    public static final gfa b;
    public static final /* synthetic */ gfa[] c;

    static {
        gfa gfaVar = new gfa("CRASHLYTICS", 0);
        a = gfaVar;
        gfa gfaVar2 = new gfa("PERFORMANCE", 1);
        b = gfaVar2;
        c = new gfa[]{gfaVar, gfaVar2, new gfa("MATT_SAYS_HI", 2)};
    }

    public static gfa valueOf(String str) {
        return (gfa) Enum.valueOf(gfa.class, str);
    }

    public static gfa[] values() {
        return (gfa[]) c.clone();
    }
}
