// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i2a {
    public static final i2a a;
    public static final i2a b;
    public static final i2a c;
    public static final /* synthetic */ i2a[] d;

    static {
        i2a i2aVar = new i2a("NETWORK_UNMETERED", 0);
        a = i2aVar;
        i2a i2aVar2 = new i2a("DEVICE_IDLE", 1);
        b = i2aVar2;
        i2a i2aVar3 = new i2a("DEVICE_CHARGING", 2);
        c = i2aVar3;
        d = new i2a[]{i2aVar, i2aVar2, i2aVar3};
    }

    public static i2a valueOf(String str) {
        return (i2a) Enum.valueOf(i2a.class, str);
    }

    public static i2a[] values() {
        return (i2a[]) d.clone();
    }
}
