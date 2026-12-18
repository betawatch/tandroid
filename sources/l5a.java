// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l5a {
    public static final l5a a;
    public static final l5a b;
    public static final l5a c;
    public static final /* synthetic */ l5a[] d;

    static {
        l5a l5aVar = new l5a("HIGH", 0);
        a = l5aVar;
        l5a l5aVar2 = new l5a("MEDIUM", 1);
        b = l5aVar2;
        l5a l5aVar3 = new l5a("LOW", 2);
        c = l5aVar3;
        d = new l5a[]{l5aVar, l5aVar2, l5aVar3};
    }

    public static l5a valueOf(String str) {
        return (l5a) Enum.valueOf(l5a.class, str);
    }

    public static l5a[] values() {
        return (l5a[]) d.clone();
    }
}
