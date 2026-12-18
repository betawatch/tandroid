// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k5a {
    public static final k5a a;
    public static final k5a b;
    public static final /* synthetic */ k5a[] c;

    static {
        k5a k5aVar = new k5a("FRONT", 0);
        a = k5aVar;
        k5a k5aVar2 = new k5a("BACK", 1);
        b = k5aVar2;
        c = new k5a[]{k5aVar, k5aVar2};
    }

    public static k5a valueOf(String str) {
        return (k5a) Enum.valueOf(k5a.class, str);
    }

    public static k5a[] values() {
        return (k5a[]) c.clone();
    }
}
