// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h2b {
    public static final h2b a;
    public static final h2b b;
    public static final /* synthetic */ h2b[] c;

    static {
        h2b h2bVar = new h2b("GENERAL", 0);
        a = h2bVar;
        h2b h2bVar2 = new h2b("FALLBACK", 1);
        b = h2bVar2;
        c = new h2b[]{h2bVar, h2bVar2};
    }

    public static h2b valueOf(String str) {
        return (h2b) Enum.valueOf(h2b.class, str);
    }

    public static h2b[] values() {
        return (h2b[]) c.clone();
    }
}
