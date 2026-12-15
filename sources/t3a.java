// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t3a {
    public static final t3a a;
    public static final t3a b;
    public static final /* synthetic */ t3a[] c;

    static {
        t3a t3aVar = new t3a("LINE", 0);
        a = t3aVar;
        t3a t3aVar2 = new t3a("TAB", 1);
        b = t3aVar2;
        c = new t3a[]{t3aVar, t3aVar2};
    }

    public static t3a valueOf(String str) {
        return (t3a) Enum.valueOf(t3a.class, str);
    }

    public static t3a[] values() {
        return (t3a[]) c.clone();
    }
}
