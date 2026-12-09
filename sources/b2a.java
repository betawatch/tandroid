// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b2a {
    public static final b2a a;
    public static final b2a b;
    public static final b2a c;
    public static final /* synthetic */ b2a[] d;

    static {
        b2a b2aVar = new b2a("NETWORK_UNMETERED", 0);
        a = b2aVar;
        b2a b2aVar2 = new b2a("DEVICE_IDLE", 1);
        b = b2aVar2;
        b2a b2aVar3 = new b2a("DEVICE_CHARGING", 2);
        c = b2aVar3;
        d = new b2a[]{b2aVar, b2aVar2, b2aVar3};
    }

    public static b2a valueOf(String str) {
        return (b2a) Enum.valueOf(b2a.class, str);
    }

    public static b2a[] values() {
        return (b2a[]) d.clone();
    }
}
