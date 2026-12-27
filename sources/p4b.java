// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p4b {
    public static final p4b a;
    public static final p4b b;
    public static final /* synthetic */ p4b[] c;

    static {
        p4b p4bVar = new p4b("GLASS", 0);
        a = p4bVar;
        p4b p4bVar2 = new p4b("ACCENT", 1);
        b = p4bVar2;
        c = new p4b[]{p4bVar, p4bVar2};
    }

    public static p4b valueOf(String str) {
        return (p4b) Enum.valueOf(p4b.class, str);
    }

    public static p4b[] values() {
        return (p4b[]) c.clone();
    }
}
