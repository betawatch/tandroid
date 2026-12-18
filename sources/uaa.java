// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uaa {
    public static final uaa a;
    public static final uaa b;
    public static final uaa c;
    public static final /* synthetic */ uaa[] d;

    static {
        uaa uaaVar = new uaa("NETWORK_UNMETERED", 0);
        a = uaaVar;
        uaa uaaVar2 = new uaa("DEVICE_IDLE", 1);
        b = uaaVar2;
        uaa uaaVar3 = new uaa("DEVICE_CHARGING", 2);
        c = uaaVar3;
        d = new uaa[]{uaaVar, uaaVar2, uaaVar3};
    }

    public static uaa valueOf(String str) {
        return (uaa) Enum.valueOf(uaa.class, str);
    }

    public static uaa[] values() {
        return (uaa[]) d.clone();
    }
}
