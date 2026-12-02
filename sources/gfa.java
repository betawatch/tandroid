// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
