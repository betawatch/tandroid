// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b3a {
    public static final b3a a;
    public static final b3a b;
    public static final b3a c;
    public static final /* synthetic */ b3a[] d;

    static {
        b3a b3aVar = new b3a("NETWORK_UNMETERED", 0);
        a = b3aVar;
        b3a b3aVar2 = new b3a("DEVICE_IDLE", 1);
        b = b3aVar2;
        b3a b3aVar3 = new b3a("DEVICE_CHARGING", 2);
        c = b3aVar3;
        d = new b3a[]{b3aVar, b3aVar2, b3aVar3};
    }

    public static b3a valueOf(String str) {
        return (b3a) Enum.valueOf(b3a.class, str);
    }

    public static b3a[] values() {
        return (b3a[]) d.clone();
    }
}
