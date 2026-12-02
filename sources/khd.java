// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class khd {
    public static final khd a;
    public static final /* synthetic */ khd[] b;

    static {
        khd khdVar = new khd("DEFAULT", 0);
        a = khdVar;
        b = new khd[]{khdVar, new khd("SIGNED", 1), new khd("FIXED", 2)};
    }

    public static khd[] values() {
        return (khd[]) b.clone();
    }
}
