// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r6a {
    public static final r6a a;
    public static final r6a b;
    public static final /* synthetic */ r6a[] c;

    static {
        r6a r6aVar = new r6a("FRONT", 0);
        a = r6aVar;
        r6a r6aVar2 = new r6a("BACK", 1);
        b = r6aVar2;
        c = new r6a[]{r6aVar, r6aVar2};
    }

    public static r6a valueOf(String str) {
        return (r6a) Enum.valueOf(r6a.class, str);
    }

    public static r6a[] values() {
        return (r6a[]) c.clone();
    }
}
