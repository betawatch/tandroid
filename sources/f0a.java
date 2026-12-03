// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f0a {
    public static final f0a a;
    public static final f0a b;
    public static final /* synthetic */ f0a[] c;

    static {
        f0a f0aVar = new f0a("LINE", 0);
        a = f0aVar;
        f0a f0aVar2 = new f0a("TAB", 1);
        b = f0aVar2;
        c = new f0a[]{f0aVar, f0aVar2};
    }

    public static f0a valueOf(String str) {
        return (f0a) Enum.valueOf(f0a.class, str);
    }

    public static f0a[] values() {
        return (f0a[]) c.clone();
    }
}
