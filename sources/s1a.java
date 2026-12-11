// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class s1a {
    public static final s1a a;
    public static final s1a b;
    public static final s1a c;
    public static final /* synthetic */ s1a[] d;

    static {
        s1a s1aVar = new s1a("NETWORK_UNMETERED", 0);
        a = s1aVar;
        s1a s1aVar2 = new s1a("DEVICE_IDLE", 1);
        b = s1aVar2;
        s1a s1aVar3 = new s1a("DEVICE_CHARGING", 2);
        c = s1aVar3;
        d = new s1a[]{s1aVar, s1aVar2, s1aVar3};
    }

    public static s1a valueOf(String str) {
        return (s1a) Enum.valueOf(s1a.class, str);
    }

    public static s1a[] values() {
        return (s1a[]) d.clone();
    }
}
