// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b3b {
    public static final b3b a;
    public static final b3b b;
    public static final /* synthetic */ b3b[] c;

    static {
        b3b b3bVar = new b3b("GLASS", 0);
        a = b3bVar;
        b3b b3bVar2 = new b3b("ACCENT", 1);
        b = b3bVar2;
        c = new b3b[]{b3bVar, b3bVar2};
    }

    public static b3b valueOf(String str) {
        return (b3b) Enum.valueOf(b3b.class, str);
    }

    public static b3b[] values() {
        return (b3b[]) c.clone();
    }
}
