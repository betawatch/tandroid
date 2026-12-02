// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g0a {
    public static final g0a a;
    public static final g0a b;
    public static final /* synthetic */ g0a[] c;

    static {
        g0a g0aVar = new g0a("LINE", 0);
        a = g0aVar;
        g0a g0aVar2 = new g0a("TAB", 1);
        b = g0aVar2;
        c = new g0a[]{g0aVar, g0aVar2};
    }

    public static g0a valueOf(String str) {
        return (g0a) Enum.valueOf(g0a.class, str);
    }

    public static g0a[] values() {
        return (g0a[]) c.clone();
    }
}
