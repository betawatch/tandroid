// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gae {
    public static final gae a;
    public static final /* synthetic */ gae[] b;

    static {
        gae gaeVar = new gae("DEFAULT", 0);
        a = gaeVar;
        b = new gae[]{gaeVar, new gae("SIGNED", 1), new gae("FIXED", 2)};
    }

    public static gae[] values() {
        return (gae[]) b.clone();
    }
}
