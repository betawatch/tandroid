// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r5a {
    public static final r5a a;
    public static final r5a b;
    public static final /* synthetic */ r5a[] c;

    static {
        r5a r5aVar = new r5a("FRONT", 0);
        a = r5aVar;
        r5a r5aVar2 = new r5a("BACK", 1);
        b = r5aVar2;
        c = new r5a[]{r5aVar, r5aVar2};
    }

    public static r5a valueOf(String str) {
        return (r5a) Enum.valueOf(r5a.class, str);
    }

    public static r5a[] values() {
        return (r5a[]) c.clone();
    }
}
