// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k2a {
    public static final k2a a;
    public static final k2a b;
    public static final /* synthetic */ k2a[] c;

    static {
        k2a k2aVar = new k2a("LINE", 0);
        a = k2aVar;
        k2a k2aVar2 = new k2a("TAB", 1);
        b = k2aVar2;
        c = new k2a[]{k2aVar, k2aVar2};
    }

    public static k2a valueOf(String str) {
        return (k2a) Enum.valueOf(k2a.class, str);
    }

    public static k2a[] values() {
        return (k2a[]) c.clone();
    }
}
