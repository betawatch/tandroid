// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c3a {
    public static final c3a a;
    public static final c3a b;
    public static final c3a c;
    public static final /* synthetic */ c3a[] d;

    static {
        c3a c3aVar = new c3a("NETWORK_UNMETERED", 0);
        a = c3aVar;
        c3a c3aVar2 = new c3a("DEVICE_IDLE", 1);
        b = c3aVar2;
        c3a c3aVar3 = new c3a("DEVICE_CHARGING", 2);
        c = c3aVar3;
        d = new c3a[]{c3aVar, c3aVar2, c3aVar3};
    }

    public static c3a valueOf(String str) {
        return (c3a) Enum.valueOf(c3a.class, str);
    }

    public static c3a[] values() {
        return (c3a[]) d.clone();
    }
}
