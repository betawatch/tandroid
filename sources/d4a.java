// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d4a {
    public static final d4a a;
    public static final d4a b;
    public static final d4a c;
    public static final /* synthetic */ d4a[] d;

    static {
        d4a d4aVar = new d4a("NETWORK_UNMETERED", 0);
        a = d4aVar;
        d4a d4aVar2 = new d4a("DEVICE_IDLE", 1);
        b = d4aVar2;
        d4a d4aVar3 = new d4a("DEVICE_CHARGING", 2);
        c = d4aVar3;
        d = new d4a[]{d4aVar, d4aVar2, d4aVar3};
    }

    public static d4a valueOf(String str) {
        return (d4a) Enum.valueOf(d4a.class, str);
    }

    public static d4a[] values() {
        return (d4a[]) d.clone();
    }
}
