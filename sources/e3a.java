// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e3a {
    public static final e3a a;
    public static final e3a b;
    public static final e3a c;
    public static final /* synthetic */ e3a[] d;

    static {
        e3a e3aVar = new e3a("NETWORK_UNMETERED", 0);
        a = e3aVar;
        e3a e3aVar2 = new e3a("DEVICE_IDLE", 1);
        b = e3aVar2;
        e3a e3aVar3 = new e3a("DEVICE_CHARGING", 2);
        c = e3aVar3;
        d = new e3a[]{e3aVar, e3aVar2, e3aVar3};
    }

    public static e3a valueOf(String str) {
        return (e3a) Enum.valueOf(e3a.class, str);
    }

    public static e3a[] values() {
        return (e3a[]) d.clone();
    }
}
