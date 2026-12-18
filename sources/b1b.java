// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b1b {
    public static final b1b a;
    public static final b1b b;
    public static final /* synthetic */ b1b[] c;

    static {
        b1b b1bVar = new b1b("GENERAL", 0);
        a = b1bVar;
        b1b b1bVar2 = new b1b("FALLBACK", 1);
        b = b1bVar2;
        c = new b1b[]{b1bVar, b1bVar2};
    }

    public static b1b valueOf(String str) {
        return (b1b) Enum.valueOf(b1b.class, str);
    }

    public static b1b[] values() {
        return (b1b[]) c.clone();
    }
}
