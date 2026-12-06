// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class g1a {
    public static final g1a a;
    public static final g1a b;
    public static final g1a c;
    public static final /* synthetic */ g1a[] d;

    static {
        g1a g1aVar = new g1a("NETWORK_UNMETERED", 0);
        a = g1aVar;
        g1a g1aVar2 = new g1a("DEVICE_IDLE", 1);
        b = g1aVar2;
        g1a g1aVar3 = new g1a("DEVICE_CHARGING", 2);
        c = g1aVar3;
        d = new g1a[]{g1aVar, g1aVar2, g1aVar3};
    }

    public static g1a valueOf(String str) {
        return (g1a) Enum.valueOf(g1a.class, str);
    }

    public static g1a[] values() {
        return (g1a[]) d.clone();
    }
}
